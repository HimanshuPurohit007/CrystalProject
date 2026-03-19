package com.crystal.wc.interfaces.outbound.webservices.flexbom;

import java.math.BigInteger;
import java.util.NoSuchElementException;

import com.crystal.wc.interfaces.outbound.webservices.util.CrystalFetchSAPCode;
import com.crystal.wc.interfaces.outbound.webservices.util.CrystalIntegrationHelper;
import com.lcs.wc.flexbom.FlexBOMPart;
import com.lcs.wc.flextype.AttributeValueList;
import com.lcs.wc.flextype.FlexType;
import com.lcs.wc.flextype.FlexTypeAttribute;
import com.lcs.wc.product.LCSProduct;
import com.lcs.wc.season.LCSSeason;
import com.lcs.wc.util.FormatHelper;
import com.lcs.wc.util.LCSLog;
import com.lcs.wc.util.LCSProperties;
import com.lcs.wc.util.MultiCharDelimStringTokenizer;

import wt.util.WTException;
import wt.util.WTPropertyVetoException;

public class CrystalBOMIntegrationHelper {

	private static boolean debug=LCSProperties.getBoolean("com.crystal.wc.interfaces.outbound.webservices.flexbom.CrystalBOMIntegrationHelper.verbose");
	private static String bomSequenceStr = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.bomSequence").trim();
	private static String bomName = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.name").trim();
	private static String bomType = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.bomType").trim();
	private static String bomStatus = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.bomStatus").trim();
	private static String prefDestination = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.prefDestination").trim();
	private static String comments = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.comments").trim();
	private static String noOfPieces = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.noOfPieces").trim();
	//private static String styleStatus = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.styleStatus").trim();
	private static String sector = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.sector").trim();
	private static String styleNumber = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.styleNumber").trim();
	private static String isproductSet = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.isproductSet").trim();
	static String sapInternalCode = "";
	
	public static PLMBOMProductBom setBOMBean(FlexBOMPart bomPart) 
	throws WTException, WTPropertyVetoException
	{
		if(debug){ LCSLog.debug(" ---START Executing setBOMBean() ---");}
		//String BOMSequence = "";
		String BOMStatus = "";
		String PrefDestination = "";
		String BOMType = "";
		String getComments = "";
		
		PLMBOMProductBom bomBean = new PLMBOMProductBom();
		
		// -- Setting BOMSEQUENCE -- 
		//int bomSequence = ((Double)bomPart.getValue(bomName)).intValue();
		//bomBean.setBOMSequence(String.valueOf(bomSequence));
		String bomSequence = (String) bomPart.getValue(bomName);
		bomBean.setBOMSequence(bomSequence);
		if(debug){ LCSLog.debug(" bomSequence = "+bomSequence);}
		
		// -- Setting BOMTYPE --
		BOMType = (String)bomPart.getValue(bomType);
		if(BOMType != null && FormatHelper.hasContent(BOMType)) {
			//BOMType = fetchSAPCode(bomPart,bomType);
			//	BOMType = bomPart.getFlexType().getAttribute(bomType).getAttValueList().getValueFromValueStore(BOMType, "SAP Code");
		}else{
			BOMType = "";
		}
		bomBean.setBOMType(BOMType);
		if(debug){ LCSLog.debug(" BOMType = "+BOMType);}
		
		// -- Setting BOMSTATUS --
		BOMStatus = (String)bomPart.getValue(bomStatus);
		if(FormatHelper.hasContent(BOMStatus)) {
			BOMStatus = bomPart.getFlexType().getAttribute(bomStatus).getAttValueList()
			.getValue(BOMStatus, com.lcs.wc.client.ClientContext.getContext().getLocale());
		}else{
			BOMStatus = "";
		}
		bomBean.setBOMStaus(BOMStatus);
		if(debug){ LCSLog.debug(" BOMStatus = "+BOMStatus);}
		
		// -- Setting PrefDestination --
				PrefDestination = (String)bomPart.getValue(prefDestination);
				if(PrefDestination != null && FormatHelper.hasContent(PrefDestination)) {
					PrefDestination = bomPart.getFlexType().getAttribute(prefDestination).getAttValueList().getValueFromValueStore(PrefDestination, "SAP CODE");
							
				}else{
					PrefDestination =  "";
				}
				bomBean.setPrefDestination(PrefDestination);
				
				
		// -- Setting COMMENTS --
		getComments = (String)bomPart.getValue(comments);
		if(getComments == null){// && FormatHelper.hasContent(getComments)) {
			getComments = "";
		}
		bomBean.setComments(getComments);
		if(debug){ LCSLog.debug(" comments = "+getComments);}
		if(debug){ LCSLog.debug(" ---END Executing setBOMBean() ---");}
		return bomBean;
		
	}
	
