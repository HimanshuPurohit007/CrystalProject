package com.crystal.wc.interfaces.outbound.webservices.materialColor;

import java.text.Format;
import java.text.SimpleDateFormat;
import java.util.Date;

import wt.part.WTPartMaster;
import wt.util.WTException;

import com.lcs.wc.color.LCSColor;
import com.lcs.wc.flextype.FlexType;
import com.lcs.wc.material.LCSMaterial;
import com.lcs.wc.material.LCSMaterialColor;
import com.lcs.wc.supplier.LCSSupplier;
import com.lcs.wc.supplier.LCSSupplierMaster;
import com.lcs.wc.util.FormatHelper;
import com.lcs.wc.util.LCSProperties;
import com.lcs.wc.util.VersionHelper;
import java.lang.Double;

/**
 * CrystalPLMColorBeanData.java
 * This java class will help to set the PLMColorBeanData
 * Based on the SAP mapping sheet.
 * @Draft  author     				     Date 
 * 1.0  Jeyaganeshan.R@itcinfotech.com   31-July-2013 
 */

public class CrystalPLMMaterialColorBeanData {
	//XML attributes
	private Double xmlMaterialID=0.0;
	private String xmlColorCode="";
	private String xmlColorName="";
	private String xmlMaterialStatus="";
	private String xmlColorStatus="";
	private String xmlMaterialSupplierColorRef="";
	private String xmlSupplierMaterialColorComments="";
	private Double xmlColorSpecificPrice=0.0;
	private Date xmlValidFrom;
	private Date xmlValidTo;
	private String xmlSupplierName="";
	private String xmlBrand="";
	
