package com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.Locale;
import java.util.NoSuchElementException;

import wt.util.WTException;

import com.crystal.wc.interfaces.outbound.webservices.util.CrystalFetchSAPCode;
import com.lcs.wc.flextype.AttributeValueList;
import com.lcs.wc.flextype.FlexType;
import com.lcs.wc.flextype.FlexTypeAttribute;
import com.lcs.wc.material.LCSMaterial;
import com.lcs.wc.util.FormatHelper;
import com.lcs.wc.util.LCSLog;
import com.lcs.wc.util.LCSProperties;
import com.lcs.wc.util.MultiCharDelimStringTokenizer;

/**
 * CrystalMaterialBeanSetterMethods.java
 * This class will called when the methods in the CrystalPLMMaterialSetBeanData called 
 * 
 */

public class CrystalMaterialBeanSettingMethods {

	//XML attributes
	private String xmlKnitCharacteristic="";
//	private String xmlKnitSubtype="";
	private String xmlWalesxCoarseperinch="";
	private String xmlSize="";
	private String xmlShrinkage="";
	private String xmlElongation="";
	private String xmlWarpxWeftCount="";
	private String xmlPicksCount="";
	private String xmlThickness="";
	private String xmlEmbossing="";
	private String xmlContent="";
	private String xmlGauge="";
	private String xmlThreadType="";
	private String xmlNoOfstitches="";
	private String xmlThreadContent="";
	private String xmlComment="";
	private String xmlConstruction="";
	private String xmlGSM="";
	private String xmlYarnQuality="";
	private String xmlYarnCount="";
	private String xmlYarnType="";
	private String xmlUnitCount="";
	private BigInteger xmlTPI;
	private String xmlTwist="";
	private String xmlNoOfFilaments;
	private String xmlNoOfEnds="";
	private String xmlYarnSubtype="";
	private String xmlFiberContent="";
	//private static final String FLEX_ATT_MATERIAL_KNITCHARACTERISTIC = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.knitCharacteristic").trim();
//	private static final String FLEX_ATT_MATERIAL_KNITSUBTYPE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.knitSubType").trim();
	private static final String FLEX_ATT_MATERIAL_WALESXCOARSEPERINCH = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.walesXCoarseperInch").trim();
	private static final String FLEX_ATT_MATERIAL_SHRINKAGE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.shrinkage").trim();
	private static final String FLEX_ATT_MATERIAL_ELONGATION = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.elongation").trim();
	private static final String FLEX_ATT_MATERIAL_WARPXWEFTCOUNT = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.warpxWeftCount").trim();
	private static final String FLEX_ATT_MATERIAL_PICKSCOUNT = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.picksCount").trim();
	private static final String FLEX_ATT_MATERIAL_THICKNESS = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.thickness").trim();
	private static final String FLEX_ATT_MATERIAL_EMBOSSING = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.embossing").trim();
	private static final String FLEX_ATT_MATERIAL_SIZE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.hangTagSize").trim();
	private static final String FLEX_ATT_MATERIAL_THREADTYPE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.threadType").trim();
	private static final String FLEX_ATT_MATERIAL_NOOFSTITCHES = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.noOfStitches").trim();
	private static final String FLEX_ATT_MATERIAL_THREADCONTENT = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.threadContent").trim();
	private static final String FLEX_ATT_MATERIAL_COMMENT = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.comment").trim();
	private static final String FLEX_ATT_MATERIAL_CONSTRUCTION = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.construction").trim();
	private static final String FLEX_ATT_MATERIAL_GSM = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.gsm").trim();
	private static final String FLEX_ATT_MATERIAL_YARNQUALITY = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.yarnQuality").trim();
	private static final String FLEX_ATT_MATERIAL_YARNCOUNT = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.yarnCount").trim();
	private static final String FLEX_ATT_MATERIAL_YARNTYPE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.yarnType").trim();
	private static final String FLEX_ATT_MATERIAL_UNITCOUNT = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.unitCount").trim();
	private static final String FLEX_ATT_MATERIAL_TPI = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.tpi").trim();
	private static final String FLEX_ATT_MATERIAL_TWIST = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.twist").trim();
	private static final String FLEX_ATT_MATERIAL_NOOFFILAMENTS = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.noOfFilaments").trim();
	private static final String FLEX_ATT_MATERIAL_NOOFENDS = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.noOfEnds").trim();
	private static final String FLEX_ATT_MATERIAL_GAUGE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.gauge").trim();
	private static final String FLEX_ATT_MATERIAL_YARNSUBTYPE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.yarnSubType").trim();
	private static final String FLEX_ATT_MATERIAL_FIBERCONTENT = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.fiberContent").trim();
	private static final boolean Debug = LCSProperties.getBoolean("com.crystal.wc.interfaces.outbound.webservices.material.debug");
	/**
	 * @Description setting the Content Attribute to the bean data.
	 * @param value
	 * @param materialBean
	 * @param materialObject
	 * @return void
	 * @throws WTException
	 */
	public String replaceSpecialCharactersInString(String string)
	{
		String splitString[] = string.split(":?\\|\\~\\*\\~\\|");
		String finalString = "";
		for(int i=0;i<splitString.length;i++)
		{
			if(i < splitString.length-1){
				finalString = finalString+splitString[i]+", ";
			}else{
				finalString = finalString+splitString[i];
			}
		}
		return finalString;
	}
	
