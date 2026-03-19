package com.crystal.wc.interfaces.outbound.webservices.product.m7process;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Map;

import wt.fc.WTObject;
import wt.part.WTPartMaster;
import wt.util.WTException;
import wt.util.WTPropertyVetoException;

import com.lcs.wc.db.Criteria;
import com.lcs.wc.db.FlexObject;
import com.lcs.wc.db.PreparedQueryStatement;
import com.lcs.wc.db.SearchResults;
import com.lcs.wc.flextype.FlexType;
import com.lcs.wc.flextype.FlexTypeCache;
import com.lcs.wc.foundation.LCSLifecycleManaged;
import com.lcs.wc.foundation.LCSLifecycleManagedHelper;
import com.lcs.wc.foundation.LCSLogic;
import com.lcs.wc.foundation.LCSQuery;
import com.lcs.wc.product.LCSProduct;
import com.lcs.wc.product.LCSSKU;
import com.lcs.wc.product.ProductHeaderQuery;
import com.lcs.wc.season.LCSSeason;
import com.lcs.wc.season.LCSSeasonProductLink;
import com.lcs.wc.season.LCSSeasonQuery;
import com.lcs.wc.season.SeasonProductLocator;
import com.lcs.wc.sizing.SizingQuery;
import com.lcs.wc.util.FormatHelper;
import com.lcs.wc.util.LCSLog;
import com.lcs.wc.util.LCSProperties;
import com.lcs.wc.util.VersionHelper;



/**
 * CrystalProductOutboundSSP.java
 * This plugin will trigger on POST CREATE PERSIST event.And it will create pending business object based on the 
 * input criteria for the attribute Style status and The scope of the attribute Product-Season & Product
 * Level and  The attribute data we are fetching from Product level and few attributes from Season product link
 * due to this reason we are keeping the style status attribute in Product-Season Scope.
 * @author "true" Kiran Malali/Akshat
 * @version "true" 2.0
 */
public class CrystalProductOutboundSSP {
	
	//Global variables declaration and we are reading values for these variables from Properties entry.
	private static String productBOflexpath="";
	private static String allowedStatus="";
	private static String styleStatus="";
	private static boolean debug;
	
