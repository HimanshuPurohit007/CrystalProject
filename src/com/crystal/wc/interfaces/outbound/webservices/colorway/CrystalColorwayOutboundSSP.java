package com.crystal.wc.interfaces.outbound.webservices.colorway;

import java.util.Collection;

import com.lcs.wc.flextype.FlexType;
import com.lcs.wc.flextype.FlexTypeCache;
import com.lcs.wc.foundation.LCSLifecycleManaged;
import com.lcs.wc.foundation.LCSLifecycleManagedHelper;
import com.lcs.wc.foundation.LCSLogic;
import com.lcs.wc.product.LCSProduct;
import com.lcs.wc.product.LCSSKU;
import com.lcs.wc.product.ProductHeaderQuery;
import com.lcs.wc.season.LCSSeason;
import com.lcs.wc.season.LCSSeasonProductLink;
import com.lcs.wc.season.LCSSeasonQuery;
import com.lcs.wc.util.FormatHelper;
import com.lcs.wc.util.LCSProperties;

import wt.fc.WTObject;

import wt.util.WTException;
import wt.util.WTPropertyVetoException;

/*
 * This code create the BO when colorway's Attribute --> "Economic Description" Attribute is updated from the Edit line sheet option
 * when mass updated is done.
 *  
 */
public class CrystalColorwayOutboundSSP {

	public static LCSSeason lineSheetSeason = new LCSSeason();

	// Global variables declaration and we are reading values for these variables
	// from Properties entry.
	public static String productBOflexpath = "";
	public static String allowedStatus = "";
	public static String styleStatus = "";
	public static boolean debug;

	static {
		try {
			debug = LCSProperties.getBoolean("com.crystal.wc.interfaces.outbound.webservices.product.debug");
			styleStatus = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.product.styleStatus")
					.trim();
			productBOflexpath = LCSProperties
					.get("com.crystal.wc.interfaces.outbound.webservices.product.productBOflexpath").trim();
			allowedStatus = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.product.allowedStatus")
					.trim();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	
	public static void createOrUpdateColorwayOutboundEvent(WTObject obj) throws WTException {
		if (obj instanceof LCSSKU) {
			//do your task here

		}
	}

	public static void spLinkOnUpdate(LCSSeasonProductLink spLinkObj, LCSProduct product, LCSSeason seasonObj)
			throws WTException {

		// Local variables declaration
		String strProductStatus = "";
		String strSendToSap = "";
		boolean statusCond = false;
		
		strProductStatus = (String) spLinkObj.getValue(styleStatus);
		strSendToSap = (String) spLinkObj.getValue("sendToSAP");

		// *** START - Added to allow Colorway Integration to work - CR07 PCR75
		if ("SKU".equalsIgnoreCase(spLinkObj.getSeasonLinkType())) {
			/**
			 * If it is a SKUSeasonLink then check if its corresponding ProductSeasonLink
			 * has Style Status set to allowed status and SendToSAP is true
			 **/

			LCSSeasonProductLink prodSeasonLink = LCSSeasonQuery.findSeasonProductLink(product, seasonObj);
			if (prodSeasonLink.getValue(styleStatus) != null && prodSeasonLink.getValue("sendToSAP") != null) {
				String productSeasonStyleStatus = (String) prodSeasonLink.getValue(styleStatus);
				String productSendToSAP = (String) prodSeasonLink.getValue("sendToSAP");
				statusCond = checkStatusValueForTrue(productSeasonStyleStatus);
				if (statusCond && productSendToSAP.equalsIgnoreCase("true")) {
					if ((spLinkObj.getValue("cvSeasonalStatus") != null)
							&& (spLinkObj.getValue("sendToSAPColorway") != null)) {
						strProductStatus = (String) spLinkObj.getValue("cvSeasonalStatus");
						strSendToSap = (String) spLinkObj.getValue("sendToSAPColorway");
					}
				}
			}
		}
		// *** END - Added to allow Colorway Integration to work -
		if (strProductStatus != null && strSendToSap != null) {
			statusCond = checkStatusValueForTrue(strProductStatus);
			if (statusCond && strSendToSap.equalsIgnoreCase("true")) {
				try {

					createCrystalPIProductOutboundBO("update", spLinkObj);

				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
			}
		}

	}

	/**
	 * Method to check the status condition.
	 * 
	 * @param string The cvStatus Value
	 * @return boolean condition
	 */
	public static boolean checkStatusValueForTrue(String statusValue) {
		// TODO Auto-generated method stub
		boolean booleanReturn = false;
		String[] temp = allowedStatus.split(",");
		for (String a : temp) {
			if (statusValue.equalsIgnoreCase(a.trim())) {
				booleanReturn = true;
			}
		}
		return booleanReturn;
	}

	/**
	 * This method will create the business objects based on the create event or
	 * update event based on the incoming object input data and creates business
	 * object with details like Flex object id. Event trigger, Transaction id,
	 * Object name.
	 * 
	 * @param action
	 * @param linkObj
	 * @throws WTException
	 * @throws WTPropertyVetoException
	 */
	public static void createCrystalPIProductOutboundBO(String action, LCSSeasonProductLink linkObj)
			throws WTException, WTPropertyVetoException {

		// Local Variable declarations.
		String strObjectId = "";
		String strName = "";
		String strTypeDisplay = "";
		// Business object initialization
		LCSLifecycleManaged piColorBO = LCSLifecycleManaged.newLCSLifecycleManaged();

		if (linkObj != null) {

			// Getting the Object Id from the link object
			strObjectId = FormatHelper.getNumericObjectIdFromObject(linkObj);
			Integer objectId = Integer.parseInt(strObjectId);

			strName = linkObj.getIdentity();
			FlexType type = linkObj.getFlexType();
			strTypeDisplay = (String) type.getFullNameDisplay();

			FlexType boPIType = FlexTypeCache.getFlexTypeFromPath(productBOflexpath);

			piColorBO.setFlexType(boPIType);
			piColorBO.setValue("cvAction", action);
			piColorBO.setValue("cvObjectId", objectId);
			piColorBO.setValue("cvStatus", "pending");
			// piColorBO.getValue("cvTransactionId");

			piColorBO.setValue("cvFlexType", strTypeDisplay);
			piColorBO.setValue("cvObjectName", strName);
			piColorBO = LCSLifecycleManagedHelper.service.saveLifecycleManaged(piColorBO);

			LCSLogic.persist(piColorBO, true);// persist the Business Object
		}
	}

	/**
	 * In this method we get the Collection of SKUS from Product and Season
	 * 
	 * @param productObj,season
	 * @return FlexSpecification
	 * @throws WTException
	 */
	public static Collection<?> getSkusFromProductSeason(LCSProduct productObj, LCSSeason season) throws WTException {
		ProductHeaderQuery prodHeaderQueryObj = new ProductHeaderQuery();
		Collection<?> skus = prodHeaderQueryObj.findSKUs(productObj, null, season, false);
		return skus;
	}

}