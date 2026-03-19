package com.crystal.wc.interfaces.outbound.webservices.flexbom;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

import wt.fc.WTObject;
import wt.util.WTException;
import wt.util.WTPropertyVetoException;
import wt.part.WTPartMaster;

import com.lcs.wc.flexbom.FlexBOMPart;
import com.lcs.wc.flextype.FlexType;
import com.lcs.wc.flextype.FlexTypeCache;
import com.lcs.wc.foundation.LCSLifecycleManaged;
import com.lcs.wc.foundation.LCSLifecycleManagedLogic;
import com.lcs.wc.foundation.LCSQuery;
import com.lcs.wc.product.LCSProduct;
import com.lcs.wc.product.LCSSKU;
import com.lcs.wc.product.ProductHeaderQuery;
import com.lcs.wc.season.LCSSeason;
import com.lcs.wc.season.LCSSeasonProductLink;
import com.lcs.wc.season.LCSSeasonQuery;
import com.lcs.wc.season.SeasonProductLocator;
import com.lcs.wc.util.FormatHelper;
import com.lcs.wc.util.LCSLog;
import com.lcs.wc.util.LCSProperties;
import com.lcs.wc.util.VersionHelper;
import com.lcs.wc.client.*;
import java.util.*;

/**
 * @author Veena Savadi
 *
 */
public class CrystalBOMOutBoundSSP {

	private static final boolean DEBUG;
	private static String hasProdStatus = "";
	private static String hasBOMStatus = "";
	private static String styleStatus = "";
	private static String bomStatus = "";
	private static String branchID = "";
	private static String objectName = "";
	private static String flexType = "";
	private static String objectID = "";
	private static String action = "";
	private static String productReference = "";
	private static String seasonReference = "";
	private static String colorWayReference = "";
	private static String status = "";
	private static String flexbomBOFlexpath = "";
	private static String pending = "";

	public static HashMap seasonMap = new HashMap();

	// initializing DEBUG in static block
	static {
		// DEBUG =
		// LCSProperties.getBoolean("com.crystal.wc.flexbom.CrystalBOMOutBoundSSP.verbose");
		DEBUG = true;
		flexbomBOFlexpath = LCSProperties
				.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.flexbomBOFlexpath").trim();
		hasProdStatus = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.product.allowedStatus")
				.trim();
		hasBOMStatus = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.allowedStatus").trim();
		styleStatus = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.styleStatus").trim();
		bomStatus = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.bomStatus").trim();
		branchID = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.branchID").trim();
		objectName = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.objectName").trim();
		flexType = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.flexType").trim();
		objectID = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.objectID").trim();
		action = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.action").trim();
		productReference = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.productReference")
				.trim();
		seasonReference = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.seasonReference")
				.trim();
		colorWayReference = LCSProperties
				.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.colorWayReference").trim();
		status = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.status").trim();
		pending = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.pending").trim();
	}

	/**
	 * @param wtObject
	 * @throws WTException
	 * @throws WTPropertyVetoException
	 */
	public static void createBOMOutBoundEvent(WTObject wtObject) throws WTException, WTPropertyVetoException {

		if (DEBUG) {
			LCSLog.debug("inside method createBOMOutBoundEvent----" + wtObject);
		}
		if (wtObject != null && wtObject instanceof FlexBOMPart) {
			FlexBOMPart bomPart = (FlexBOMPart) wtObject;
			wt.part.WTPartMaster wtpartMaster = (WTPartMaster) bomPart.getOwnerMaster();
			LCSProduct product = (LCSProduct) VersionHelper.latestIterationOf(wtpartMaster);

			LCSProduct productRevA = SeasonProductLocator.getProductARev(product);
			// String prodStatus = (String)product.getValue("cvStyleStatus");
			wt.part.WTPartMaster seasonMaster = product.getSeasonMaster();
			LCSSeason currentSeason = null;
			if (seasonMaster != null) {
				currentSeason = (LCSSeason) VersionHelper.latestIterationOf(seasonMaster);
				LCSSeasonProductLink seasonPrdLink = LCSSeasonQuery.findSeasonProductLink(productRevA, currentSeason);
				String prodStatus = (String) seasonPrdLink.getValue(styleStatus);
				String getBOMStatus = (String) bomPart.getValue(bomStatus);

				if (FormatHelper.hasContent(prodStatus) && FormatHelper.hasContent(getBOMStatus)) {
					// Check the preliminary condition as per mapping rules
					if (checkStatusForTrue(prodStatus, hasProdStatus) == true) {
						// Fetch Colorways per Product and hence BOM will be sent per Colorway
						LCSLog.debug("BOM is " + getBOMStatus);
						if (checkStatusForTrue(getBOMStatus, hasBOMStatus) == true) {
							if (product != null && currentSeason != null) {
								Collection collOfColorway = getSkusFromProductSeason(product, currentSeason);
								LCSLog.debug("collOfColorway.size - " + collOfColorway.size());
								if (collOfColorway.size() > 0) {
									Iterator collIter = collOfColorway.iterator();
									while (collIter.hasNext()) {
										LCSSKU sku = (LCSSKU) collIter.next();
										LCSLifecycleManaged lifeCycleManaged = LCSLifecycleManaged
												.newLCSLifecycleManaged();
										CreateCrystalPIFlexBOMOutboundBO(lifeCycleManaged, bomPart, currentSeason,
												product, sku, "create");
									}
								}
							}
						}
					}
				}
			}
		}
	}

