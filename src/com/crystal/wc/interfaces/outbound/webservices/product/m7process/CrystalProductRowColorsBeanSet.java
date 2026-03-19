package com.crystal.wc.interfaces.outbound.webservices.product.m7process;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;

import wt.part.WTPartMaster;
import wt.util.WTException;
import wt.util.WTPropertyVetoException;

import com.crystal.wc.interfaces.outbound.webservices.util.CrystalIntegrationHelper;
import com.lcs.wc.foundation.LCSQuery;
import com.lcs.wc.product.LCSProduct;
import com.lcs.wc.product.LCSSKU;
import com.lcs.wc.product.ProductHeaderQuery;
import com.lcs.wc.season.LCSSeason;
import com.lcs.wc.season.LCSSeasonProductLink;
import com.lcs.wc.season.SeasonProductLocator;
import com.lcs.wc.util.LCSLog;
import com.lcs.wc.util.VersionHelper;
import com.lcs.wc.util.FormatHelper;
import com.lcs.wc.util.MultiCharDelimStringTokenizer;

/**
 * CrystalProductRowColorsBeanSet.java
 * This class will helps to set the Sales color code data to PI, Here we implemented
 * the logic based on number of Colorways present for the product and For each colorway
 * how many sales colorway codes are present & from each colorway we are fetching the 
 * Sales colorway code and sending to PI with Product bean.
 *
 */
public class CrystalProductRowColorsBeanSet {
	
	private static String xmlSalesColorCode="";
	private static String xmlColorCycle="";
	private static String xmlCareInstruction="";
	private static String FLEX_ATT_COLORWAY_CARE_INST = "cvCareInstruction";
	private static String xmlReusable ="";
	private static String FLEX_ATT_COLORWAY_REUSABLE= "cvReusable";
	private static String xmlCommerce="";
	private static String FLEX_ATT_PRODUCT_ECOMMERCE="comments"; // CHECK KEY NAME WHEN DEPLOYING
	private static String xmlPatternType="";
	private static String FLEX_ATT_PRODUCT_PATERN_TYPE="patternType";
	private static String xmlSustainable="";
	private static String FLEX_ATT_SUSTAINABLE="cvMultiSustainable";
	
