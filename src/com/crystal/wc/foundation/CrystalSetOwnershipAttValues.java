package com.crystal.wc.foundation;

import java.util.Collection;

import wt.fc.WTObject;
import wt.util.WTException;
import wt.util.WTPropertyVetoException;

import com.lcs.wc.db.Criteria;
import com.lcs.wc.db.FlexObject;
import com.lcs.wc.db.PreparedQueryStatement;
import com.lcs.wc.db.SearchResults;
import com.lcs.wc.flextype.FlexType;
import com.lcs.wc.flextype.FlexTypeCache;
import com.lcs.wc.foundation.LCSLifecycleManaged;
import com.lcs.wc.foundation.LCSLogic;
import com.lcs.wc.foundation.LCSQuery;
import com.lcs.wc.product.LCSProduct;
import com.lcs.wc.season.LCSSeasonProductLink;
import com.lcs.wc.season.SeasonProductLocator;
import com.lcs.wc.util.FormatHelper;
import com.lcs.wc.util.LCSLog;
import com.lcs.wc.util.LCSProperties;

/**
 * Class to find the object on Business Object based on the Product Level
 * Attributes and update the Ownership attributes on Product-Season Level.
 * 
 * @author "true" Akshat Shah\ITC INFOTECH.
 * @version "true" 4.
 * 
 */
public final class CrystalSetOwnershipAttValues {
    private static Boolean DEBUG  = true;
	/** Declaring a private default Constructor. */
	private CrystalSetOwnershipAttValues() {
	}

	/** Declaring a private String object for LCSLifecycleManaged. */
	private static String lcsLifecycleManaged = "LCSLifecycleManaged";

	/**
	 * Method to set the ownership attributes values on Product-Season Scope.
	 * 
	 * @param obj
	 *            the WT SeasonProductLink object
	 */
	public static void autoSetAttributeValues(WTObject obj) {
		// The WT and other Objects pre-declared
		LCSSeasonProductLink spLink = (LCSSeasonProductLink) obj;
		LCSLifecycleManaged fetchedObj = null;
		LCSProduct prodObj = null;
		
		// Collection object to store the search Results.
		Collection<FlexObject> objects = null;
		FlexType flexType = null;

		String flexTypeIdPath = "";
		String[] attrsList = null;
		String attStr = LCSProperties.get("com.crystal.wc.foundation.CrystalSetOwnershipAttValues.attList");
		String isSpecialProduct = "";
		
		// Ownership Attributes Keys
		String designerAttKey = LCSProperties.get("com.crystal.wc.foundation.CrystalSetOwnershipAttValues.keyDesigner");
		String pdAttKey =LCSProperties.get("com.crystal.wc.foundation.CrystalSetOwnershipAttValues.keyPD");
		String merchantAttKey =LCSProperties.get("com.crystal.wc.foundation.CrystalSetOwnershipAttValues.keyMerchant");
		String sourcingAttKey = LCSProperties.get("com.crystal.wc.foundation.CrystalSetOwnershipAttValues.keySourcing");
		String sourcingOfficeAttKey = LCSProperties.get("com.crystal.wc.foundation.CrystalSetOwnershipAttValues.keySourcingOffice");
		String planningAttKey = LCSProperties.get("com.crystal.wc.foundation.CrystalSetOwnershipAttValues.keyPlanning");
		String techDesignerAttKey = LCSProperties.get("com.crystal.wc.foundation.CrystalSetOwnershipAttValues.keyTechnicalDesigner");
		
		try {
			if(spLink.getEffectSequence() != 0){
				return;
			}
			prodObj = SeasonProductLocator.getProductARev(spLink);
			if (prodObj != null) {
				// checking if the Product is a special product. Stopping the
				// customization if it is.
				isSpecialProduct = (String) prodObj.getValue("cvIsSpecial");
				if (FormatHelper.hasContent(isSpecialProduct))
					{
						if (isSpecialProduct.equalsIgnoreCase("true")) {
						if(DEBUG) LCSLog.debug("Is a special product and Ownership Attributes will not be auto-populated.----------->>");
							return;
						}
					}
				// Fetching the flextype from the Business Object and from ot, fetching its flextype ID.
				flexType = (FlexType) FlexTypeCache.getFlexTypeFromPath(LCSProperties
								.get("com.crystal.wc.foundation.CrystalSetOwnershipAttValues.flextypeHierarchy"));
				flexTypeIdPath = flexType.getIdPath();

				// A DBQuery that will return a Business Object from where the Ownership attribute has to be fetched
				PreparedQueryStatement stmtID = new PreparedQueryStatement();
				stmtID.appendFromTable(lcsLifecycleManaged);
				stmtID.appendSelectColumn(lcsLifecycleManaged, "idA2A2");
				stmtID.appendAndIfNeeded();
				stmtID.appendCriteria(new Criteria(lcsLifecycleManaged, "flexTypeIdPath", flexTypeIdPath, "="));
				// Appending the search with more criteria based on the attribute list
				if (FormatHelper.hasContent(attStr)) {
					attrsList = attStr.split(",");
					for (String attKey : attrsList) {
						if (FormatHelper.hasContent(attKey)) {
							stmtID.appendAndIfNeeded();
							if("cvSourcingType".equals(attKey)){
							
							stmtID.appendCriteria(new Criteria(lcsLifecycleManaged, flexType.getAttribute("SourcingTypeSeason").getVariableName(), "%"
											+ (String) prodObj.getValue(attKey)
											+ "%", Criteria.LIKE, true));
							}else{
							stmtID.appendCriteria(new Criteria(lcsLifecycleManaged, flexType.getAttribute(attKey).getVariableName(), "%"
											+ (String) prodObj.getValue(attKey)
											+ "%", Criteria.LIKE, true));
							}
						}
					}
				}
				// The search results
				System.out.println("Stmt ==="+stmtID);
				SearchResults sr = LCSQuery.runDirectQuery(stmtID);
				System.out.println("sr ==="+sr);
				if (sr.getResultsFound() > 0) {
					objects = sr.getResults();
					// iterating the fetched objects and deleting them one-by-one
					for (FlexObject object : objects) {
					try
					{
						// fetching the business object from the search result
						fetchedObj = (LCSLifecycleManaged) LCSQuery.findObjectById("com.lcs.wc.foundation.LCSLifecycleManaged:"
										+ object.getData("LCSLIFECYCLEMANAGED.IDA2A2"));
						System.out.println("Fetched LCSLifecycleManaged Object------>>>>"+ fetchedObj);
						if (fetchedObj != null) {
							// since the fetched object is not null, setting the
							// ownership attribute values on Product-Season.
							spLink.setValue(designerAttKey, fetchedObj.getValue(designerAttKey));
							spLink.setValue(merchantAttKey,fetchedObj.getValue(merchantAttKey));
							spLink.setValue(pdAttKey, fetchedObj.getValue(pdAttKey));
							spLink.setValue(planningAttKey, fetchedObj.getValue(planningAttKey));
							spLink.setValue(techDesignerAttKey, fetchedObj.getValue(techDesignerAttKey));
							spLink.setValue(sourcingAttKey, fetchedObj.getValue(sourcingAttKey));
							spLink.setValue(sourcingOfficeAttKey, fetchedObj.getValue(sourcingOfficeAttKey));
							LCSLogic.persist(fetchedObj, true);
						}
						} catch(Exception ex) {
						  ex.printStackTrace();
						}
					}
				}
			}

		} catch (Exception wExp) {
			wExp.printStackTrace();
		} /*catch (WTPropertyVetoException wtPropExp) {
			wtPropExp.printStackTrace();
		} */
	}
}