	/**
	 * @param lifeCycleManaged
	 * @param bomPart
	 * @param currentSeason
	 * @param sku
	 * @param product
	 * @param wtObject
	 * @throws WTException
	 * @throws WTPropertyVetoException
	 */
	public static void CreateCrystalPIFlexBOMOutboundBO(LCSLifecycleManaged lifeCycleManaged, FlexBOMPart bomPart,
			LCSSeason currentSeason, LCSProduct product, LCSSKU sku, String actionReceived)
			throws WTException, WTPropertyVetoException {
		if (DEBUG) {
			LCSLog.debug("###Start createCrystalPIFlexBOMOutboundBO method ###");
		}
		FlexType bomFlexType = bomPart.getFlexType();
		FlexType boFlexType = FlexTypeCache.getFlexTypeFromPath(flexbomBOFlexpath);
		String objectId = FormatHelper.getNumericObjectIdFromObject(bomPart);
		Long branchIdLong = bomPart.getBranchIdentifier();
		lifeCycleManaged.setFlexType(boFlexType);
		lifeCycleManaged.setValue(branchID, branchIdLong.intValue());
		lifeCycleManaged.setValue(objectName, bomPart.getName());
		lifeCycleManaged.setValue(flexType, bomFlexType.getFullNameDisplay(true));
		lifeCycleManaged.setValue(objectID, objectId);
		lifeCycleManaged.setValue(action, actionReceived);
		lifeCycleManaged.setValue(productReference, product);
		lifeCycleManaged.setValue(seasonReference, currentSeason);
		lifeCycleManaged.setValue(colorWayReference, sku);
		lifeCycleManaged.setValue(status, pending);
		new LCSLifecycleManagedLogic().save(lifeCycleManaged);
		if (DEBUG) {
			LCSLog.debug("###End createCrystalPIFlexBOMOutboundBO method ###");
		}
	}