	/**
	 * salesColorCodeData method will helps to set the array of sales color code data to plmProductRowColorDataBean
	 * This logic is based on for a product from each colorway we are fetching the 
	 * Sales colorway code and sending to PI with Product bean.
	 * @param linkObj
	 * @param plmProductRowDataBean 
	 * @return
	 * @throws WTPropertyVetoException
	 * @throws WTException
	 */
	public static PLMProductRowColors[] salesColorCodeData(LCSSeasonProductLink linkObj, PLMProductRow plmProductRowDataBean ) throws WTPropertyVetoException, WTException{
		
		
		LCSLog.debug("#### start of the salesColorCodeData method####");
		
			int colorCollCount=0;
			int noOfSKUs=0;
			LCSSKU sku=null;
			Collection<?> collOfColorway=null;
			LCSSeason season=null;
			LCSProduct product =SeasonProductLocator.getProductSeasonRev(linkObj);
			PLMProductRowColors[] productColorRowArray = null;
			WTPartMaster seasonMaster= product.getSeasonMaster();
			if(seasonMaster!=null){
				season=(LCSSeason) VersionHelper.latestIterationOf(seasonMaster);
				collOfColorway=getSkusFromProductSeason(product,season);
				if(!collOfColorway.isEmpty()){
					noOfSKUs=collOfColorway.size();
				}
			}	
			ArrayList<String> list=new ArrayList<String>();
			
				if(noOfSKUs>0){
					Iterator<?> collIter= collOfColorway.iterator();
					 productColorRowArray=new 	PLMProductRowColors[noOfSKUs];
					//int colorCollCount = 0;
					while(collIter.hasNext())
					{
						sku =(LCSSKU)collIter.next();
						xmlSalesColorCode=CrystalIntegrationHelper.fetchSkuColorCodes(sku, season);
						String tempColorCycle =  CrystalIntegrationHelper.fetchSalesColorCycleCodes(sku, season);
						xmlCareInstruction=(String)sku.getValue(FLEX_ATT_COLORWAY_CARE_INST);
						xmlReusable = (String)sku.getValue(FLEX_ATT_COLORWAY_REUSABLE);
						xmlCommerce=(String)sku.getValue(FLEX_ATT_PRODUCT_ECOMMERCE);
						xmlPatternType=(String)sku.getValue(FLEX_ATT_PRODUCT_PATERN_TYPE);
						xmlSustainable=(String)sku.getValue(FLEX_ATT_SUSTAINABLE);
						
						if(xmlCareInstruction == null){
						xmlCareInstruction="";
						}
						PLMProductRowColors plmProductRowColorDataBean=new PLMProductRowColors();
						if(tempColorCycle != null){
							xmlColorCycle = tempColorCycle + " ,"+xmlColorCycle;
							}
						if(xmlReusable!=null){
							if(xmlReusable.equalsIgnoreCase("true")){
							plmProductRowColorDataBean.setReusable(xmlReusable);
							}	
							else if(xmlReusable.equalsIgnoreCase("false")){
							plmProductRowColorDataBean.setReusable(xmlReusable);
							}
						}
						else{
							plmProductRowColorDataBean.setReusable("");
						}
				//13 sept 2021 changes in sustainable attribute
						if(xmlSustainable!=null){
							String displayValue = "";
							MultiCharDelimStringTokenizer multiCharDelimTokenizer = new MultiCharDelimStringTokenizer(xmlSustainable, "|~*~|");
							String tempDisplay = "";
							
							while (multiCharDelimTokenizer.hasMoreElements()) {
							tempDisplay = sku.getFlexType().getAttribute(FLEX_ATT_SUSTAINABLE).getAttValueList().getValueFromValueStore(multiCharDelimTokenizer.nextToken().trim(), "SAP CODE");
							if (FormatHelper.hasContent(displayValue)) {
									if (FormatHelper.hasContent(tempDisplay)) {
										displayValue = displayValue + "," + tempDisplay;}
									} else {
									displayValue = tempDisplay;}
								}
								xmlSustainable=displayValue;
								plmProductRowColorDataBean.setSustainable(xmlSustainable);
						}
						else{
							plmProductRowColorDataBean.setSustainable("");
						}
							/*if(xmlSustainable.equalsIgnoreCase("true")){
							plmProductRowColorDataBean.setSustainable(xmlSustainable);
							}	
							else if(xmlSustainable.equalsIgnoreCase("false")){
							plmProductRowColorDataBean.setSustainable(xmlSustainable);
							}*/
							
						
						if(FormatHelper.hasContent(xmlCommerce)){
							plmProductRowColorDataBean.setEcommerceDescription(xmlCommerce);
						}
						else{
							plmProductRowColorDataBean.setEcommerceDescription("");
							}
							
						if(FormatHelper.hasContent(xmlPatternType)){
						
						xmlPatternType = sku.getFlexType().getAttribute(FLEX_ATT_PRODUCT_PATERN_TYPE).getAttValueList().getValueFromValueStore(xmlPatternType, "SAP CODE");
					
							plmProductRowColorDataBean.setPatternType(xmlPatternType);
						}
						else{
							plmProductRowColorDataBean.setPatternType("");
						}
							
						plmProductRowColorDataBean.setSalesColorCode(xmlSalesColorCode);
						plmProductRowColorDataBean.setCareInstruction(xmlCareInstruction);
						productColorRowArray[colorCollCount++]=plmProductRowColorDataBean;
						//list.add(xmlSalesColorCode);
					}
				}
					//String [] array=list.toArray(new String [list.size()]);
					//int z=array.length;
					
					//PLMProductRowColors[] productColorRowArray=new 	PLMProductRowColors[z];
				/*if(z>=0){	
					for(String strSetData:list){
						PLMProductRowColors plmProductRowColorDataBean=new PLMProductRowColors();
						plmProductRowColorDataBean.setSalesColorCode(strSetData);
						
						
						
						
						//productColorRowArray[colorCollCount]=plmProductRowColorDataBean;
						colorCollCount++;
					}
				}*/
			//	plmProductRowDataBean.setColorCycle(xmlColorCycle);
				
				xmlColorCycle="";
				LCSLog.debug("#### end of the salesColorCodeData method####");
				return productColorRowArray;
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

		//	LCSSKU sku = null;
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

}