	//This portion of the code was removed for the requirement to send the xmlContent only for Apparel\\Trims\\Elastic case and NOTHING FOR THE OTHER CASES
	//So it is commented out. Main code to setContent is in CrystalMaterialBeanSetterMethods class.
	/*
	public void setXmlContentAttribute(Object value,PLMMaterialRow materialBean,LCSMaterial materialObject) throws WTException {
		String flexType = materialObject.getFlexType().getFullName();
		if (!flexType.contains("Apparel\\Trims\\Elastic")) {
			//because when flextype is  Apparel\\Trims\\Elastic - then it is handled by CrystalMaterialBeanSetterMethods class 
			if(Debug){LCSLog.debug("#### Start of Set xmlContent Attribute Method inside Set Data to bean of CrystalMaterialSuppOutboundProcessor Class ####");}
			
			if(value != null && FormatHelper.hasContent(xmlContent)){
				materialBean.setContent(replaceSpecialCharactersInString(xmlContent));
			}
			else{
				materialBean.setContent("");
			}
			if(Debug){LCSLog.debug("#### End of Set xmlContent Attribute Method inside Set Data to bean of CrystalMaterialSuppOutboundProcessor Class ####");}
		}	
	}
	*/
	
	/**
	 * @Description setting the Apparel->Carton Attribute to the bean data.
	 * @param materialBean
	 * @param materialObject
	 * @return void
	 * @throws WTException
	 */
	public void setApparelCartonAttributeBean(LCSMaterial materialObject,PLMMaterialRow materialBean) throws WTException {
		if(Debug){LCSLog.debug("#### Start of Set Apparel Carton Attribute Method inside Set Data to bean of CrystalMaterialSuppOutboundProcessor Class ####");}
	//	xmlConstruction=(String)materialObject.getValue(FLEX_ATT_MATERIAL_CONSTRUCTION);
		xmlConstruction = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_CONSTRUCTION );
		if(xmlConstruction != null && FormatHelper.hasContent(xmlConstruction)){
				materialBean.setConstruction(xmlConstruction);
		}else{
			materialBean.setConstruction("");
		}

