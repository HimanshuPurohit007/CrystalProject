package com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4;

import wt.util.WTException;

import com.crystal.wc.interfaces.outbound.webservices.util.CrystalFetchSAPCode;
import com.lcs.wc.material.LCSMaterial;
import com.lcs.wc.util.FormatHelper;
import com.lcs.wc.util.LCSProperties;
import com.lcs.wc.util.LCSLog;

public class CrystalMaterialConstantMethods {
	private String xmlContent="";
	private String xmlSubType="";
	private String xmlThickness="";
	private String xmlDimension="";
	private static final String FLEX_ATT_MATERIAL_TRIMSCONTENT = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.trimsContent").trim();
	private static final String FLEX_ATT_MATERIAL_TRIMSELASTICCONTENT = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.trimsElasticContent").trim();
	private static final String FLEX_ATT_MATERIAL_TRIMSSUBTYPE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.trimsSubType").trim();
	private static final String FLEX_ATT_MATERIAL_THICKNESS = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.thickness").trim();
	private static final String FLEX_ATT_MATERIAL_DIMENSION = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.dimension").trim();
	private static final boolean Debug = LCSProperties.getBoolean("com.crystal.wc.interfaces.outbound.webservices.material.debug");
	
	//This portion of the code was removed for the requirement to send the xmlContent only for Apparel\\Trims\\Elastic case and NOTHING FOR THE OTHER CASES
	//So it is commented out
	/*
	public void setContentValue(LCSMaterial materialObject, PLMMaterialRow materialBean) throws WTException{
		xmlContent = (String)materialObject.getValue(FLEX_ATT_MATERIAL_TRIMSCONTENT);
		if(xmlContent != null && FormatHelper.hasContent(xmlContent)){
			materialBean.setContent(xmlContent);
		}else{
			materialBean.setContent("");
		}
		if(Debug){LCSLog.debug("<<xmlContent>> "+xmlContent);}
	}
	*/
	
	//This portion of the code was removed for the requirement to send the xmlContent only for Apparel\\Trims\\Elastic case and NOTHING FOR THE OTHER CASES
	//So it is commented out. Main code to setContent is in CrystalMaterialBeanSetterMethods class.
	
	public void setContentValueWithSAP(LCSMaterial materialObject, PLMMaterialRow materialBean) throws WTException{
		xmlContent = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_TRIMSCONTENT);
		if(xmlContent != null && FormatHelper.hasContent(xmlContent)){
			System.out.println("xmlContent setContentValueWithSAP" +xmlContent);
			//set empty in this case also because we dont want it  for the materials other then Apparel\\Trims\\Elastic
			//Q. Why this method is not removed?
			//Ans - Because commenting out this whole setContentValueWithSAP method is keeping the BO in pending state only
			materialBean.setContent("");
		}else{
			materialBean.setContent("");
		}
		if(Debug){LCSLog.debug("<<xmlContent>> "+xmlContent);}
	}
	
	
	public void setElasticContentValueWithSAP(LCSMaterial materialObject, PLMMaterialRow materialBean) throws WTException{
		xmlContent = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_TRIMSELASTICCONTENT);
		if(xmlContent != null && FormatHelper.hasContent(xmlContent)){
			System.out.println("xmlContent setElasticContentValueWithSAP" +xmlContent);
			materialBean.setContent(xmlContent);
		}else{
			materialBean.setContent("");
		}
		if(Debug){LCSLog.debug("<<xmlContent>> "+xmlContent);}
	}
	
	
	public void setSubTypeValueWithSAP(LCSMaterial materialObject, PLMMaterialRow materialBean) throws WTException{
		xmlSubType = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_TRIMSSUBTYPE);
		if(xmlSubType != null && FormatHelper.hasContent(xmlSubType)){
			materialBean.setSubtype(xmlSubType);
		}else{
			materialBean.setSubtype("");
		}
		if(Debug){LCSLog.debug("<<xmlSubType>> "+xmlSubType);}
	}
	
	public void setSubTypeValue(LCSMaterial materialObject, PLMMaterialRow materialBean) throws WTException{
		xmlSubType=(String)materialObject.getValue(FLEX_ATT_MATERIAL_TRIMSSUBTYPE);
		//xmlSubType = fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_TRIMSSUBTYPE);
		if(xmlSubType != null && FormatHelper.hasContent(xmlSubType)){
			materialBean.setSubtype(xmlSubType);
		}else{
			materialBean.setSubtype("");
		}
		if(Debug){LCSLog.debug("<<xmlSubType>> "+xmlSubType);}
	}
	
	public void setThicknessAndDimension(LCSMaterial materialObject, PLMMaterialRow materialBean) throws WTException{
		xmlThickness=(String)materialObject.getValue(FLEX_ATT_MATERIAL_THICKNESS);
		if( xmlThickness != null && FormatHelper.hasContent(xmlThickness)){
			materialBean.setThickness(xmlThickness);
		}else{
			materialBean.setThickness("");
		}
		
		xmlDimension=(String)materialObject.getValue(FLEX_ATT_MATERIAL_DIMENSION);
		if( xmlDimension != null && FormatHelper.hasContent(xmlDimension)){
			materialBean.setDimension(xmlDimension);
		}else{
			materialBean.setDimension("");
		}
		if(Debug){LCSLog.debug("<<xmlThickness>> "+xmlThickness +" <<xmlDimension>> "+xmlDimension);}
	}
}