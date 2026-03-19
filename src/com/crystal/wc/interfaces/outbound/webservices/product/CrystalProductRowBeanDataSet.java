package com.crystal.wc.interfaces.outbound.webservices.product;

import wt.part.WTPartMaster;
import wt.util.WTException;
import wt.util.WTPropertyVetoException;
import java.util.Map;
import java.util.*;

import com.crystal.wc.interfaces.outbound.webservices.util.CrystalFetchSAPCode;
import com.lcs.wc.db.FlexObject;
import com.lcs.wc.db.SearchResults;
import com.lcs.wc.product.LCSProduct;
import com.lcs.wc.product.LCSSKU;
import com.lcs.wc.season.LCSSeason;
import com.lcs.wc.season.LCSSeasonProductLink;
import com.lcs.wc.sizing.SizingQuery;
import com.lcs.wc.util.FormatHelper;
import com.lcs.wc.util.LCSLog;
import com.lcs.wc.util.LCSProperties;
import com.lcs.wc.util.VersionHelper;
import com.lcs.wc.season.LCSSeasonQuery;
import com.lcs.wc.util.LCSException;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

import com.lcs.wc.carewash.CareWashManager;
import com.lcs.wc.client.ClientContext;
import java.util.Locale;
import com.lcs.wc.season.LCSSeasonQuery;

/**
 * CrystalProductRowBeanDataSet.java
 * This class file will helps to set the Product Bean data to PI and It has calling methods 
 * from different classes and Below shown Calling classes,Methods details
 * CrystalFetchSAPCode.fetchSAPCodeWithCaps()-We have to pass the productObject and key name of the attribute.
 * CrystalFetchSAPCode.fetchSAPCode()-We have to pass the product object and Key name of the attribute
 * CrystalProductRowColorsBeanSet.salesColorCodeDat()- we have to pass link object to get the Sales colorcodes
 * Here is the process to send FlexPLM data to PI based on the attribute mapping to PI.
 * using WSDL we will get the attribute definition and Based on the attribute definition and PI rules
 * we are sending the FlexPLM data to PI.
 *
 */
public class CrystalProductRowBeanDataSet {
	
	
      private static   Boolean debug =LCSProperties.getBoolean("com.crystal.wc.interfaces.outbound.webservices.product.debug");

	//XMl Data
	private String xmlTransactionId="";
	private String xmlKeywords="";
	private String xmlItemCatGroup="";
	private String xmlStyleCode="";
    private String xmlStyleName="";
    private String xmlStyleStatus="";
    private String xmlFabricType="";
    //private String xmlPatternType="";
    private String xmlTheme="";
    private String xmlSector="";
    private String xmlCategory="";
    private String xmlBrandExtention="";
	private String xmlBrand="";
    private String xmlBusiness="";
    private String xmlUse="";
    private String xmlProductType="";
    private String xmlProductCycle="";
    private String xmlSourcingType="";
    private String xmlProductSubGroup="";
    private String xmlProductCharacteristic="";
    private String xmlProductUOM="";
    private String xmlProductComposition="";
    private String xmlSeasonName="";
    private String xmlActualSizes="";
	private String xmlVendorOrCustomerRefNo="";
    private String xmlCollection="";
	private String xmlNoOfPieces="";
	private String xmlIsProductSet="";
	//private String xmlCommerce="";
	private String xmlDescription="";
	private String xmlCareWashInstructions="";  
	private String xmlIsSpecial="";
	private String xmlLeadTime="";
	private String xmlTargetRetailPriceCostsheet="";
	private String xmlTargetRetailPrice="";
	private String xmlTargetCost="";
	private String xmlStyleVolume="";
	private String xmlVolumeUOM="";
	private String xmlActualRetailPrice="";
	private String xmlActualCost="";
	private String xmlActualStyleVolume="";
	private String xmlActualVolumeUOM="";
	private String xmlCountry="";
	private String xmlColorCycle="";
	private String xmlFormOfUse="";
	private String xmlFit="";
	private String xmlSetQuantity = "";
	private String xmlDestination = "";
	private String xmlDelicatePackaging = "";
   
    //Product Attributes.
    private static String FLEX_ATT_PRODUCT_STYLE_CODE="cvStyleNumber";
    private static String FLEX_ATT_PRODUCT_STYLE_NAME="cvStyleName";
    private static String FLEX_ATT_PRODUCT_STYLE_STATUS="cvStyleStatus";
    private static String FLEX_ATT_COLORWAY_STYLE_STATUS="cvSeasonalStatus";
    private static String FLEX_ATT_PRODUCT_ISPRODUCTSET="isProductSet";
    //private static String FLEX_ATT_PRODUCT_PATERN_TYPE="cvPatternType";
    private static String FLEX_ATT_PRODUCT_SECTOR="cvSector";
    private static String FLEX_ATT_PRODUCT_CATERGORY="cvCategory";
	
    private static String FLEX_ATT_PRODUCT_BRANDEXTENTION="cvBrandExtension";
	private static String FLEX_ATT_PRODUCT_BRAND="cvBrand";
	