		xmlGSM = (String)materialObject.getValue(FLEX_ATT_MATERIAL_GSM);
		if(xmlGSM != null && FormatHelper.hasContent(xmlGSM)){
			materialBean.setGSM(xmlGSM);
		}else{
			materialBean.setGSM("");
		}
		if(Debug){LCSLog.debug("<<xmlConstruction>> "+xmlConstruction +" <<xmlGSM>> "+xmlGSM);
		LCSLog.debug("#### End of Set Carton Apparel Attribute Method inside Set Data to bean of CrystalMaterialSuppOutboundProcessor Class ####");}
	}
	/**
	 * @Description setting the Apparel Embriodery Attribute to the bean data.
	 * @param materialBean
	 * @param materialObject
	 * @return void
	 * @throws WTException
	 */
	public void setApparelEmbrioderyAttributeBean(LCSMaterial materialObject,PLMMaterialRow materialBean) throws WTException {
		if(Debug){LCSLog.debug("#### Start of Set Embriodery Apparel Attribute Method inside Set Data to bean of CrystalMaterialSuppOutboundProcessor Class ####");}
		//xmlThreadType=(String)materialObject.getValue(FLEX_ATT_MATERIAL_THREADTYPE);
		xmlThreadType = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_THREADTYPE);
		if(xmlThreadType != null && FormatHelper.hasContent(xmlThreadType)){
				materialBean.setThreadType(replaceSpecialCharactersInString(xmlThreadType));
		}else{
			materialBean.setThreadType("");
		}
		
		double tempConversion =(Double)materialObject.getValue(FLEX_ATT_MATERIAL_NOOFSTITCHES); 
		xmlNoOfstitches= String.valueOf((int)tempConversion);
		if(FormatHelper.hasContent(xmlNoOfstitches)){
			materialBean.setNoofstitches(xmlNoOfstitches);
		}else{
			materialBean.setNoofstitches("");
		}

		xmlThreadContent=(String)materialObject.getValue(FLEX_ATT_MATERIAL_THREADCONTENT);
		if(xmlThreadContent != null && FormatHelper.hasContent(xmlThreadContent)){
			materialBean.setThreadContent(xmlThreadContent);
		}else{
			materialBean.setThreadContent("");
		}

		xmlComment=(String)materialObject.getValue(FLEX_ATT_MATERIAL_COMMENT);
		if(xmlComment != null && FormatHelper.hasContent(xmlComment)){
			materialBean.setComment(xmlComment);
		}else{
			materialBean.setComment("");
		}
		if(Debug){LCSLog.debug("<<xmlThreadType>> "+xmlThreadType +" <<xmlNoOfstitches>> "+xmlNoOfstitches +" <<xmlThreadContent>> "+xmlThreadContent +" <<xmlComment>> "+xmlComment);
		LCSLog.debug("#### End of Set Embriodery Apparel Attribute Method inside Set Data to bean of CrystalMaterialSuppOutboundProcessor Class ####");}
	}
	/**
	 * @Description setting the Apparel Leather Attribute to the bean data.
	 * @param materialBean
	 * @param materialObject
	 * @return void
	 * @throws WTException
	 */
	public void setApparelLeatherAttributeBean(LCSMaterial materialObject,PLMMaterialRow materialBean) throws WTException {
		if(Debug){LCSLog.debug("#### End of Set Leather Apparel Attribute Method inside Set Data to bean of CrystalMaterialSuppOutboundProcessor Class ####");}
		//xmlThickness=(String)materialObject.getValue(FLEX_ATT_MATERIAL_THICKNESS);
		xmlThickness = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_THICKNESS);
		if(xmlThickness != null && FormatHelper.hasContent(xmlThickness)){
			materialBean.setThickness(xmlThickness);
		}else{
			materialBean.setThickness("");
		}

		//xmlEmbossing=(String)materialObject.getValue(FLEX_ATT_MATERIAL_EMBOSSING);
		xmlEmbossing = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_EMBOSSING);
		if(xmlEmbossing != null && FormatHelper.hasContent(xmlEmbossing)){
			materialBean.setEmbossing(xmlEmbossing);
		}else{
			materialBean.setEmbossing("");
		}
		if(Debug){LCSLog.debug("<<xmlThickness>> "+xmlThickness +" <<xmlEmbossing>> "+xmlEmbossing);
		LCSLog.debug("#### End of Set Leather Apparel Attribute Method inside Set Data to bean of CrystalMaterialSuppOutboundProcessor Class ####");}
	}
	/**
	 * @Description setting the Yarns Attribute to the bean data.
	 * @param materialBean
	 * @param materialObject
	 * @return void
	 * @throws WTException
	 */
	public void setApparelYarnsAttributeBean(LCSMaterial materialObject,PLMMaterialRow materialBean) throws WTException {
		if(Debug){LCSLog.debug("#### Start of Set Yarns Apparel Attribute Method inside Set Data to bean of CrystalMaterialSuppOutboundProcessor Class ####");}
		
		xmlShrinkage=(String)materialObject.getValue(FLEX_ATT_MATERIAL_SHRINKAGE);
		if(xmlShrinkage != null && FormatHelper.hasContent(xmlShrinkage)){
			materialBean.setShrinkage(xmlShrinkage);
		}else{
			materialBean.setShrinkage("");
		}

		xmlElongation=(String)materialObject.getValue(FLEX_ATT_MATERIAL_ELONGATION);
		if(xmlElongation != null && FormatHelper.hasContent(xmlElongation)){
			materialBean.setElongation(xmlElongation);
		}else{
			materialBean.setElongation("");
		}

		xmlFiberContent = CrystalFetchSAPCode.fetchYarnSAPCode(materialObject,FLEX_ATT_MATERIAL_FIBERCONTENT);
    	if(xmlFiberContent != null && FormatHelper.hasContent(xmlFiberContent)){
    		materialBean.setFiberContent(xmlFiberContent);
		}else{
			materialBean.setFiberContent("");
	    }
	    
		//xmlYarnQuality=(String)materialObject.getValue(FLEX_ATT_MATERIAL_YARNQUALITY);
		xmlYarnQuality = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_YARNQUALITY);
		if(xmlYarnQuality != null && FormatHelper.hasContent(xmlYarnQuality)){
			materialBean.setYarnQuality(xmlYarnQuality);
		}else{
			materialBean.setYarnQuality("");	
		}

		//xmlYarnCount=(String)materialObject.getValue(FLEX_ATT_MATERIAL_YARNCOUNT);
		xmlYarnCount = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_YARNCOUNT);
		if(xmlYarnCount != null && FormatHelper.hasContent(xmlYarnCount)){
			materialBean.setYarnCount(xmlYarnCount);
		}else{
			materialBean.setYarnCount("");
		}
		xmlYarnType=(String)materialObject.getValue(FLEX_ATT_MATERIAL_YARNTYPE);
		if(xmlYarnType != null && FormatHelper.hasContent(xmlYarnType)){
				materialBean.setYarnType(xmlYarnType);
		}else{
			materialBean.setYarnType("");
		}
		//xmlUnitCount=(String)materialObject.getValue(FLEX_ATT_MATERIAL_UNITCOUNT);
		xmlUnitCount = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_UNITCOUNT);
		if(xmlUnitCount != null && FormatHelper.hasContent(xmlUnitCount)){
			materialBean.setUnitCount(xmlUnitCount);
		}else{
			materialBean.setUnitCount("");
		}

		Double tempTPI = (Double)materialObject.getValue(FLEX_ATT_MATERIAL_TPI);
		xmlTPI=BigDecimal.valueOf(tempTPI).toBigInteger();
		if(xmlTPI != null && FormatHelper.hasContent(xmlTPI.toString())){
			materialBean.setTPI(xmlTPI);
		}

		//xmlTwist=(String)materialObject.getValue(FLEX_ATT_MATERIAL_TWIST);
		xmlTwist = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_TWIST);
		if(xmlTwist != null && FormatHelper.hasContent(xmlTwist)){
			materialBean.setTwist(xmlTwist);
		}else{
			materialBean.setTwist("");
		}
		
		xmlNoOfFilaments = (String)materialObject.getValue(FLEX_ATT_MATERIAL_NOOFFILAMENTS);
		if(xmlNoOfFilaments != null && FormatHelper.hasContent(xmlNoOfFilaments.toString())){
			materialBean.setNoofFilaments(xmlNoOfFilaments);
		}

		//xmlNoOfEnds=(String)materialObject.getValue(FLEX_ATT_MATERIAL_NOOFENDS);
		xmlNoOfEnds = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_NOOFENDS);
		if(xmlNoOfEnds != null && FormatHelper.hasContent(xmlNoOfEnds)){
			materialBean.setNoofEnds(xmlNoOfEnds);
		}else{
			materialBean.setNoofEnds("");
		}
		
		xmlYarnSubtype = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_YARNSUBTYPE);
		if(xmlYarnSubtype != null && FormatHelper.hasContent(xmlYarnSubtype)){
			materialBean.setYarnSubtype(xmlYarnSubtype);
		}else{
			materialBean.setYarnSubtype("");
		}
		if(Debug){LCSLog.debug("<<xmlElongation>> "+xmlElongation + " <<xmlYarnQuality>> "+xmlYarnQuality +" <<xmlYarnCount>> "+xmlYarnCount +" <<xmlYarnType>> "+xmlYarnType +" <<xmlUnitCount>> "+xmlUnitCount);
		LCSLog.debug("<<xmlFiberContent>> "+xmlFiberContent + " <<xmlTPI>> "+xmlTPI +" <<xmlTwist>> "+xmlTwist +" <<xmlShrinkage>> "+xmlShrinkage +" <<xmlNoOfFilaments>> "+xmlNoOfFilaments +" <<xmlNoOfEnds>> "+xmlNoOfEnds+" <<xmlYarnSubtype>> "+xmlYarnSubtype);
		LCSLog.debug("#### End of Set Yarns Apparel Attribute Method inside Set Data to bean of CrystalMaterialSuppOutboundProcessor Class ####");}
	}
	/**
	 * @Description setting the Fabric Woven Attribute to the bean data.
	 * @param materialBean
	 * @param materialObject
	 * @return void
	 * @throws WTException
	 */
	public void setFabricWovenAttributeBean(LCSMaterial materialObject,PLMMaterialRow materialBean) throws WTException {
		if(Debug){LCSLog.debug("#### Start of Set Fabric Woven Attribute Method inside Set Data to bean of CrystalMaterialSuppOutboundProcessor Class ####");}
		xmlWarpxWeftCount=(String)materialObject.getValue(FLEX_ATT_MATERIAL_WARPXWEFTCOUNT);
		if(xmlWarpxWeftCount != null && FormatHelper.hasContent(xmlWarpxWeftCount)){
			materialBean.setWarpxWeftCount(xmlWarpxWeftCount);
		}else{
			materialBean.setWarpxWeftCount("");
		}

		xmlPicksCount=(String)materialObject.getValue(FLEX_ATT_MATERIAL_PICKSCOUNT);
		if(xmlPicksCount != null && FormatHelper.hasContent(xmlPicksCount)){
			materialBean.setPicksCount(xmlPicksCount);
		}else{
			materialBean.setPicksCount("");
		}
		if(Debug){LCSLog.debug("<<xmlWarpxWeftCount>> "+xmlWarpxWeftCount +" <<xmlPicksCount>> "+xmlPicksCount);
		LCSLog.debug("#### End of Set Fabric Woven Attribute Method inside Set Data to bean of CrystalMaterialSuppOutboundProcessor Class ####");}
	}
	
	
	
	/**
	 * @Description setting the Trims Attribute to the bean data.
	 * @param materialBean
	 * @param materialObject
	 * @return void
	 * @throws WTException
	 */
	public void setTrimsSubAttributeBean(LCSMaterial materialObject,PLMMaterialRow materialBean) throws WTException {
		if(Debug){LCSLog.debug("#### Start of Set Trims Attribute Method inside Set Data to bean of CrystalMaterialSuppOutboundProcessor Class ####");}
		xmlSize=(String)materialObject.getValue(FLEX_ATT_MATERIAL_SIZE);
		if(xmlSize != null && FormatHelper.hasContent(xmlSize)){
			materialBean.setSize(xmlSize);
		}else{
			materialBean.setSize("");
		}
		if(Debug){LCSLog.debug("<<xmlSize>> "+xmlSize);
		LCSLog.debug("#### End of Set Trims Attribute Method inside Set Data to bean of CrystalMaterialSuppOutboundProcessor Class ####");}
	}
			
	
	
}