	public static void updateBOMOutBoundEvent(WTObject wtObject) throws WTException, WTPropertyVetoException {

		if (DEBUG) {
			LCSLog.debug("inside method updateBOMOutBoundEvent----" + wtObject);
		}
		if (wtObject != null && wtObject instanceof FlexBOMPart) {

			FlexBOMPart bomPart = (FlexBOMPart) wtObject;
			wt.part.WTPartMaster wtpartMaster = bomPart.getOwnerMaster();
			LCSProduct product = (LCSProduct) VersionHelper.latestIterationOf(wtpartMaster);
			
			LCSProduct productRevA = SeasonProductLocator.getProductARev(product);
			LCSSeasonProductLink productRevB = (LCSSeasonProductLink) SeasonProductLocator.getSeasonProductLink(productRevA);

			LCSSeason seasonCheck2 = SeasonProductLocator.getSeasonRev(product);

			wt.part.WTPartMaster seasonMaster = product.getSeasonMaster();
			wt.part.WTPartMaster carryOverMaster = product.getCarriedOverFrom();
			LCSSeason currentSeason = null;
			LCSSeasonProductLink seasonPrdLink = null;

			if (seasonMaster != null && carryOverMaster == null) {
				currentSeason = (LCSSeason) VersionHelper.latestIterationOf(seasonMaster);
				seasonPrdLink = LCSSeasonQuery.findSeasonProductLink(productRevA, currentSeason);

				LCSSeason seasonName = SeasonProductLocator.getSeasonRev(seasonPrdLink); 
				 System.out.println("THE SEASON NAME2 IS >>>>"+seasonName.getName());

			}
			// code change for library product Kiran 2-DEC-2013
			else if (seasonMaster != null && carryOverMaster != null) {
				currentSeason = (LCSSeason) VersionHelper.latestIterationOf(carryOverMaster);
				seasonPrdLink = LCSSeasonQuery.findSeasonProductLink(productRevA, currentSeason);
				
				LCSSeason seasonName = SeasonProductLocator.getSeasonRev(seasonPrdLink); 
				 System.out.println("THE SEASON NAME3 IS >>>>"+seasonName.getName());
			}
			if (seasonMaster != null) {
				if (seasonPrdLink.isEffectLatest() && seasonPrdLink.getEffectSequence() > 1) {

					String prodStatusnewLatest = (String) seasonPrdLink.getValue(styleStatus);
				}

				LCSSeason seasonNameLatest = SeasonProductLocator.getSeasonRev(seasonPrdLink); 
				
				String prodStatus = (String) seasonPrdLink.getValue(styleStatus);
				String getBOMStatus = (String) bomPart.getValue(bomStatus);
				System.out.println(">>>prodStatus>>>>" + prodStatus + ">>>getBOMStatus>>>" + getBOMStatus + ">>>Season>>>" + seasonNameLatest.getName());
				// Check the preliminary condition as per mapping rules

				if (FormatHelper.hasContent(prodStatus) && FormatHelper.hasContent(getBOMStatus)) {
					if (checkStatusForTrue(prodStatus, hasProdStatus) == true) {
						// Fetch Colorways per Product and hence BOM will be sent per Colorway
						String sendToSAP = (String) bomPart.getValue("sendToSAP");
						LCSLog.debug(">>>>send to SAP>>> " + sendToSAP);
						try {
							if (checkStatusForTrue(getBOMStatus, hasBOMStatus) == true) {
								if (product != null && currentSeason != null) {
									if (sendToSAP.equalsIgnoreCase("true")) {
										String userName = ClientContext.getContext().getUser().getAuthenticationName();
										System.out.println("before currentSeason : " + currentSeason.getName());
										String seasonId = (String) seasonMap.get(userName);
										if (seasonId == null) {
											// You are here it means user tried to update the bom without selecting the
											// season from the drop down
											System.out.println("Season ID is required for user: " + userName);
											throw new IllegalArgumentException(
													"Season ID is required for user: " + userName);
										}
										if (seasonId != null) {
											System.out.println("SEASON ID : " + seasonId);
											currentSeason = (LCSSeason) LCSQuery.findObjectById(seasonId);
											System.out.println("after currentSeason : " + currentSeason.getName());
											Collection collOfColorway = getSkusFromProductSeason(product,
													currentSeason);
											LCSLog.debug("collection size is " + collOfColorway.size());
											if (collOfColorway.size() > 0) {
												Iterator collIter = collOfColorway.iterator();
												while (collIter.hasNext()) {
													LCSSKU sku = (LCSSKU) collIter.next();
													LCSLifecycleManaged lifeCycleManaged = LCSLifecycleManaged
															.newLCSLifecycleManaged();
													CreateCrystalPIFlexBOMOutboundBO(lifeCycleManaged, bomPart,
															currentSeason, product, sku, "update");
												}
											}
										}
									}
								}
							}
						} catch (Exception e) {
							System.out.println("====Exception====");
							e.printStackTrace();
						}
					}
				}
			}
		}
	}

	private static boolean checkStatusForTrue(String string, String hasStatus) {
		// TODO Auto-generated method stub
		boolean booleanReturn = false;
		String[] temp = hasStatus.split(",");
		for (String a : temp) {
			if (string.equalsIgnoreCase(a.trim())) {
				booleanReturn = true;
			}
		}
		return booleanReturn;
	}

	/**
	 * In this method we get the Collection of SKUS from Product and Season
	 * 
	 * @param productObj,season
	 * @return FlexSpecification
	 * @throws WTException
	 */

	public static Collection getSkusFromProductSeason(LCSProduct productObj, LCSSeason season) throws WTException {
		LCSLog.debug("### Get skus from Product Season start : ");

		// LCSSKU sku = null;
		Collection skusObjCol = new ArrayList();
		ProductHeaderQuery prodHeaderQueryObj = new ProductHeaderQuery();
		// Fetching SKUs from Product-Season
		Map skusMap = prodHeaderQueryObj.findSKUsMap(productObj, null, season, false);
		if (skusMap.size() > 0) {
			skusObjCol = LCSQuery.getObjectsFromCollection(skusMap.keySet());

		} else {
			LCSLog.debug("No Colorway Linked to Product");
		}
		return skusObjCol;
	}
}