    private static String FLEX_ATT_PRODUCT_BUSINESS="cvBusiness";
    private static String FLEX_ATT_PRODUCT_USE="cvUse";
    private static String FLEX_ATT_PRODUCT_PRODUCTTYPE="cvProductType";
    private static String FLEX_ATT_PRODUCT_PRODUCTCYCLE="cvProductCycle";
    private static String FLEX_ATT_PRODUCT_SOURCINGTYPE="cvSourcingType";
    private static String FLEX_ATT_PRODUCT_PRODUCTSUBGROUP="cvProductSubGroup";
    private static String FLEX_ATT_PRODUCT_PRODUCTCHARACTARISTIC="cvProductCharacteristic";
    private static String FLEX_ATT_PRODUCT_FABRIC_TYPE="cvFabricType";
    private static String FLEX_ATT_PRODUCT_THEME="cvTheme";
    private static String FLEX_ATT_PRODUCT_PRODUCTCOMPOSITION="cvProductComposition";
    private static String FLEX_ATT_PRODUCT_PRODUCT_UOM="cvProductUOM";
    private static String FLEX_ATT_PRODUCT_COLLECTION="cvCollection";
	private static String FLEX_ATT_PRODUCT_VENDOR_CUSTOMER_REF="cvVendorOrCustomerRefNo";
	private static String FLEX_ATT_PRODUCT_NUM_OF_PIECES="noOfPieces";
	//private static String FLEX_ATT_PRODUCT_ECOMMERCE="cvComments"; // CHECK KEY NAME WHEN DEPLOYING
	private static String FLEX_ATT_PRODUCT_DESCRIPTION="cvDescription";
	private static String FLEX_ATT_PRODUCT_CAREWASH="cvCareWashInstructions"; 
	private static String FLEX_ATT_PRODUCT_IS_SPECIAL="cvIsSpecial";
	private static String FLEX_ATT_PRODUCT_LEAD_TIME="cvLeadTime";
	private static String FLEX_ATT_PRODUCT_TARGER_RETAIL_PRICE="cvTargetRetailPriceCostsheet";
	private static String FLEX_ATT_PRODUCT_TARGET_RETAIL_PRICE="cvTargetRetailPrice"; 
	private static String FLEX_ATT_PRODUCT_TARGET_COST="cvTargetCost";
	private static String FLEX_ATT_PRODUCT_STYLE_VOLUME="cvStyleVolume";
	private static String FLEX_ATT_PRODUCT_VOLUME_UOM="cvVolumeUOM";
	private static String FLEX_ATT_PRODUCT_ACTUAL_RETAIL_PRICE="cvActualRetailPrice";
	private static String FLEX_ATT_PRODUCT_ACTUAL_COST="cvActualCost";
	private static String FLEX_ATT_PRODUCT_ACTUAL_STYLE_VOLUME="cvActualStyleVolume";
	private static String FLEX_ATT_PRODUCT_ACTUAL_VOLUME_UOM="cvActualVolumeUOM";
	private static String FLEX_ATT_PRODUCT_COUNTRY="cvCountry"; // NEED TO CREATE THIS ATTRIBUTE 
	private static String FLEX_ATT_PRODUCT_COLOR_CYCLE="cvColorCycle";
	//send to SAP Fit and form of use attribute at product level
	private static String FLEX_ATT_PRODUCT_FORM_OF_USE="cvFormOfUse";
	private static String FLEX_ATT_PRODUCT_FIT="cvFit";
	private static String FLEX_ATT_PRODUCT_KEYWORDS="cvKeywords";
	private static String FLEX_ATT_PRODUCT_SETQUANTITY = "setQuantity";
	private static String FLEX_ATT_PRODUCT_PREFDESTINATION = "CvPreDestination";
	private static String FLEX_ATT_PRODUCT_DELICATE_PACKAGING = "DelicatePackaging";
	
  
    static 
	{
		try {
			LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.product.productBOflexpath");
			
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	/**
	 * productDataToBean() This Method will helps to set the flexPLM product data to PLMProduct row bean
	 * And Currently all the data will go through based on the CrystalProcessor class.
	 * Here we have done only getting the data from flexPLM and Setting it to product bean. 
	 * @param spLink
	 * @param productObj
	 * @param skuSeason
	 * @param transId
	 * @param Event
	 * @param prodHierarchy
	 * @return productRowBean
	 * @throws WTException
	 * @throws WTPropertyVetoException
	 */
	public PLMProductRow[] productDataToBean(LCSSeasonProductLink spLink,LCSProduct productObj,LCSSKU skuSeason,
			Long transId,String Event,String prodHierarchy) throws WTException,WTPropertyVetoException{
			
		
		if(debug){
			LCSLog.debug("######Start of productDataToBean####");
		}
		
		int productRowCount=0;
		int productRowDataCount=1;
		
		PLMProductRow plmProductRowDataBean= new PLMProductRow();
		PLMProductRow[] productRowBean=new PLMProductRow[productRowDataCount];
	
		String strLinkType=spLink.getSeasonLinkType();
	
		//Check object is of type product link or sku link. - Veena removed this check as this needs to work for SKUSeasonLink
		//if("PRODUCT".equalsIgnoreCase(strLinkType)){
	
			//xmlTransactionId=transId.toString();
			//if(FormatHelper.hasContent(xmlTransactionId)){
				plmProductRowDataBean.setTransactionId(transId.toString());
			//}
			if(FormatHelper.hasContent(Event)){
				plmProductRowDataBean.setEventType(Event);
			}
			if(FormatHelper.hasContent(prodHierarchy)){
				plmProductRowDataBean.setProductTypeHierarchy(prodHierarchy);
			}
			if(debug){
				LCSLog.debug(">>xmlTransactionId>>"+xmlTransactionId+">>Event>>"+Event +">>prodHierarchy>>"+prodHierarchy);
			}
			/**
			 * is product set logic implemented here.
			 * The business requirement for this attribute -
			 * If the isProduct set attribute is checked the we have to set the Item category group as "ERLA".
			 * else we have send the ItemCatGroup as Normal.
			 * 
			 * */
			
			String isProductSet = (String)productObj.getValue(FLEX_ATT_PRODUCT_ISPRODUCTSET);
			///String strERLA="ERLA";
			String strNORM="NORM";
			xmlItemCatGroup=strNORM;

			plmProductRowDataBean.setItemCatGroup(xmlItemCatGroup);
			//As per new requirment S4 16 JULY 2021
		/*	if(isProductSet!=null){
				if(isProductSet.equalsIgnoreCase("true")){
					xmlItemCatGroup=strERLA;
					plmProductRowDataBean.setItemCatGroup(xmlItemCatGroup);
				}
			}*/
			
			Double tempCode=(Double)productObj.getValue(FLEX_ATT_PRODUCT_STYLE_CODE);
			int intVal=tempCode.intValue();
			xmlStyleCode=String.valueOf(intVal);
			//xmlStyleCode=String.valueOf(tempCode);
			if(FormatHelper.hasContent(xmlStyleCode)){
				plmProductRowDataBean.setStyleCode(xmlStyleCode);
			}
			else{
				plmProductRowDataBean.setStyleCode("");
			}
			
			xmlStyleName=(String)productObj.getValue(FLEX_ATT_PRODUCT_STYLE_NAME);
			if(FormatHelper.hasContent(xmlStyleName)){
				plmProductRowDataBean.setStyleName(xmlStyleName);
			}
			else{
				plmProductRowDataBean.setStyleName("");
			}
			
			xmlStyleStatus=(String)spLink.getValue(FLEX_ATT_PRODUCT_STYLE_STATUS);
			xmlStyleStatus = (String)CrystalFetchSAPCode.fetchSAPCODEForSPLink(spLink, FLEX_ATT_PRODUCT_STYLE_STATUS);
			
			//ToStyleStatus should be from Produce level always
			if ("SKU".equalsIgnoreCase(spLink.getSeasonLinkType())){
				LCSSeasonQuery seasonQuery = new LCSSeasonQuery();
				  LCSSeason season = (LCSSeason)VersionHelper.latestIterationOf(spLink.getSeasonMaster());
				  LCSSeasonProductLink seasonProdLink = seasonQuery.findSeasonProductLink(productObj, season);
				xmlStyleStatus=(String)seasonProdLink.getValue(FLEX_ATT_PRODUCT_STYLE_STATUS);
				xmlStyleStatus = (String)CrystalFetchSAPCode.fetchSAPCODEForSPLink(seasonProdLink, FLEX_ATT_PRODUCT_STYLE_STATUS);
			}
		    
			if(FormatHelper.hasContent(xmlStyleStatus)){
				plmProductRowDataBean.setStyleStatus(xmlStyleStatus);
			}
			else{
				plmProductRowDataBean.setStyleStatus("");
			}
				
				
			//---Care inst added--//
		/*	System.out.println("------getting care inst======skuSeason="+skuSeason);
			if (skuSeason != null){
				xmlCareInstruction=(String)skuSeason.getValue(FLEX_ATT_COLORWAY_CARE_INST);
				System.out.println("------care inst======="+xmlCareInstruction);
				
			if(FormatHelper.hasContent(xmlCareInstruction)){
				plmProductRowDataBean.setCareInstruction(xmlCareInstruction);
			}
			else{
				plmProductRowDataBean.setCareInstruction("");
			}
			}else{
				plmProductRowDataBean.setCareInstruction("");
			}*/
			
			
			
			//---//
			/*xmlPatternType=(String)productObj.getValue(FLEX_ATT_PRODUCT_PATERN_TYPE);
			if(FormatHelper.hasContent(xmlPatternType)){
				xmlPatternType=CrystalFetchSAPCode.fetchSAPCodeWithCaps(productObj, FLEX_ATT_PRODUCT_PATERN_TYPE);
				plmProductRowDataBean.setPatternType(xmlPatternType);
			}
			else{
				plmProductRowDataBean.setPatternType("");
			}
			*/
			if(debug){
				LCSLog.debug(">>xmlStyleCode>>"+xmlStyleCode+">>>>xmlStyleName>>"+xmlStyleName
						+"xmlStyleStatus"+xmlStyleStatus+"xmlStyleStatus>>"+xmlStyleStatus);
			}
			xmlSector=(String)productObj.getValue(FLEX_ATT_PRODUCT_SECTOR);
			xmlSector=(String)CrystalFetchSAPCode.fetchSAPCode(productObj, FLEX_ATT_PRODUCT_SECTOR);
			if(FormatHelper.hasContent(xmlSector)){
				//xmlSector = productObj.getFlexType().getAttribute(FLEX_ATT_PRODUCT_SECTOR).getAttValueList().getValue(xmlSector,com.lcs.wc.client.ClientContext.getContext().getLocale());
				plmProductRowDataBean.setSector(xmlSector);
			}
			else{
				plmProductRowDataBean.setSector("");
			}
			
			xmlCollection=(String)productObj.getValue(FLEX_ATT_PRODUCT_COLLECTION);
			if(FormatHelper.hasContent(xmlCollection)){
				xmlCollection=(String)CrystalFetchSAPCode.fetchSAPCodeWithCaps(productObj, FLEX_ATT_PRODUCT_COLLECTION);
				//xmlCollection = productObj.getFlexType().getAttribute(FLEX_ATT_PRODUCT_COLLECTION).getAttValueList().getValue(xmlCollection,com.lcs.wc.client.ClientContext.getContext().getLocale());
				plmProductRowDataBean.setCollection(xmlCollection);
			}
			else{
				plmProductRowDataBean.setCollection("");
			}
			
			xmlCategory=(String)productObj.getValue(FLEX_ATT_PRODUCT_CATERGORY);
			if(FormatHelper.hasContent(xmlCategory)){
				xmlCategory=(String)CrystalFetchSAPCode.fetchSAPCodeWithCaps(productObj, FLEX_ATT_PRODUCT_CATERGORY);
				plmProductRowDataBean.setCategory(xmlCategory);
			}
			else{
				plmProductRowDataBean.setCategory("");
			}
			
			xmlBrandExtention=(String)productObj.getValue(FLEX_ATT_PRODUCT_BRANDEXTENTION);
			if(FormatHelper.hasContent(xmlBrandExtention)){
				xmlBrandExtention=(String)CrystalFetchSAPCode.fetchSAPCodeWithCaps(productObj,FLEX_ATT_PRODUCT_BRANDEXTENTION);
				plmProductRowDataBean.setBrandExtention(xmlBrandExtention);
			}
			else{
				plmProductRowDataBean.setBrandExtention("");
			}
			
			xmlKeywords=(String)productObj.getValue(FLEX_ATT_PRODUCT_KEYWORDS);
			if(FormatHelper.hasContent(xmlKeywords)){
			//	xmlKeywords=(String)CrystalFetchSAPCode.fetchSAPCodeWithCaps(productObj, FLEX_ATT_PRODUCT_KEYWORDS);
				plmProductRowDataBean.setKeywords(xmlKeywords);
			}
			else{
				plmProductRowDataBean.setKeywords("");
				
			}
			
			xmlDestination=(String)productObj.getValue(FLEX_ATT_PRODUCT_PREFDESTINATION);
			if(FormatHelper.hasContent(xmlDestination)){
				xmlDestination=(String)CrystalFetchSAPCode.fetchSAPCode(productObj, FLEX_ATT_PRODUCT_PREFDESTINATION);
				plmProductRowDataBean.setDestination(xmlDestination);
			}
			else{
				plmProductRowDataBean.setDestination("");
			}
			
			String strDelicatePackaging=(String)productObj.getValue(FLEX_ATT_PRODUCT_DELICATE_PACKAGING);
			xmlDelicatePackaging = (String)(productObj.getFlexType().getAttribute(FLEX_ATT_PRODUCT_DELICATE_PACKAGING).getAttValueList().getValueFromValueStore(strDelicatePackaging, "SAP CODE"));
				
			if(FormatHelper.hasContent(xmlDelicatePackaging)){
				plmProductRowDataBean.setDelicatePackaging(xmlDelicatePackaging);
			}
			else{
				plmProductRowDataBean.setDelicatePackaging("");
			}
			
			//16 july 2021
			
			//String strAttValue=(String)productObj.getValue(FLEX_ATT_PRODUCT_BRAND);
			//xmlBrand = (String)(productObj.getFlexType().getAttribute(FLEX_ATT_PRODUCT_BRAND).getAttValueList().getValue(strAttValue, java.util.Locale.getDefault()));
			//System.out.println("xmlBrand====="+xmlBrand);
			String strAttValue=(String)productObj.getValue(FLEX_ATT_PRODUCT_BRAND);
			xmlBrand = (String)(productObj.getFlexType().getAttribute(FLEX_ATT_PRODUCT_BRAND).getAttValueList().getValueFromValueStore(strAttValue, "SAP Code"));
				
			if(FormatHelper.hasContent(xmlBrand)){
				plmProductRowDataBean.setBrand(xmlBrand);
			}
			else{
				plmProductRowDataBean.setBrand("");
			}
			
			xmlBusiness=(String)productObj.getValue(FLEX_ATT_PRODUCT_BUSINESS);
			if(FormatHelper.hasContent(xmlBusiness)){
				xmlBusiness=(String)CrystalFetchSAPCode.fetchSAPCodeWithCaps(productObj, FLEX_ATT_PRODUCT_BUSINESS);
				plmProductRowDataBean.setBusiness(xmlBusiness);
			}
			else{
				plmProductRowDataBean.setBusiness("");
			}
			
			xmlUse=(String)productObj.getValue(FLEX_ATT_PRODUCT_USE);
			if(FormatHelper.hasContent(xmlUse)){
				xmlUse=(String)CrystalFetchSAPCode.fetchSAPCodeWithCaps(productObj, FLEX_ATT_PRODUCT_USE);
				plmProductRowDataBean.setUse(xmlUse);
			}
			else{
				plmProductRowDataBean.setUse("");
			}
			
			xmlProductType=(String)productObj.getValue(FLEX_ATT_PRODUCT_PRODUCTTYPE);
			if(FormatHelper.hasContent(xmlProductType)){
				xmlProductType=(String)CrystalFetchSAPCode.fetchSAPCodeWithCaps(productObj, FLEX_ATT_PRODUCT_PRODUCTTYPE);
				plmProductRowDataBean.setProductType(xmlProductType);
			}
			else{
				plmProductRowDataBean.setProductType("");
			}
			
			xmlProductCycle=(String)productObj.getValue(FLEX_ATT_PRODUCT_PRODUCTCYCLE);
			if(FormatHelper.hasContent(xmlProductCycle)){
				xmlProductCycle=(String)CrystalFetchSAPCode.fetchSAPCodeWithCaps(productObj,FLEX_ATT_PRODUCT_PRODUCTCYCLE);
				plmProductRowDataBean.setProductCycle(xmlProductCycle);
			}
			else{
				plmProductRowDataBean.setProductCycle("");
			}
			
			xmlSourcingType =(String)productObj.getValue(FLEX_ATT_PRODUCT_SOURCINGTYPE);
			if(FormatHelper.hasContent(xmlSourcingType)){
				xmlSourcingType=(String)CrystalFetchSAPCode.fetchSAPCodeWithCaps(productObj, FLEX_ATT_PRODUCT_SOURCINGTYPE);
				plmProductRowDataBean.setSourcingType(xmlSourcingType);
			}
			else{
				plmProductRowDataBean.setSourcingType("");
			}
			
			xmlProductSubGroup =(String)productObj.getValue(FLEX_ATT_PRODUCT_PRODUCTSUBGROUP);
			if(FormatHelper.hasContent(xmlProductSubGroup)){
				xmlProductSubGroup=(String)CrystalFetchSAPCode.fetchSAPCodeWithCaps(productObj, FLEX_ATT_PRODUCT_PRODUCTSUBGROUP);
				plmProductRowDataBean.setProductSubGroup(xmlProductSubGroup);
			}
			else{
				plmProductRowDataBean.setProductSubGroup("");
			}
			
			xmlProductCharacteristic=(String)productObj.getValue(FLEX_ATT_PRODUCT_PRODUCTCHARACTARISTIC);
			if(FormatHelper.hasContent(xmlProductCharacteristic)){
				xmlProductCharacteristic=(String)CrystalFetchSAPCode.fetchSAPCodeWithCaps(productObj, FLEX_ATT_PRODUCT_PRODUCTCHARACTARISTIC);
				plmProductRowDataBean.setProductCharacteristic(xmlProductCharacteristic);
			}
			else{
				plmProductRowDataBean.setProductCharacteristic("");
			}
		
			WTPartMaster seasonMaster=spLink.getSeasonMaster();
			LCSSeason season=(LCSSeason) VersionHelper.latestIterationOf(seasonMaster);
			
			SizingQuery sizeQuery=new SizingQuery();
			LCSProduct prod = (LCSProduct)VersionHelper.latestIterationOf(productObj);
			
			String actualSizeRanges="";
			SearchResults resultsPSD=sizeQuery.findPSDByProductAndSeason(null, prod, season, null, null, null);
			
			if (resultsPSD != null && resultsPSD.getResultsFound() > 0) {
				FlexObject flexobj = (FlexObject) resultsPSD.getResults().firstElement();
				actualSizeRanges=(String) flexobj.get("PRODUCTSIZECATEGORY.SIZEVALUES");
				actualSizeRanges = actualSizeRanges.replace("|~*~|", ",");
			}
			
			xmlActualSizes= actualSizeRanges;
			if(FormatHelper.hasContent(xmlActualSizes)){
				plmProductRowDataBean.setActualSizes(xmlActualSizes);
			}
			else{
				plmProductRowDataBean.setActualSizes("");
			}
			xmlFabricType=(String)productObj.getValue(FLEX_ATT_PRODUCT_FABRIC_TYPE);
		
			if(FormatHelper.hasContent(xmlFabricType)){
				xmlFabricType=(String)CrystalFetchSAPCode.fetchSAPCodeWithCaps(productObj, FLEX_ATT_PRODUCT_FABRIC_TYPE);
				plmProductRowDataBean.setFabricType(xmlFabricType);
			}
			else{
				plmProductRowDataBean.setFabricType("");
			}
			
			xmlTheme=(String)productObj.getValue(FLEX_ATT_PRODUCT_THEME);
		
			if(FormatHelper.hasContent(xmlTheme)){
				xmlTheme=(String)CrystalFetchSAPCode.fetchSAPCodeWithCaps(productObj, FLEX_ATT_PRODUCT_THEME);
				plmProductRowDataBean.setTheme(xmlTheme);
			}else{
				plmProductRowDataBean.setTheme("");
			}
			
			
			
			xmlSeasonName=(String)season.getName();
			if(FormatHelper.hasContent(xmlSeasonName)){
				plmProductRowDataBean.setSeasonName(xmlSeasonName);
				}
			else{
				plmProductRowDataBean.setSeasonName("");
			}
			xmlProductUOM = (String)productObj.getValue(FLEX_ATT_PRODUCT_PRODUCT_UOM);
			if(FormatHelper.hasContent(xmlProductUOM)){
				xmlProductUOM =(String)CrystalFetchSAPCode.fetchSAPCodeWithCaps(productObj, FLEX_ATT_PRODUCT_PRODUCT_UOM);
				plmProductRowDataBean.setProductUOM(xmlProductUOM);
			}else
			{  
				plmProductRowDataBean.setProductUOM("");
			}
			
			//send to SAP Fit and form of use attribute at product level--Start--
			xmlFormOfUse = (String)productObj.getValue(FLEX_ATT_PRODUCT_FORM_OF_USE);
			
			if(FormatHelper.hasContent(xmlFormOfUse)){
				xmlFormOfUse =(String)CrystalFetchSAPCode.fetchSAPCodeWithCaps(productObj, FLEX_ATT_PRODUCT_FORM_OF_USE);
				
				plmProductRowDataBean.setFormOfUse(xmlFormOfUse);
			}else
			{  
				plmProductRowDataBean.setFormOfUse("");
			}
			
			xmlFit = (String)productObj.getValue(FLEX_ATT_PRODUCT_FIT);
			
			if(FormatHelper.hasContent(xmlFit)){
				xmlFit =(String)CrystalFetchSAPCode.fetchSAPCodeWithCaps(productObj, FLEX_ATT_PRODUCT_FIT);
				
				plmProductRowDataBean.setFit(xmlFit);
			}else
			{  
				plmProductRowDataBean.setFit("");
			}
			//End
			
			xmlProductComposition=(String)productObj.getValue(FLEX_ATT_PRODUCT_PRODUCTCOMPOSITION);
			if(FormatHelper.hasContent(xmlProductComposition)){
				//xmlProductComposition = productObj.getFlexType().getAttribute(FLEX_ATT_PRODUCT_PRODUCTCOMPOSITION).getAttValueList().getValue(xmlProductComposition,com.lcs.wc.client.ClientContext.getContext().getLocale());
				xmlProductComposition=CrystalFetchSAPCode.fetchSAPCode(productObj,FLEX_ATT_PRODUCT_PRODUCTCOMPOSITION);
				plmProductRowDataBean.setProductComposition(replaceSpecialCharactersInString(xmlProductComposition));
			}
			else{
				plmProductRowDataBean.setProductComposition("");
			}
			
			//added 19th march 18 for batch6 
			xmlVendorOrCustomerRefNo=(String)productObj.getValue(FLEX_ATT_PRODUCT_VENDOR_CUSTOMER_REF);
			if(FormatHelper.hasContent(xmlVendorOrCustomerRefNo)){
				plmProductRowDataBean.setVendorCustomerRef(xmlVendorOrCustomerRefNo);
			}
			else{
				plmProductRowDataBean.setVendorCustomerRef("");
			}
			
			xmlNoOfPieces=(String)productObj.getValue(FLEX_ATT_PRODUCT_NUM_OF_PIECES);
			if(FormatHelper.hasContent(xmlNoOfPieces)){
				plmProductRowDataBean.setNoOfPieces(xmlNoOfPieces);
			}
			else{
				plmProductRowDataBean.setNoOfPieces("");
			}
			
			xmlIsProductSet= (String)productObj.getValue(FLEX_ATT_PRODUCT_ISPRODUCTSET);
			if(xmlIsProductSet!=null){
				if(xmlIsProductSet.equalsIgnoreCase("true")){
					plmProductRowDataBean.setIsProductSet(xmlIsProductSet);
				}	
				else if(xmlIsProductSet.equalsIgnoreCase("false")){
					plmProductRowDataBean.setIsProductSet(xmlIsProductSet);
				}
			}	
			else
			{
				plmProductRowDataBean.setIsProductSet("");
			}
			
			/*xmlCommerce=(String)productObj.getValue(FLEX_ATT_PRODUCT_ECOMMERCE);
			if(FormatHelper.hasContent(xmlCommerce)){
				plmProductRowDataBean.setCommerce(xmlCommerce);
			}
			else{
				plmProductRowDataBean.setCommerce("");
			} */
			
			xmlDescription=(String)productObj.getValue(FLEX_ATT_PRODUCT_DESCRIPTION);
			if(FormatHelper.hasContent(xmlDescription)){
				plmProductRowDataBean.setDescription(xmlDescription);
			}
			else{
				plmProductRowDataBean.setDescription("");
			} 
			
		
		String careWashImagesVal = (String) prod.getValue(FLEX_ATT_PRODUCT_CAREWASH); 
		ArrayList<String> carewashValues  = getCareWashDetails( prod ,careWashImagesVal);
		if(carewashValues != null){
			for(String careWashText : carewashValues) {
				xmlCareWashInstructions = xmlCareWashInstructions + careWashText;
			}
		}
		if(FormatHelper.hasContent(xmlCareWashInstructions)){
				plmProductRowDataBean.setCareWashInstructions(xmlCareWashInstructions);
			}
			else{
				plmProductRowDataBean.setCareWashInstructions("");
			} 
			
		
			
			xmlIsSpecial = (String)productObj.getValue(FLEX_ATT_PRODUCT_IS_SPECIAL);
			if(xmlIsSpecial!=null){
				if(xmlIsSpecial.equalsIgnoreCase("true")){
					plmProductRowDataBean.setIsSpecial(xmlIsSpecial);
				}	
				else if(xmlIsSpecial.equalsIgnoreCase("false")){
					plmProductRowDataBean.setIsSpecial(xmlIsSpecial);
				}
			}	
			else
			{
				plmProductRowDataBean.setIsSpecial("");
			}
			
			xmlLeadTime=(String)productObj.getValue(FLEX_ATT_PRODUCT_LEAD_TIME);
			xmlLeadTime = productObj.getFlexType().getAttribute(FLEX_ATT_PRODUCT_LEAD_TIME).getAttValueList().getValue(xmlLeadTime,com.lcs.wc.client.ClientContext.getContext().getLocale());
				if(xmlLeadTime != null && FormatHelper.hasContent(xmlLeadTime)){
				plmProductRowDataBean.setLeadTime(xmlLeadTime);
				}
				else{
					plmProductRowDataBean.setLeadTime("");
				}
			
			 Double tempTargetRetailPriceCostsheet = (Double)productObj.getValue(FLEX_ATT_PRODUCT_TARGER_RETAIL_PRICE);
			 int intValTR = tempTargetRetailPriceCostsheet.intValue();
			 xmlTargetRetailPriceCostsheet=String.valueOf(intValTR);
			   if(xmlTargetRetailPriceCostsheet != null && FormatHelper.hasContent(xmlTargetRetailPriceCostsheet)){
					plmProductRowDataBean.setTargetRetailPriceForCostsheet(xmlTargetRetailPriceCostsheet);
				}
				else{
					plmProductRowDataBean.setTargetRetailPriceForCostsheet("");
				}
				
			if ("SKU".equalsIgnoreCase(spLink.getSeasonLinkType())){
					LCSSeasonProductLink spskuLink = (new LCSSeasonQuery()).findSeasonProductLink(prod,season);
					Double tempTargetRetailPrice = (Double)spskuLink.getValue(FLEX_ATT_PRODUCT_TARGET_RETAIL_PRICE);
					int intValTRP = tempTargetRetailPrice.intValue();
					xmlTargetRetailPrice=String.valueOf(intValTRP);
				}else{
				 Double tempTargetRetailPrice = (Double)spLink.getValue(FLEX_ATT_PRODUCT_TARGET_RETAIL_PRICE);
				 int intValTRP = tempTargetRetailPrice.intValue();
				 xmlTargetRetailPrice=String.valueOf(intValTRP);
				}
				 if(xmlTargetRetailPrice != null && FormatHelper.hasContent(xmlTargetRetailPrice)){
						plmProductRowDataBean.setTargetRetailPrice(xmlTargetRetailPrice);
					}
					else{
						plmProductRowDataBean.setTargetRetailPrice("");
					}
			
			
			if ("SKU".equalsIgnoreCase(spLink.getSeasonLinkType())){
				 LCSSeasonProductLink spskuLink = (new LCSSeasonQuery()).findSeasonProductLink(prod,season);
				Double tempTargetCost = (Double)spskuLink.getValue(FLEX_ATT_PRODUCT_TARGET_COST);
				int intValTC = tempTargetCost.intValue();
				xmlTargetCost=String.valueOf(intValTC);
				 }else{
				 Double tempTargetCost = (Double)spLink.getValue(FLEX_ATT_PRODUCT_TARGET_COST);
				 int intValTC = tempTargetCost.intValue();
				 xmlTargetCost=String.valueOf(intValTC);
				 }
				   if(xmlTargetCost != null && FormatHelper.hasContent(xmlTargetCost)){
						plmProductRowDataBean.setTargetCost(xmlTargetCost);
					}
					else{
						plmProductRowDataBean.setTargetCost("");
					}	
				
			
			if ("SKU".equalsIgnoreCase(spLink.getSeasonLinkType())){
				LCSSeasonProductLink spskuLink = (new LCSSeasonQuery()).findSeasonProductLink(prod,season);
				Double tempStyleVolume = (Double)spskuLink.getValue(FLEX_ATT_PRODUCT_STYLE_VOLUME);
				int intValSV = tempStyleVolume.intValue();
				xmlStyleVolume=String.valueOf(intValSV);
			 }else{
			 Double tempStyleVolume = (Double)spLink.getValue(FLEX_ATT_PRODUCT_STYLE_VOLUME);
			 int intValSV = tempStyleVolume.intValue();
			 xmlStyleVolume=String.valueOf(intValSV);
			 }
			   if(xmlStyleVolume != null && FormatHelper.hasContent(xmlStyleVolume)){
					plmProductRowDataBean.setStyleVolume(xmlStyleVolume);
				}
				else{
					plmProductRowDataBean.setStyleVolume("");
				}	
			
			
			if ("SKU".equalsIgnoreCase(spLink.getSeasonLinkType())){
			LCSSeasonProductLink spskuLink = (new LCSSeasonQuery()).findSeasonProductLink(prod,season);
			xmlVolumeUOM=(String)spskuLink.getValue(FLEX_ATT_PRODUCT_VOLUME_UOM);
			xmlVolumeUOM=(String)CrystalFetchSAPCode.fetchSAPCODEForSPLink(spskuLink, FLEX_ATT_PRODUCT_VOLUME_UOM);
			}else{
			xmlVolumeUOM=(String)spLink.getValue(FLEX_ATT_PRODUCT_VOLUME_UOM);
			xmlVolumeUOM=(String)CrystalFetchSAPCode.fetchSAPCODEForSPLink(spLink, FLEX_ATT_PRODUCT_VOLUME_UOM);
			}
			if(FormatHelper.hasContent(xmlVolumeUOM)){
				
				plmProductRowDataBean.setVolumeUOM(xmlVolumeUOM);
			}
			else{
				plmProductRowDataBean.setVolumeUOM("");
			}	
			
			
		if ("SKU".equalsIgnoreCase(spLink.getSeasonLinkType())){
			LCSSeasonProductLink spskuLink = (new LCSSeasonQuery()).findSeasonProductLink(prod,season);
			Double tempactualRetailPrice = (Double)spskuLink.getValue(FLEX_ATT_PRODUCT_ACTUAL_RETAIL_PRICE);
			 int intValARV = tempactualRetailPrice.intValue();
			 xmlActualRetailPrice=String.valueOf(intValARV);
			 }else{
			 Double tempactualRetailPrice = (Double)spLink.getValue(FLEX_ATT_PRODUCT_ACTUAL_RETAIL_PRICE);
			 int intValARV = tempactualRetailPrice.intValue();
			 xmlActualRetailPrice=String.valueOf(intValARV);
			 }
			   if(xmlActualRetailPrice != null && FormatHelper.hasContent(xmlActualRetailPrice)){
					plmProductRowDataBean.setActualRetailPrice(xmlActualRetailPrice);
				}
				else{
					plmProductRowDataBean.setActualRetailPrice("");
				}	
		
		if ("SKU".equalsIgnoreCase(spLink.getSeasonLinkType())){
			LCSSeasonProductLink spskuLink = (new LCSSeasonQuery()).findSeasonProductLink(prod,season);
			Double tempactualCost = (Double)spskuLink.getValue(FLEX_ATT_PRODUCT_ACTUAL_COST);
			 int intValAC = tempactualCost.intValue();
			 xmlActualCost=String.valueOf(intValAC);
			 }else{
			 Double tempactualCost = (Double)spLink.getValue(FLEX_ATT_PRODUCT_ACTUAL_COST);
			 int intValAC = tempactualCost.intValue();
			 xmlActualCost=String.valueOf(intValAC);
			 }
			   if(xmlActualCost != null && FormatHelper.hasContent(xmlActualCost)){
					plmProductRowDataBean.setActualCost(xmlActualCost);
				}
				else{
					plmProductRowDataBean.setActualCost("");
				}	
	
			
		if ("SKU".equalsIgnoreCase(spLink.getSeasonLinkType())){
			LCSSeasonProductLink spskuLink = (new LCSSeasonQuery()).findSeasonProductLink(prod,season);
			Double tempactualStyleVolume = (Double)spskuLink.getValue(FLEX_ATT_PRODUCT_ACTUAL_STYLE_VOLUME);
			 int intValASV = tempactualStyleVolume.intValue();
			 xmlActualStyleVolume=String.valueOf(intValASV);
			 }else{
			 Double tempactualStyleVolume = (Double)spLink.getValue(FLEX_ATT_PRODUCT_ACTUAL_STYLE_VOLUME);
			 int intValASV = tempactualStyleVolume.intValue();
			 xmlActualStyleVolume=String.valueOf(intValASV);
			 }
			   if(xmlActualStyleVolume != null && FormatHelper.hasContent(xmlActualStyleVolume)){
					plmProductRowDataBean.setActualStyleVolume(xmlActualStyleVolume);
				}
				else{
					plmProductRowDataBean.setActualStyleVolume("");
				}	
		
			
		if ("SKU".equalsIgnoreCase(spLink.getSeasonLinkType())){
			LCSSeasonProductLink spskuLink = (new LCSSeasonQuery()).findSeasonProductLink(prod,season);
			xmlActualVolumeUOM=(String)spskuLink.getValue(FLEX_ATT_PRODUCT_ACTUAL_VOLUME_UOM);
			xmlActualVolumeUOM=(String)CrystalFetchSAPCode.fetchSAPCODEForSPLink(spskuLink, FLEX_ATT_PRODUCT_ACTUAL_VOLUME_UOM);
			}else{
			xmlActualVolumeUOM=(String)spLink.getValue(FLEX_ATT_PRODUCT_ACTUAL_VOLUME_UOM);
			xmlActualVolumeUOM=(String)CrystalFetchSAPCode.fetchSAPCODEForSPLink(spLink, FLEX_ATT_PRODUCT_ACTUAL_VOLUME_UOM);
			}
			if(FormatHelper.hasContent(xmlActualVolumeUOM)){
				
				plmProductRowDataBean.setActualVolumeUOM(xmlActualVolumeUOM);
			}
			else{
				plmProductRowDataBean.setActualVolumeUOM("");
			}	
	
			
			xmlCountry=(String)productObj.getValue(FLEX_ATT_PRODUCT_COUNTRY);
			xmlCountry=(String)CrystalFetchSAPCode.fetchSAPCodeWithCaps(productObj, FLEX_ATT_PRODUCT_COUNTRY);
			if(FormatHelper.hasContent(xmlCountry)){
				
				plmProductRowDataBean.setCountry(xmlCountry);
			}
			else{
				plmProductRowDataBean.setCountry("");
			}
 Double quantity = (Double)productObj.getValue(FLEX_ATT_PRODUCT_SETQUANTITY);
    int tempQuantity = quantity.intValue();
    this.xmlSetQuantity = String.valueOf(tempQuantity);
    if (this.xmlSetQuantity != null && FormatHelper.hasContent(this.xmlSetQuantity)) {
      plmProductRowDataBean.setSetQuantity(this.xmlSetQuantity);
    } else {
      plmProductRowDataBean.setSetQuantity("");
    }
			//Setting the sales color code details for the bean using crystalProductRowColorsBeanset class.
			PLMProductRowColors[] productRowColBeanDataSet=CrystalProductRowColorsBeanSet.salesColorCodeData(spLink,plmProductRowDataBean);
		
			plmProductRowDataBean.setColors(productRowColBeanDataSet);
			
			productRowBean[productRowCount]=plmProductRowDataBean;
			productRowCount++;
		//}
		
		return productRowBean;
	}
	
	/**
	 * This method will helps to replace the special characters from the incoming 
	 * string and It will return with final without special character data.
	 * @param string
	 * @return finalString
	 */
	public String replaceSpecialCharactersInString(String string)
	{
		String splitString[] = string.split(":?\\|\\~\\*\\~\\|");
		String finalString = "";
		for(int i=0;i<splitString.length;i++)
		{
			if(i == splitString.length-1){
				finalString = finalString+splitString[i];
			}
			else{
				finalString = splitString[i]+", ";
			}
		}
		return finalString;
	}
	
		public static ArrayList<String> getCareWashDetails(LCSProduct productObject,String careWashImagesVal) throws WTException , LCSException {
                  ArrayList<String> careWashArray = new ArrayList<String>();
                      HashMap<String, String> careWashobj = new HashMap<String, String>();
                              
                        if (FormatHelper.hasContent(careWashImagesVal)){
										   
							String washText = CareWashManager.getText("wash",Locale.getDefault().toString(),careWashImagesVal.substring(0, 1));
												
                            String bleachText = CareWashManager.getText("bleach", Locale.getDefault().toString(),careWashImagesVal.substring(1, 2));  
												
                             String ironText = CareWashManager.getText("iron", Locale.getDefault().toString(),careWashImagesVal.substring(2, 3));
                                               
                            String dryCleanText = CareWashManager.getText("dryClean", Locale.getDefault().toString(),careWashImagesVal.substring(3, 4));
												
                            String dryText = CareWashManager.getText("dry", Locale.getDefault().toString(),careWashImagesVal.substring(4, 5));     
                            StringBuffer sbCareWashText = new StringBuffer();
							sbCareWashText.append(washText).append(";")
										.append(bleachText).append(";")
										.append(ironText).append(";")
										.append(dryCleanText).append(";")
										.append(dryText);
												
								careWashArray.add(sbCareWashText.toString());
                        }
                            return careWashArray;
                }

	
}