	//FlexPLM Attribute details
	private static final String FLEX_ATT_MATERIAL_COLOR_MATERIALID = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.materialID").trim(); 
	private static final String FLEX_ATT_MATERIAL_COLOR_COLOR_CODE=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.colorCode").trim();
	private static final String FLEX_ATT_MATERIAL_COLOR_COLOR_NAME=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.name").trim();
	private static final String FLEX_ATT_MATERIAL_COLOR_MATERIAL_STATUS=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.materialStatus").trim();
	private static final String FLEX_ATT_MATERIAL_COLOR_COLOR_STATUS=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.colorStatus").trim();
	private static final String FLEX_ATT_MATERIAL_COLOR_MATERIAL_SUPPLIER_COLOR_REF=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.materialSuppColorRefNo").trim();
	private static final String FLEX_ATT_MATERIAL_COLOR_SUPPLIER_MATERIAL_COLOR_COMMENTS=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.supplierColorComment").trim();
	private static final String FLEX_ATT_MATERIAL_COLOR_COLOR_SPECIFIC_PRICE=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.colorSpecific").trim();
	private static final String FLEX_ATT_MATERIAL_COLOR_VALID_FROM=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.validFrom").trim();
	private static final String FLEX_ATT_MATERIAL_COLOR_VALID_TO=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.validTo").trim();
	private static final String FLEX_ATT_MATERIAL_COLOR_SUPPLIER_NAME=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.supplierName").trim();
	private static final String FLEX_ATT_MATERIAL_COLOR_BRAND = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.brand").trim();
	/**
	 * @Description setting the bean data.
	 * @param transId
	 * @param Eventtype
	 * @param materialColorObj
	 * @return materialColorBean
	 * @throws WTException
	 */
	public  PLMMaterialColorRow setDataToBean(String EventType, Long transId,LCSMaterialColor materialColorObj ) throws WTException{
		
		WTPartMaster materialMaster=materialColorObj.getMaterialMaster();
		LCSMaterial materialObj = (LCSMaterial)VersionHelper.latestIterationOf(materialMaster);
		LCSColor colorObj = materialColorObj.getColor();
		LCSSupplierMaster supplierMaster=materialColorObj.getSupplierMaster();
		LCSSupplier supplierObj=(LCSSupplier)VersionHelper.latestIterationOf(supplierMaster);
		
		PLMMaterialColorRow materialColorBean=new PLMMaterialColorRow();
		
		materialColorBean.setTransactionId((transId.toString()));
		materialColorBean.setEventType((EventType.toString()));
		
		FlexType materialFlexType= materialObj.getFlexType();
		String strMaterialFlexType= materialFlexType.getFullNameDisplay();
		materialColorBean.setMaterialType(strMaterialFlexType);

		FlexType colorFlexType= colorObj.getFlexType();
		String strColorFlexType= colorFlexType.getFullNameDisplay();
		materialColorBean.setColorType(strColorFlexType);
	   
		xmlMaterialID=(Double)materialObj.getValue(FLEX_ATT_MATERIAL_COLOR_MATERIALID);
		if(xmlMaterialID != 0.0){
			String strxmlMaterialID = String.valueOf(xmlMaterialID.intValue());
			if(!strxmlMaterialID.equals("0")){
				materialColorBean.setMaterialID(strxmlMaterialID);	
			}else{
				materialColorBean.setMaterialID("0");
			}
		}
		double tempColorCode = (Double)colorObj.getValue(FLEX_ATT_MATERIAL_COLOR_COLOR_CODE);
		xmlColorCode=String.valueOf((int)tempColorCode);
		if(FormatHelper.hasContent(xmlColorCode)){
			materialColorBean.setColorCode(xmlColorCode);
		}else{
			materialColorBean.setColorCode("");	
		}
		xmlColorName=(String)colorObj.getValue(FLEX_ATT_MATERIAL_COLOR_COLOR_NAME);
		if(FormatHelper.hasContent(xmlColorName)){
			materialColorBean.setColorName(xmlColorName);
		}else{
			materialColorBean.setColorName("");
		}
		xmlMaterialStatus=(String)materialObj.getValue(FLEX_ATT_MATERIAL_COLOR_MATERIAL_STATUS);
		if(FormatHelper.hasContent(xmlMaterialStatus)){
			xmlMaterialStatus = Character.toUpperCase(xmlMaterialStatus.charAt(0)) + xmlMaterialStatus.substring(1);
			materialColorBean.setMaterialStatus(xmlMaterialStatus);
		}else{
			materialColorBean.setMaterialStatus("");
		}
		xmlColorStatus=(String)colorObj.getValue(FLEX_ATT_MATERIAL_COLOR_COLOR_STATUS);
		if(FormatHelper.hasContent(xmlColorStatus)){
			xmlColorStatus = Character.toUpperCase(xmlColorStatus.charAt(0)) + xmlColorStatus.substring(1);
			materialColorBean.setColorStatus(xmlColorStatus);
		}else{
			materialColorBean.setColorStatus("");
		}
		xmlMaterialSupplierColorRef=(String)materialColorObj.getValue(FLEX_ATT_MATERIAL_COLOR_MATERIAL_SUPPLIER_COLOR_REF);
		if(xmlMaterialSupplierColorRef!=null){
			//String materialSupplierColorRef = String.valueOf(xmlMaterialSupplierColorRef);
			if(FormatHelper.hasContent(xmlMaterialSupplierColorRef)){
			materialColorBean.setMaterialSupplierColorRef(xmlMaterialSupplierColorRef);
			}else{
				materialColorBean.setMaterialSupplierColorRef("");
			}
		}
		xmlSupplierMaterialColorComments=(String)materialColorObj.getValue(FLEX_ATT_MATERIAL_COLOR_SUPPLIER_MATERIAL_COLOR_COMMENTS);
		if(FormatHelper.hasContent(xmlSupplierMaterialColorComments)){
			materialColorBean.setSupplierMaterialColorComments(xmlSupplierMaterialColorComments);
		}else{
			materialColorBean.setSupplierMaterialColorComments("");
		}
		//---July 2020 Adding cvBrand---//
		xmlBrand = (String)materialColorObj.getValue(FLEX_ATT_MATERIAL_COLOR_BRAND);
		xmlBrand = materialColorObj.getFlexType().getAttribute(FLEX_ATT_MATERIAL_COLOR_BRAND).getAttValueList().getValue(xmlBrand,com.lcs.wc.client.ClientContext.getContext().getLocale());
		if(FormatHelper.hasContent(xmlBrand)){
		//---getValue---//
		System.out.println("setting xml Brand------"+xmlBrand);
			materialColorBean.setColorBrand(xmlBrand);
		}else{
			materialColorBean.setColorBrand("");
		}
		
		
		//------//
		xmlColorSpecificPrice=(Double)materialColorObj.getValue(FLEX_ATT_MATERIAL_COLOR_COLOR_SPECIFIC_PRICE);
		if(xmlColorSpecificPrice!=null){
			Float flxmlColorSpecificPrice = (xmlColorSpecificPrice).floatValue();
			materialColorBean.setColorSpecificPrice(flxmlColorSpecificPrice);
		}
		xmlValidFrom=(Date)materialColorObj.getValue(FLEX_ATT_MATERIAL_COLOR_VALID_FROM);
		Format formatter = new SimpleDateFormat("yyyy/MM/dd");
		if(xmlValidFrom!=null){
			if(FormatHelper.hasContent(formatter.format(xmlValidFrom)))
			{
			materialColorBean.setValidfrom(formatter.format(xmlValidFrom));
			}else{
				materialColorBean.setValidfrom("");
			}
			
		}
		xmlValidTo=(Date)materialColorObj.getValue(FLEX_ATT_MATERIAL_COLOR_VALID_TO);
		if(xmlValidTo!=null){
			if(FormatHelper.hasContent(formatter.format(xmlValidTo))){
			materialColorBean.setValidto(formatter.format(xmlValidTo));
			}else{
				materialColorBean.setValidto("");
			}
		}
		xmlSupplierName=(String)supplierObj.getValue(FLEX_ATT_MATERIAL_COLOR_SUPPLIER_NAME);
		if(FormatHelper.hasContent(xmlSupplierName)){
			materialColorBean.setVendorID(xmlSupplierName);
		}else{
			materialColorBean.setVendorID("");
		}
	    
		return materialColorBean;
	}
}