	static 
	{
		try {
			debug=LCSProperties.getBoolean("com.crystal.wc.interfaces.outbound.webservices.product.debug");
			styleStatus=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.product.styleStatus").trim();
			productBOflexpath = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.product.productBOflexpath").trim();
			allowedStatus=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.product.allowedStatus").trim();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**createOrUpdateSeasonProductLinkOutboundEvent method is being called in the time of Create and update of the 
	 * product and so when we try to create a product from Placeholder or Linesheet this method will trigger.
	 * This method will include two internal methods spLinkOnCreate method & spLinkOnUpdate method.
	 * @param obj
	 * @throws WTException
	 */
	public static void createOrUpdateSeasonProductLinkOutboundEvent(WTObject obj) throws WTException{
		
		if(obj instanceof LCSSeasonProductLink){
			
			LCSSeasonProductLink spLinkObj=(LCSSeasonProductLink)obj;
			
		/*	if(spLinkObj.getEffectSequence()==0){
				if(debug){
					LCSLog.debug("First time create event happen without complete information");
				}
				return;
			}*/
			
			LCSProduct product = SeasonProductLocator.getProductSeasonRev(spLinkObj);
			WTPartMaster seasonMaster= product.getSeasonMaster();
			//Season master should present for the particular product to send to SAP.
			if(seasonMaster!=null){
			//This event will occur on create & It will be update the same row for the same time
			//and It actually updates the same row & Effect sequence the latest data will present in
			// only for create event but for update event trigger we will use updated effect sequence which hold the new value.	
			if(spLinkObj.getEffectSequence()==1 || spLinkObj.getEffectSequence()==0)
			{
				spLinkOnCreate(spLinkObj);	
			}
			/**
			  If the product is updated from Product-Season and this time seasonProduct link object
			  effect sequence will be more than one so we can take this as a update event and latest 
			  we are sending to PI.
			*/
			if(spLinkObj.isEffectLatest() && spLinkObj.getEffectSequence()>1)
			{
				spLinkOnUpdate(spLinkObj, product);	
			 }
		}
	}
	}



public static void SeasonProductLinkOutboundEvent(WTObject obj) throws WTException{

	if (obj instanceof LCSProduct) {
			System.out.println("<----- In WTPart Master----->");
			LCSProduct product = (LCSProduct) obj;
			
			System.out.println("Product Name----->"+product.getName());
			 WTPartMaster seasonMaster = product.getSeasonMaster();
			if(seasonMaster != null) 
			{
				try {
				LCSSeason season = (LCSSeason)VersionHelper.latestIterationOf(seasonMaster);
				System.out.println("season Name----->"+season.getName());
				LCSSeasonProductLink seasonProductLink = LCSSeasonQuery.findSeasonProductLink(product, season);
				System.out.println("---------seasonProductLink--------------->"+seasonProductLink);
			} catch (WTException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			
		}
	}
}

	/**
	 * This method will helps to create business object based on the condition like SeasonProduct
	 * link updated , The incoming parameter link object having a effect sequence more than one
	 * then we can identified as update even & every time update of the effect sequence will be increase by one.
	 * For trigger the update event and create a business object only the product atleast should have one colorway.
	 * then only business object gets created for the updated SPLINK object. 
	 * @param spLinkObj
	 * @param product
	 * @throws WTException
	 */
	private static void spLinkOnUpdate(LCSSeasonProductLink spLinkObj,
			LCSProduct product) throws WTException {
		
		//Local variables declaration
		String strProductStatus="";
		String strSendToSap="";
		boolean statusCond = false;
		LCSProduct productNew =SeasonProductLocator.getProductSeasonRev(spLinkObj);
		LCSProduct productLatest=(LCSProduct)VersionHelper.latestIterationOf(productNew);
		WTPartMaster seasonMasterObj= productLatest.getSeasonMaster();
		LCSSeason seasonObj=(LCSSeason) VersionHelper.latestIterationOf(seasonMasterObj);
		
		if(seasonMasterObj!=null){
			strProductStatus =(String)spLinkObj.getValue(styleStatus);
			strSendToSap=(String)spLinkObj.getValue("sendToSAP");
			
			//*** START - Added to allow Colorway Integration to work - CR07 PCR75
			if ("SKU".equalsIgnoreCase(spLinkObj.getSeasonLinkType())){
				/** If it is a SKUSeasonLink then check if its corresponding ProductSeasonLink has 
				 * Style Status set to allowed status and SendToSAP is true
				**/
				
				LCSSeasonProductLink prodSeasonLink = LCSSeasonQuery.findSeasonProductLink(productLatest, seasonObj);
				if(prodSeasonLink.getValue(styleStatus) != null && prodSeasonLink.getValue("sendToSAP") != null) 
				{
					LCSLog.debug("Fetching Style Status while processing Colorway = "+prodSeasonLink.getValue(styleStatus));
					String productSeasonStyleStatus = (String)prodSeasonLink.getValue(styleStatus);
					String productSendToSAP = (String)prodSeasonLink.getValue("sendToSAP");
					statusCond = checkStatusValueForTrue(productSeasonStyleStatus);
					if(statusCond && productSendToSAP.equalsIgnoreCase("true") ){ 
						if( (spLinkObj.getValue("cvSeasonalStatus") != null) && (spLinkObj.getValue("sendToSAPColorway") != null)) {
							strProductStatus = (String)spLinkObj.getValue("cvSeasonalStatus");
							strSendToSap=(String)spLinkObj.getValue("sendToSAPColorway");
						}
					}
				}
			}
			//*** END - Added to allow Colorway Integration to work - CR07 PCR75
			if(debug){
				LCSLog.debug("##Pluggin Triggers on update event#####");
				LCSLog.debug("###strStyleStatus"+strProductStatus);
			}
			if(strProductStatus!=null && strSendToSap !=null){
				SizingQuery sizingQuery = new SizingQuery();
				//Collection collSizeDef  = sizingQuery.findPSDByProductAndSeason(product).getResults();
				Collection collSizeDef  = sizingQuery.findPSDByProductAndSeason(null, productLatest, seasonObj, null, null, null).getResults();
				//System.out.println("collSizeDef ="+collSizeDef.size());
				Collection<?> collOfColorway=getSkusFromProductSeason(productLatest,seasonObj);
				if(collOfColorway.size()>0 && collSizeDef.size() > 0){
					statusCond = checkStatusValueForTrue(strProductStatus);
					if(statusCond && strSendToSap.equalsIgnoreCase("true") ){
						if(debug){
							LCSLog.debug(">>strProductStatus on update>>"+strProductStatus );
						}
						try {
							
							//LCSSeasonProductLink newLink=getLatestOrOldSPL(spLinkObj,true,false);
							//  LCSLog.debug(">>>newLink>>>"+newLink);
							createCrystalPIProductOutboundBO("update",spLinkObj);
						} catch (WTPropertyVetoException e) {
							// TODO Auto-generated catch block
							e.printStackTrace();
						}
					}
				}
			}
		}
	}
	/**
	 * Method to check the status condition.
	 * @param string The cvStatus Value
	 * @return boolean condition
	 */
	private static boolean checkStatusValueForTrue(String statusValue) {
		// TODO Auto-generated method stub
		boolean booleanReturn = false;
		String[] temp = allowedStatus.split(",");
		for(String a : temp){
			if(statusValue.equalsIgnoreCase(a.trim())){
				booleanReturn = true;
			}
		}
		return booleanReturn;
	}
	/**
	 * This Method will trigger based on the incoming object which is having effect sequence one,
	 * That is create event , As per the business drive we should have one colorway for the product
	 * this method will call only when product has colorway
	 * @param spLinkObj
	 * @throws WTException
	 */
	private static void spLinkOnCreate(LCSSeasonProductLink spLinkObj)
			throws WTException {
		String strProductStatus="";
		boolean statusCondition = false;
		String strSendToSap = "";
		
		strProductStatus =(String)spLinkObj.getValue(styleStatus);
		strSendToSap=(String)spLinkObj.getValue("sendToSAP");
		
		LCSProduct product =SeasonProductLocator.getProductSeasonRev(spLinkObj);
		LCSProduct productLatest=(LCSProduct)VersionHelper.latestIterationOf(product);
		
		WTPartMaster seasonMasterObj= productLatest.getSeasonMaster();
		LCSSeason seasonObj=(LCSSeason) VersionHelper.latestIterationOf(seasonMasterObj);
		LCSSKU skuObj =SeasonProductLocator.getSKUARev(spLinkObj);
		
		/*** START -  Added below code to allow Colorway integration to work. CR07 - PCR75
		if ("SKU".equalsIgnoreCase(spLinkObj.getSeasonLinkType())){
			strProductStatus = (String)spLinkObj.getValue("cvSeasonalStatus");
		}
		 END -  Added below code to allow Colorway integration to work. CR07 - PCR75 **/ 
		
		//*** START - Added to allow Colorway Integration to work - CR07 PCR75
		if ("SKU".equalsIgnoreCase(spLinkObj.getSeasonLinkType())){
			/** If it is a SKUSeasonLink then check if its corresponding ProductSeasonLink has 
			 * Style Status set to allowed status and SendToSAP is true
			**/
			
			LCSSeasonProductLink prodSeasonLink = LCSSeasonQuery.findSeasonProductLink(productLatest, seasonObj);
			if(prodSeasonLink.getValue(styleStatus) != null && prodSeasonLink.getValue("sendToSAP") != null) 
			{
				LCSLog.debug("Fetching Style Status while processing Colorway = "+prodSeasonLink.getValue(styleStatus));
				String productSeasonStyleStatus = (String)prodSeasonLink.getValue(styleStatus);
				String productSendToSAP = (String)prodSeasonLink.getValue("sendToSAP");
				statusCondition = checkStatusValueForTrue(productSeasonStyleStatus);
				if(statusCondition && productSendToSAP.equalsIgnoreCase("true") ){ 
					if( (spLinkObj.getValue("cvSeasonalStatus") != null) && (spLinkObj.getValue("sendToSAPColorway") != null)) {
						strProductStatus = (String)spLinkObj.getValue("cvSeasonalStatus");
						strSendToSap=(String)spLinkObj.getValue("sendToSAPColorway");
					}
				}
			}
		}
		
		
		if(skuObj!=null){
			SizingQuery sizingQuery = new SizingQuery();
			//Collection collSizeDef  = sizingQuery.findPSDByProductAndSeason(product).getResults();
			Collection collSizeDef  = sizingQuery.findPSDByProductAndSeason(null, productLatest, seasonObj, null, null, null).getResults();
			//System.out.println("collSizeDef ="+collSizeDef.size());
			Collection<?> collOfColorway=getSkusFromProductSeason(productLatest,seasonObj);
			if(collOfColorway.size()>0 && collSizeDef.size() > 0){
			
			if(FormatHelper.hasContent(strProductStatus)){
				statusCondition = checkStatusValueForTrue(strProductStatus);
			if(statusCondition){
			try {
				LCSSeasonProductLink link=getLatestOrOldSPL(spLinkObj,true,false);
				createCrystalPIProductOutboundBO("create",link);
				} catch (WTPropertyVetoException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
				}
			}
		}
	  } 
	}
}
	
	/**
	 * This method will create the business objects based on the create event or update event
	 * based on the incoming object input data and creates business object with details like Flex object id.
	 * Event trigger, Transaction id, Object name.
	 * @param action
	 * @param linkObj
	 * @throws WTException
	 * @throws WTPropertyVetoException
	 */
	private static void createCrystalPIProductOutboundBO(String action,LCSSeasonProductLink linkObj)
	throws WTException, WTPropertyVetoException{
		
		LCSLog.debug("###Start createCrystalPIProductOutboundBO method ###");
		//Local Variable declarations.
		String strObjectId="";
		String strName="";
		String strTypeDisplay="";
		//Business object initialization
		LCSLifecycleManaged piColorBO = LCSLifecycleManaged.newLCSLifecycleManaged();
		
		if(linkObj !=null){
			
			//Getting the Object Id from the link object
		    strObjectId = FormatHelper.getNumericObjectIdFromObject(linkObj);
			Integer objectId = Integer.parseInt(strObjectId);
			
			strName=linkObj.getIdentity();
			FlexType type =linkObj.getFlexType();
			strTypeDisplay=(String)type.getFullNameDisplay();
			
			FlexType boPIType=FlexTypeCache.getFlexTypeFromPath(productBOflexpath);
			
			piColorBO.setFlexType(boPIType);
			piColorBO.setValue("cvAction",action);
			piColorBO.setValue("cvObjectId",objectId);
			piColorBO.setValue("cvStatus","pending");
			//piColorBO.getValue("cvTransactionId");
			
			piColorBO.setValue("cvFlexType", strTypeDisplay);
			piColorBO.setValue("cvObjectName",strName);
			piColorBO = LCSLifecycleManagedHelper.service.saveLifecycleManaged(piColorBO);
			
			LCSLogic.persist(piColorBO, true);//persist the Business Object
		}
		LCSLog.debug("###End createCrystalPIProductOutboundBO method ###");
	}
/**
 * In this method we get the Collection of SKUS from Product and Season
 * @param productObj,season
 * @return FlexSpecification
 * @throws WTException
 */
public static Collection<?> getSkusFromProductSeason(LCSProduct productObj, LCSSeason season)
throws WTException
{
	LCSLog.debug("### Get skus from Product Season start : ");

	//LCSSKU sku = null;
	Collection<?> skusObjCol = new ArrayList<Object>();
	ProductHeaderQuery prodHeaderQueryObj = new ProductHeaderQuery();
	//Fetching SKUs from Product-Season
	Map<?,?> skusMap = prodHeaderQueryObj.findSKUsMap(productObj, null, season, false);
	if(skusMap.size()>0)
	{
		skusObjCol = LCSQuery.getObjectsFromCollection(skusMap.keySet());

	}else
	{
		LCSLog.debug("No Colorway Linked to Product");
	}
	return skusObjCol;
}
public static LCSSeasonProductLink getLatestOrOldSPL(LCSSeasonProductLink splObj, boolean needLatest, boolean needCreateEventLink)
{
	//LCSLog.debug("### getLatestOrOldSPL method execution START ###");
	LCSSeasonProductLink returnedSPL = null;
	//LCSLog.debug("Role A REF ID"+FormatHelper.getNumericFromReference(splObj.getRoleAObjectRef()));
	//LCSLog.debug("Role B REF ID"+FormatHelper.getNumericFromReference(splObj.getRoleBObjectRef()));
	String roleAObjRef = FormatHelper.getNumericFromReference(splObj.getRoleAObjectRef());//fetching RoleA Object
	String roleBObjRef = FormatHelper.getNumericFromReference(splObj.getRoleBObjectRef());// fetching RoleB Object
	//LCSLog.debug("IDA3A5---->>"+roleAObjRef+"IDA3B5--->>>"+roleBObjRef);

	int effSeq = 0;
	if(needCreateEventLink)
	{
		effSeq = 0;								//effective Sequence of create event object
	}
	else if(needLatest)
	{
		//effSeq = splObj.getEffectSequence() + 1; //effective Sequence of latest Object - This case will never occur.	
		effSeq = splObj.getEffectSequence(); // Fixed the bug from Phase 1. CR07 PCR75 changes
	}
	else
	{
		effSeq = splObj.getEffectSequence() - 1;  //effective Sequence of old Object
	}

	String effectSequence = String.valueOf(effSeq); 
	returnedSPL = (LCSSeasonProductLink)getSeasonLinkObject("LCSSeasonProductLink", roleAObjRef, roleBObjRef, effectSequence);
	//LCSLog.debug("### getLatestOrOldSPL method execution END ###");
	return returnedSPL;
}
/** This method gets the SeasonLink objects depending on RoleA,RoleB and effective Sequence value
 * @param tableName - String
 * @param roleAObjRef - String
 * @param roleBObjectRef - String
 * @param effSequence - String
 * @return seasonLinkobj - WTObject
 */
public static WTObject getSeasonLinkObject(String tableName, String roleAObjRef, String roleBObjectRef, String effSequence)
{  
	//LCSLog.debug("### getSeasonLinkObject method execution START ###");
	WTObject seasonLinkobj = null;
	try
	{
		PreparedQueryStatement pqs = new PreparedQueryStatement();
		pqs.appendFromTable(tableName);
		pqs.appendSelectColumn(tableName,"idA2A2");
		pqs.appendCriteria(new Criteria(tableName,"idA3A5",roleAObjRef,Criteria.EQUALS));	
		pqs.appendAnd();
		pqs.appendCriteria(new Criteria(tableName,"idA3B5",roleBObjectRef,Criteria.EQUALS));
		pqs.appendAnd();
		pqs.appendCriteria(new Criteria(tableName,"effectSequence",effSequence,Criteria.EQUALS));
		LCSLog.debug("statement: "+ pqs);

		SearchResults results = LCSQuery.runDirectQuery(pqs);	 
		if(results != null) 
		{ 
			@SuppressWarnings("rawtypes")
			Collection seasonLinksCollection = results.getResults();
			if(seasonLinksCollection.size() > 0)
			{
				FlexObject seasonLinkFlexobj = (FlexObject)seasonLinksCollection.iterator().next();
				String objectId = String.valueOf(seasonLinkFlexobj.get(tableName +".IDA2A2"));
				//LCSLog.debug("seasonLinkFlexobj -- >" +seasonLinkFlexobj);
				seasonLinkobj = (WTObject)LCSQuery.findObjectById("OR:com.lcs.wc.season." +tableName+":"+objectId);			
			}
		}
	}
	catch(Exception e)
	{
		e.printStackTrace();
	}
	//LCSLog.debug("### getSeasonLinkObject method execution END ###");
	return seasonLinkobj;
}
}