	public static PLMBOMProduct setProductBean(LCSProduct product, LCSSeason season) 
	throws WTException, WTPropertyVetoException
	{
		if(debug){ LCSLog.debug(" ---START Executing setProductBean() ---");}
		PLMBOMProduct productBean = new PLMBOMProduct();
	    String styleCode = "";
	  //  String getStyleStatus = "";
	    BigInteger numberOfPieces = BigInteger.ZERO;
	    String productType = "NORM";
	    String getSector = "";
	    String isProductSet = "";
	    String size = "";	
	    
		// -- Fetching No.Of.Pieces from Product --
	    String noOfPiecesStr = (String)product.getValue(noOfPieces);
	    if(FormatHelper.hasContent(noOfPiecesStr)) {
	    	String temp = (String)product.getValue(noOfPieces);
	    	long noOfPiecesLong = Long.valueOf(temp).longValue();
	    	numberOfPieces = BigInteger.valueOf(noOfPiecesLong);
	    	productBean.setNumberOfPieces(numberOfPieces);
	    }
		if(debug){ LCSLog.debug("numberOfPieces == "+numberOfPieces);}	    
	    
		// -- Fetching STYLE CODE from Product --
		int styleCodeInt = ((Double)product.getValue(styleNumber)).intValue();
		styleCode = String.valueOf(styleCodeInt);
		productBean.setStyleCode(styleCode);
		if(debug){ LCSLog.debug("styleCode == "+styleCode);}
		
//		// -- Fetching STYLE STATUS from Product --
//		getStyleStatus = (String)product.getValue(styleStatus);
//		if(FormatHelper.hasContent(getStyleStatus)) {
//			getStyleStatus = product.getFlexType().getAttribute(styleStatus)
//			.getAttValueList().getValueFromValueStore(getStyleStatus, "SAP CODE");
//			productBean.setStyleStatus(getStyleStatus);
//		}else{
//			getStyleStatus = "";
//			productBean.setStyleStatus(getStyleStatus);
//			
//		}
//		if(debug){ LCSLog.debug("styleStatus == "+getStyleStatus);}
		
		
		// -- Fetching SECTOR from Product --
		getSector = (String)product.getValue(sector);
		if(getSector != null && FormatHelper.hasContent(getSector)) {
			getSector = CrystalFetchSAPCode.fetchSAPCode(product,sector);
			//getSector = product.getFlexType().getAttribute(sector)
			//.getAttValueList().getValueFromValueStore(getSector, "SAP CODE");
			productBean.setSector(getSector);
		}else {
			getSector = "";
			productBean.setSector(getSector);
		}
		if(debug){ LCSLog.debug("sector == "+getSector);}
		
		// -- Fetching isPRODUCTSET from Product --
		//boolean isPrdSet = (Boolean)product.getValue("isProductSet?");
		isProductSet = (String)product.getValue(isproductSet);
		if(debug){ LCSLog.debug("isPrdSet == "+product.getValue(isproductSet));}
		if(!FormatHelper.hasContent(isProductSet)) {
			isProductSet = "false";
		}
		productBean.setIsProductSet(isProductSet);
		if(debug){ LCSLog.debug("isPrdSet == "+isProductSet);}
		
		// -- Fetching PRODUCT TYPE from Product --
		if("true".equalsIgnoreCase(isProductSet)) {
			productType = "ERLA";
		}
			productBean.setProductType(productType);
		if(debug){ LCSLog.debug("productType == "+productType);}			
		
		// -- Fetching ACTUAL SIZE from Product --
		size = CrystalIntegrationHelper.fetchActualSizeRanges(product, season);
		if(FormatHelper.hasContent(size)) {
			productBean.setSize(size);
		}else{
			size = "";
		}
		
		if(debug){ LCSLog.debug("size == "+size);}
		//CrystalIntegrationHelper.fetchSalesColorwayCodes(skuObj, season)
		if(debug){ LCSLog.debug(" ---End Executing setProductBean() ---");}
		
		return productBean;
	}
	
}
