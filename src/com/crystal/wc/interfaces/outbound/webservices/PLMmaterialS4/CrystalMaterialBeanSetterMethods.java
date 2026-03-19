package com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4;

import java.math.BigInteger;
import java.util.NoSuchElementException;

import com.crystal.wc.interfaces.outbound.webservices.util.CrystalFetchSAPCode;
import com.lcs.wc.flextype.AttributeValueList;
import com.lcs.wc.flextype.FlexType;
import com.lcs.wc.flextype.FlexTypeAttribute;
import com.lcs.wc.foundation.LCSLifecycleManaged;
import com.lcs.wc.material.LCSMaterial;
import com.lcs.wc.material.LCSMaterialSupplier;
import com.lcs.wc.supplier.LCSSupplier;
import com.lcs.wc.supplier.LCSSupplierMaster;
import com.lcs.wc.util.FormatHelper;
import com.lcs.wc.util.LCSLog;
import com.lcs.wc.util.LCSProperties;
import com.lcs.wc.util.MultiCharDelimStringTokenizer;
import com.lcs.wc.util.VersionHelper;

import wt.util.WTException;

/**
 * CrystalMaterialBeanSetterMethods.java This class will called when the methods
 * in the CrystalPLMMaterialSetBeanData called
 * 
 */
public class CrystalMaterialBeanSetterMethods {

	private BigInteger xmlMaterialID;
	private String xmlName = "";
	private String xmlBrand = "";
	private String xmlMaterialUOM = "";
	private String xmlProductEndUse = "";
	private String xmlProcurementUOM = "";
	private String xmlReferencNo = "";
	private String xmlDescription = "";
	private String xmlMaterialSupplierRef = "";
	private Float xmlPrice;
	private String xmlType = "";
	private String xmlFinish = "";
	private String xmlStatus = "";
	private String xmlVendorId = "";
	private String xmlFiberContent = "";
	private String xmlStructure = "";
	private String xmlYarn_Count_Size = "";
	private String xmlWeight = "";
	private String xmlWidthUOM = "";
	private String xmlWeightUOM = "";
	private String xmlWidth = "";
	private String xmlSourcing = "";
	private String xmlShrinkage = "";
	private String xmlYarnQuality = "";
	String sapInternalCode = "";
	private String convFactorObj = "";
	private String xmlKnitSubtype;
	private String xmlFiberType = "";
	private String xmlPresentation = "";
	private String xmlElongationL = "";
	private String xmlElongationW = "";
	private String xmlShrinkageW = "";
	private String xmlShrinkageL = "";
	private String xmlCertification = "";
	private String xmlPlantProcess = "";
	private String xmlOutSourced = "";
	private String xmlFabricSubtype = "";
	private String xmlFabricCharacteristic = "";
	private String xmlFlatKnitSubType = "";
	private String xmlCategory = "";
	private String xmlDiameter = "";
	private String xmlSize = "";
	private String xmlBases = "";
	private String xmlContent = "";
	private String xmlUnidadAlternativa2 = "";
	private String xmlOriginSystem = "";
	private String xmlMaterialStatus = "";
	private BigInteger xmlCodeSAP = null;
	private String xmlClient = "";
	private String xmlUtilLote = "";

	private static final String FLEX_ATT_MATERIAL_FIBERCONTENT = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.fiberContent").trim();
	private static final String FLEX_ATT_MATERIAL_YARN_COUNT_SIZE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.yarnCountSize").trim();
	private static final String FLEX_ATT_MATERIAL_STRUCTURE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.fabricStructure").trim();
	private static final String FLEX_ATT_MATERIAL_WEIGHT = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.weight").trim();
	private static final String FLEX_ATT_MATERIAL_WIDTHUOM = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.widthUOM").trim();
	private static final String FLEX_ATT_MATERIAL_WEIGHTUOM = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.weightUOM").trim();
	private static final String FLEX_ATT_MATERIAL_WIDTH = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.width").trim();
	private static final String FLEX_ATT_MATERIAL_STATUS = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.materialStatusValue").trim();
	private static final String FLEX_ATT_MATERIAL_HASSTATUS = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.allowedStatus").trim();
	private static final String FLEX_ATT_MATERIAL_VENDORID = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.vendorId").trim();
	private static final String FLEX_ATT_MATERIAL_BRAND = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.brand").trim();
	private static final String FLEX_ATT_MATERIAL_MATERIALUOM = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.unitOfMeasure").trim();
	private static final String FLEX_ATT_MATERIAL_PRODUCTENDUSE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.productEndUse").trim();
	private static final String FLEX_ATT_MATERIAL_PROCUREMENTUOM = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.procurementUOM").trim();
	private static final String FLEX_ATT_MATERIAL_REFERENCENO = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.referenceNumber").trim();
	private static final String FLEX_ATT_MATERIAL_DESCRIPTION = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.description").trim();
	private static final String FLEX_ATT_MATERIAL_MATERIALSUPPLIERREF = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.materialSuppRefNo").trim();
	private static final String FLEX_ATT_MATERIAL_PRICE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.materialPrice").trim();
	private static final String FLEX_ATT_MATERIAL_TYPE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.type").trim();
	private static final String FLEX_ATT_MATERIAL_FINISH = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.finish").trim();
	private static final String FLEX_ATT_MATERIAL_MATERIALID = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.materialID").trim();
	private static final String FLEX_ATT_MATERIAL_NAME = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.name").trim();
	private static final String FLEX_ATT_MATERIAL_SOURCING = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.sourcing").trim();
	private static final String FLEX_ATT_MATERIAL_SHRINKAGE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.shrinkage").trim();
	private static final String FLEX_ATT_MATERIAL_YARNQUALITY = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.yarnQuality").trim();
	private static final String FLEX_ATT_MATERIAL_OUTSOURCED = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.outSourced").trim();
	private static final String FLEX_ATT_MATERIAL_FIBERTYPE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.fiberType").trim();
	private static final String FLEX_ATT_MATERIAL_PRESENTATION = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.presentation").trim();
	private static final String FLEX_ATT_MATERIAL_ELONGATIONL = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.elongationL").trim();
	private static final String FLEX_ATT_MATERIAL_ELONGATIONW = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.elongationW").trim();
	private static final String FLEX_ATT_MATERIAL_SHRINKAGEW = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.shrinkageW").trim();
	private static final String FLEX_ATT_MATERIAL_SHRINKAGEL = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.shrinkageL").trim();
	private static final String FLEX_ATT_MATERIAL_CERTIFICATION = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.certification").trim();
	private static final String FLEX_ATT_MATERIAL_PLANTPROCESS = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.plantprocess").trim();
	private static final String FLEX_ATT_MATERIAL_FABRIC_SUBTYPE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.fabricSubType").trim();
	private static final String FLEX_ATT_MATERIAL_FABRIC_CHARACTERISTICS = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.fabricCharacteristics").trim();
	private static final String FLEX_ATT_MATERIAL_FLAT_KNIT_SUBTYPE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.flatKnitSubType").trim();
	private static final String FLEX_ATT_MATERIAL_CATEGORY = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.category").trim();
	private static final String FLEX_ATT_MATERIAL_SIZE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.size").trim();
	private static final String FLEX_ATT_MATERIAL_DIAMETER = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.diameter").trim();
	private static final String FLEX_ATT_MATERIAL_BASES = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.bases").trim();
	private static final String FLEX_ATT_MATERIAL_CONTENT_ELASTIC_NW = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.contentelastic").trim();
	private static final String FLEX_ATT_MATERIAL_UTILLOTE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.utilLote");
	private static final String FLEX_ATT_MATERIAL_CODESAP = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.codeSAP").trim();
	private static final String FLEX_ATT_MATERIAL_CONVFACTOR =  LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.convFactor").trim();
	private static final String FLEX_ATT_MATERIAL_CLIENT = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.client").trim();
	private static final String  FLEX_ATT_MATERIAL_UNIDADALTERNATIVA2 = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.unidadAlternativa2");
	
	// this does not exist on ui - they only want the string, if in future the
	// attribute is creted then pass its key -
	// private static final String FLEX_ATT_MATERIAL_ORIGIN_SYSTEM = "I1213";

	private static final boolean Debug = LCSProperties
			.getBoolean("com.crystal.wc.interfaces.outbound.webservices.material.debug");

	/**
	 * @Description setting the Material Attribute to the bean data.
	 * @param materialObject
	 * @param materialBean
	 * @param boObject
	 * @return void
	 * @throws WTException
	 */
	public void setMaterialAttributeBean(LCSMaterial materialObject, PLMMaterialRow materialBean,
			LCSLifecycleManaged boObject) throws WTException {
		if (Debug) {
			LCSLog.debug(
					"#### Start of Set Material Attribute Method inside Set Data to bean of CrystalMaterialSuppOutboundProcessor Class ####");
		}

		xmlName = (String) materialObject.getValue(FLEX_ATT_MATERIAL_NAME);
		if (xmlName != null && FormatHelper.hasContent(xmlName)) {
			materialBean.setName(xmlName);
		} else {
			materialBean.setName("");
		}

		Double tempConversion = (Double) materialObject.getValue(FLEX_ATT_MATERIAL_MATERIALID);
		long tempDoubleToLong = Long.valueOf(tempConversion.longValue());
		xmlMaterialID = BigInteger.valueOf(tempDoubleToLong);
		if (FormatHelper.hasContent(xmlMaterialID.toString())) {
			materialBean.setMaterialID(xmlMaterialID);
		}

		if (Debug) {
			LCSLog.debug("<<xmlMaterialID>> " + xmlMaterialID + " <<xmlName>> " + xmlName);
			LCSLog.debug(
					"#### End of Set Material Attribute Method inside Set Data to bean of CrystalMaterialSuppOutboundProcessor Class ####");
		}
	}

	/**
	 * @Description setting the Material->Apparel Attribute to the bean data.
	 * @param materialSuppObject
	 * @param materialObject
	 * @param materialBean
	 * @return void
	 * @throws WTException
	 */

	public void setApparelAttributeBean(LCSMaterialSupplier materialSuppObject, LCSMaterial materialObject,
			PLMMaterialRow materialBean, String Action) throws WTException {
		if (Debug) {
			LCSLog.debug(
					"#### Start of Set Apparel Attribute Method inside Set Data to bean of CrystalMaterialSuppOutboundProcessor Class ####");
		}
		xmlBrand = CrystalFetchSAPCode.fetchSAPCode(materialObject, FLEX_ATT_MATERIAL_BRAND);
		// xmlBrand=(String)materialObject.getValue(FLEX_ATT_MATERIAL_BRAND);
		if (xmlBrand != null && FormatHelper.hasContent(xmlBrand)) {
			materialBean.setBrand(xmlBrand);
		} else {
			materialBean.setBrand("");
		}

		// xmlMaterialUOM=(String)materialObject.getValue(FLEX_ATT_MATERIAL_MATERIALUOM);
		xmlMaterialUOM = CrystalFetchSAPCode.fetchSAPCode(materialObject, FLEX_ATT_MATERIAL_MATERIALUOM);
		if (xmlMaterialUOM != null && FormatHelper.hasContent(xmlMaterialUOM)) {
			materialBean.setMaterialUOM(xmlMaterialUOM);
		} else {
			materialBean.setMaterialUOM("");
		}

		// xmlProductEndUse=(String)materialObject.getValue(FLEX_ATT_MATERIAL_PRODUCTENDUSE);
		xmlProductEndUse = CrystalFetchSAPCode.fetchSAPCode(materialObject, FLEX_ATT_MATERIAL_PRODUCTENDUSE);
		if (xmlProductEndUse != null && FormatHelper.hasContent(xmlProductEndUse)) {
			materialBean.setProductEndUse(xmlProductEndUse);
		} else {
			materialBean.setProductEndUse("");
		}

		// xmlProcurementUOM=(String)materialObject.getValue(FLEX_ATT_MATERIAL_PROCUREMENTUOM);
		xmlProcurementUOM = CrystalFetchSAPCode.fetchSAPCode(materialObject, FLEX_ATT_MATERIAL_PROCUREMENTUOM);
		if (xmlProcurementUOM != null && FormatHelper.hasContent(xmlProcurementUOM)) {
			materialBean.setProcurementUOM(xmlProcurementUOM);
		} else {
			materialBean.setProcurementUOM("");
		}

		xmlReferencNo = (String) materialObject.getValue(FLEX_ATT_MATERIAL_REFERENCENO);
		if (xmlReferencNo != null && FormatHelper.hasContent(xmlReferencNo)) {
			materialBean.setReferencNo(xmlReferencNo);
		} else {
			materialBean.setReferencNo("");
		}

		xmlDescription = (String) materialObject.getValue(FLEX_ATT_MATERIAL_DESCRIPTION);
		if (xmlDescription != null && FormatHelper.hasContent(xmlDescription)) {
			materialBean.setDescription(xmlDescription);
		} else {
			materialBean.setDescription("");
		}

		xmlMaterialSupplierRef = (String) materialSuppObject.getValue(FLEX_ATT_MATERIAL_MATERIALSUPPLIERREF);
		if (xmlMaterialSupplierRef != null && FormatHelper.hasContent(xmlMaterialSupplierRef)) {
			materialBean.setMaterialSupplierRef(xmlMaterialSupplierRef);
		} else {
			materialBean.setMaterialSupplierRef("");
		}

		if (!Action.equalsIgnoreCase("Create")) {
			double tempConversion = (Double) materialSuppObject.getValue(FLEX_ATT_MATERIAL_PRICE);
			xmlPrice = (float) tempConversion;
			if (xmlPrice != 0.0) {
				if (FormatHelper.hasContent(xmlPrice.toString())) {
					materialBean.setPrice(xmlPrice);
				}
			} else {
				materialBean.setPrice((float) 0.00);
			}

		}
		xmlType = CrystalFetchSAPCode.fetchSAPCode(materialObject, FLEX_ATT_MATERIAL_TYPE);
		// xmlType=(String)materialObject.getValue(FLEX_ATT_MATERIAL_TYPE);
		if (xmlType != null && FormatHelper.hasContent(xmlType)) {
			materialBean.setType(replaceSpecialCharactersInString(xmlType));
		} else {
			materialBean.setType("");
		}
		// xmlFinish=(String)materialObject.getValue(FLEX_ATT_MATERIAL_FINISH);
		xmlFinish = CrystalFetchSAPCode.fetchSAPCode(materialObject, FLEX_ATT_MATERIAL_FINISH);
		if (xmlFinish != null && FormatHelper.hasContent(xmlFinish)) {
			materialBean.setFinish(xmlFinish);
		} else {
			materialBean.setFinish("");
		}
		
		xmlOutSourced = (String) materialObject.getValue(FLEX_ATT_MATERIAL_OUTSOURCED);
		if (xmlOutSourced != null && FormatHelper.hasContent(xmlOutSourced)) {
			materialBean.setOutSourced(xmlOutSourced);
		} else {
			materialBean.setOutSourced("");
		}
		
		
		if (Debug) {
			LCSLog.debug("<<xmlBrand>> " + xmlBrand + " <<xmlMaterialUOM>> " + xmlMaterialUOM + " <<xmlProductEndUse>> "
					+ xmlProductEndUse + " <<xmlProcurementUOM>> " + xmlProcurementUOM);
			LCSLog.debug("<<xmlReferencNo>> " + xmlReferencNo + " <<xmlDescription>> " + xmlDescription
					+ " <<xmlMaterialSupplierRef>> " + xmlMaterialSupplierRef);
			LCSLog.debug("<<xmlPrice>> " + xmlPrice + " <<xmlType>> " + xmlType + " <<xmlFinish>> " + xmlFinish);
			LCSLog.debug(
					"#### End of Set Material Attribute Method inside Set Data to bean of CrystalMaterialSuppOutboundProcessor Class ####");
		}
	}

	public String replaceSpecialCharactersInString(String string) {
		String splitString[] = string.split(":?\\|\\~\\*\\~\\|");
		String finalString = "";
		for (int i = 0; i < splitString.length; i++) {
			if (i < splitString.length - 1) {
				finalString = finalString + splitString[i] + ", ";
			} else {
				finalString = finalString + splitString[i];
			}
		}
		return finalString;
	}

	/**
	 * @Description setting the Material Supplier Attribute to the bean data.
	 * @param materialSuppObject
	 * @param materialBean
	 * @return void
	 * @throws WTException
	 */

	public void setSupplierAttributeBean(LCSMaterialSupplier materialSuppObject, LCSMaterial materialObject,
			PLMMaterialRow materialBean) throws WTException {
		if (Debug) {
			LCSLog.debug(
					"#### Start of Set Supplier Attribute Method inside Set Data to bean of CrystalMaterialSuppOutboundProcessor Class ####");
		}
		LCSSupplierMaster supplierMaster = materialSuppObject.getSupplierMaster();
		LCSSupplier supplierObj = (LCSSupplier) VersionHelper.latestIterationOf(supplierMaster);
		String materialStatus = (String) materialObject.getValue(FLEX_ATT_MATERIAL_STATUS);
		boolean flexType = materialObject.getFlexType().getFullNameDisplay().contains("Apparel\\Fabric");

		xmlStatus = (String) materialObject.getValue(FLEX_ATT_MATERIAL_STATUS);
		if (xmlStatus != null && FormatHelper.hasContent(xmlStatus)) {
			xmlStatus = Character.toUpperCase(xmlStatus.charAt(0)) + xmlStatus.substring(1);
			materialBean.setStatus(xmlStatus);
		} else {
			materialBean.setStatus("");
		}

		xmlVendorId = (String) supplierObj.getValue(FLEX_ATT_MATERIAL_VENDORID);
		if (xmlVendorId != null && FormatHelper.hasContent(xmlVendorId)) {
			materialBean.setVendorId(xmlVendorId);
		} else {
			materialBean.setVendorId("");
		}

		if (Debug) {
			LCSLog.debug("<<xmlStatus>> " + xmlStatus + " <<xmlVendorId>> " + xmlVendorId);
			LCSLog.debug(
					"#### End of Set Supplier Attribute Method inside Set Data to bean of CrystalMaterialSuppOutboundProcessor Class ####");
		}
	}

	/**
	 * @Description setting the Material->Apparel->Trims Attribute to the bean data.
	 * @param materialObject
	 * @param materialBean
	 * @return void
	 * @throws WTException
	 */

	public void setTrimsAttributeBean(LCSMaterial materialObject, PLMMaterialRow materialBean) throws WTException {
		String flexType = materialObject.getFlexType().getFullNameDisplay();

		// DO ALL THE COING FOR THE MATERIAL > APPAREL > TRIM HERE ONLY.

		if (flexType.contains("Apparel\\Trims")) {

			xmlBases = (String) materialObject.getValue(FLEX_ATT_MATERIAL_BASES);
			if (xmlBases != null && FormatHelper.hasContent(xmlBases)) {
				
				// Directly replace delimiter with comma
				String allValuesWithCommaDelimiter = xmlBases.replaceAll("\\|~\\*~\\|", ",").replaceAll(",$", "");
				
				materialBean.setBase(allValuesWithCommaDelimiter);
			} else {
				materialBean.setBase("");
			}
			
			String strClient = (String) materialObject.getValue(FLEX_ATT_MATERIAL_CLIENT);
			xmlClient = (String) (materialObject.getFlexType().getAttribute(FLEX_ATT_MATERIAL_CLIENT)
					.getAttValueList().getValue(strClient, java.util.Locale.getDefault()));
			if (xmlClient != null && FormatHelper.hasContent(xmlClient)) {
				materialBean.setClient(xmlClient);
			} else {
				materialBean.setClient("");
			}
			
			//FLEX_ATT_MATERIAL_CONTENT_ELASTIC_NW

			if (flexType.contains("Apparel\\Trims\\Elastic")) {
				xmlContent = CrystalFetchSAPCode.fetchSAPCode(materialObject, FLEX_ATT_MATERIAL_CONTENT_ELASTIC_NW);
				if (xmlContent != null && FormatHelper.hasContent(xmlContent)) {
					materialBean.setContent(xmlContent);
				} else {
					materialBean.setContent("");
				}
			}
			

			// AND SO ON..
		}
		
		if (flexType.contains("Apparel\\Trims\\Thread")) {
			
			//convFactorObj = (Double) materialObject.getValue(FLEX_ATT_MATERIAL_CONVFACTOR);
			convFactorObj = CrystalFetchSAPCode.fetchSAPCode(materialObject, FLEX_ATT_MATERIAL_CONVFACTOR);
			String xmlConvFactor = (convFactorObj != null) ? convFactorObj.toString() : "";
			if (xmlConvFactor != null && FormatHelper.hasContent(xmlConvFactor)) {
				materialBean.setConvFactor(xmlConvFactor);
			} else {
				materialBean.setConvFactor("");
			}
			
		}
		
	}

	/**
	 * @Description setting the Material->Apparel->Fabric Attribute to the bean
	 *              data.
	 * @param materialObject
	 * @param materialBean
	 * @return void
	 * @throws WTException
	 */

	public void setApparelFabricAttributeBean(LCSMaterial materialObject, PLMMaterialRow materialBean, String action)
			throws WTException {

		if (Debug) {
			LCSLog.debug(
					"#### Start of Set Apparel Fabric Attribute Method inside Set Data to Bean of CrystalMaterialSuppOubtBoundProcessor Class####");
		}
		// xmlFiberContent=(String)materialObject.getValue(FLEX_ATT_MATERIAL_FIBERCONTENT);
		String flexType = materialObject.getFlexType().getFullNameDisplay();

		if (flexType.contains("Apparel\\Fabric")) {
			xmlFiberContent = CrystalFetchSAPCode.fetchSAPCode(materialObject, FLEX_ATT_MATERIAL_FIBERCONTENT);
			if (xmlFiberContent != null && FormatHelper.hasContent(xmlFiberContent)) {
				materialBean.setFiberContent(xmlFiberContent);
			} else {
				materialBean.setFiberContent("");
			}
		}
		
		
		if (flexType.contains("Apparel\\Fabric")) {
			xmlUnidadAlternativa2 = CrystalFetchSAPCode.fetchSAPCode(materialObject, FLEX_ATT_MATERIAL_UNIDADALTERNATIVA2);
			xmlUnidadAlternativa2 = (xmlUnidadAlternativa2 != null) ? xmlUnidadAlternativa2.toString() : "";
			if (xmlUnidadAlternativa2 != null && FormatHelper.hasContent(xmlUnidadAlternativa2)) {
				materialBean.setUnidadAlternativa2(xmlUnidadAlternativa2);
			} else {
				materialBean.setUnidadAlternativa2("");
			}
			
		}
		 
		
		// xmlStructure =
		// CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_STRUCTURE);
		if (flexType.contains("Apparel\\Fabric\\Knit")) {
			xmlStructure = materialObject.getFlexType().getAttribute(FLEX_ATT_MATERIAL_STRUCTURE).getAttValueList()
					.getValueFromValueStore((String) materialObject.getValue(FLEX_ATT_MATERIAL_STRUCTURE), "SAP Code");

			if (xmlStructure != null && FormatHelper.hasContent(xmlStructure)) {
				materialBean.setStructure(xmlStructure);
			} else {
				materialBean.setStructure("");
			}
		} else if (flexType.contains("Apparel\\Fabric\\Woven")) {
			// System.out.println("its flexType is : " + flexType);
			xmlStructure = materialObject.getFlexType().getAttribute(FLEX_ATT_MATERIAL_STRUCTURE).getAttValueList()
					.getValueFromValueStore((String) materialObject.getValue(FLEX_ATT_MATERIAL_STRUCTURE), "SAP Code");

			if (xmlStructure != null && FormatHelper.hasContent(xmlStructure)) {
				materialBean.setStructure(xmlStructure);
			} else {
				materialBean.setStructure("");
			}
		} else if (flexType.contains("Apparel\\Fabric\\Textile Trims")) {
			xmlStructure = materialObject.getFlexType().getAttribute(FLEX_ATT_MATERIAL_STRUCTURE).getAttValueList()
					.getValueFromValueStore((String) materialObject.getValue(FLEX_ATT_MATERIAL_STRUCTURE), "SAP CODE");
			// System.out.println("its flexType is : " + flexType);
			if (xmlStructure != null && FormatHelper.hasContent(xmlStructure)) {
				materialBean.setStructure(xmlStructure);
			} else {
				materialBean.setStructure("");
			}
		}

		if (flexType.contains("Apparel\\Fabric\\Knit")) {
			xmlYarn_Count_Size = (String) materialObject.getValue(FLEX_ATT_MATERIAL_YARN_COUNT_SIZE);
			if (xmlYarn_Count_Size != null && FormatHelper.hasContent(xmlYarn_Count_Size)) {
				materialBean.setYarn_Count_Size(xmlYarn_Count_Size);
			} else {
				materialBean.setYarn_Count_Size("");
			}
		}

		if (flexType.contains("Apparel\\Fabric")) {
			xmlWeight = (String) materialObject.getValue(FLEX_ATT_MATERIAL_WEIGHT);
			if (xmlWeight != null && FormatHelper.hasContent(xmlWeight)) {
				materialBean.setWeight(xmlWeight);
			} else {
				materialBean.setWeight("");
			}
		}

		if (flexType.contains("Apparel\\Fabric\\Knit") || flexType.contains("Apparel\\Fabric\\Woven")) {
			xmlWidthUOM = CrystalFetchSAPCode.fetchSAPCode(materialObject, FLEX_ATT_MATERIAL_WIDTHUOM);
			if (xmlWidthUOM != null && FormatHelper.hasContent(xmlWidthUOM)) {
				materialBean.setWidthUOM(xmlWidthUOM);
			} else {
				materialBean.setWidthUOM("");
			}
		}

		if (flexType.contains("Apparel\\Fabric\\Knit") || flexType.contains("Apparel\\Fabric\\Woven")
				|| flexType.contains("Apparel\\Trims\\Guipure")) {
			xmlWeightUOM = CrystalFetchSAPCode.fetchSAPCode(materialObject, FLEX_ATT_MATERIAL_WEIGHTUOM);
			if (xmlWeightUOM != null && FormatHelper.hasContent(xmlWeightUOM)) {
				materialBean.setWeightUOM(xmlWeightUOM);
			} else {
				materialBean.setWeightUOM("");
			}
		}

		if (flexType.contains("Apparel\\Trims\\Elastic") || flexType.contains("Apparel\\Trims\\Hanger Loop")
				|| flexType.contains("Apparel\\Trims\\Tape")) {
			xmlWidth = (String) materialObject.getValue(FLEX_ATT_MATERIAL_WIDTH);
			if (xmlWidth != null && FormatHelper.hasContent(xmlWidth)) {
				materialBean.setWidth(xmlWidth);
			} else {
				materialBean.setWidth("");
			}
		}

		// START - adding sourcing in Material/apparel/fabric level
		if (flexType.contains("Apparel\\Fabric")) {
			String strAttValue = (String) materialObject.getValue(FLEX_ATT_MATERIAL_SOURCING);
			xmlSourcing = (String) (materialObject.getFlexType().getAttribute(FLEX_ATT_MATERIAL_SOURCING)
					.getAttValueList().getValue(strAttValue, java.util.Locale.getDefault()));
			if (xmlSourcing != null && FormatHelper.hasContent(xmlSourcing)) {
				materialBean.setSourcing(xmlSourcing);
			} else {
				materialBean.setSourcing("");
			}
		}

		// END - adding sourcing in Material/apparel/fabric level
		if (flexType.contains("Apparel\\Fabric")) {
			xmlShrinkage = (String) materialObject.getValue(FLEX_ATT_MATERIAL_SHRINKAGE);
			if (xmlShrinkage != null && FormatHelper.hasContent(xmlShrinkage)) {
				materialBean.setShrinkage(xmlShrinkage);
			} else {
				materialBean.setShrinkage("");
			}
		}

		if (flexType.contains("Apparel\\Fabric") || flexType.contains("Apparel\\Yarns")) {
			xmlYarnQuality = CrystalFetchSAPCode.fetchSAPCode(materialObject, FLEX_ATT_MATERIAL_YARNQUALITY);
			if (xmlYarnQuality != null && FormatHelper.hasContent(xmlYarnQuality)) {
				materialBean.setYarnQuality(xmlYarnQuality);
			} else {
				materialBean.setYarnQuality("");
			}
		}

		// START FIBERTYPE
		if (flexType.contains("Apparel\\Fabric")) {
			String strFiberType = (String) materialObject.getValue(FLEX_ATT_MATERIAL_FIBERTYPE);
			xmlFiberType = materialObject.getFlexType().getAttribute(FLEX_ATT_MATERIAL_FIBERTYPE).getAttValueList()
					.getValueFromValueStore((String) materialObject.getValue(FLEX_ATT_MATERIAL_FIBERTYPE), "SAP CODE");
			if (xmlFiberType != null && FormatHelper.hasContent(xmlFiberType)) {
				materialBean.setFiberType(xmlFiberType);

			} else {
				materialBean.setFiberType("");
			}
		}
		// END FIBERTYPE

		// START PRESENTATION
		if (flexType.contains("Apparel\\Fabric")) {
			xmlPresentation = materialObject.getFlexType().getAttribute(FLEX_ATT_MATERIAL_PRESENTATION)
					.getAttValueList().getValueFromValueStore(
							(String) materialObject.getValue(FLEX_ATT_MATERIAL_PRESENTATION), "SAP CODE");
			if (xmlPresentation != null && FormatHelper.hasContent(xmlPresentation)) {
				materialBean.setPresentation(xmlPresentation);
			} else {
				materialBean.setPresentation("");
			}
		}
		// END PRESENTATION

		// START ELONGATIONL
		if (flexType.contains("Apparel\\Fabric")) {
			xmlElongationL = (String) materialObject.getValue(FLEX_ATT_MATERIAL_ELONGATIONL);
			if (xmlElongationL != null && FormatHelper.hasContent(xmlElongationL)) {
				materialBean.setElongationL(xmlElongationL);
			} else {
				materialBean.setElongationL("");
			}
		}
		// END ELONGATIONL

		// START ELONGATIONW
		if (flexType.contains("Apparel\\Fabric")) {
			xmlElongationW = (String) materialObject.getValue(FLEX_ATT_MATERIAL_ELONGATIONW);
			if (xmlElongationW != null && FormatHelper.hasContent(xmlElongationW)) {
				materialBean.setElongationW(xmlElongationW);
			} else {
				materialBean.setElongationW("");
			}
		}
		// END ELONGATIONW

		// START SHRINKAGEW
		if (flexType.contains("Apparel\\Fabric")) {
			xmlShrinkageW = (String) materialObject.getValue(FLEX_ATT_MATERIAL_SHRINKAGEW);
			if (xmlShrinkageW != null && FormatHelper.hasContent(xmlShrinkageW)) {
				materialBean.setShrinkageW(xmlShrinkageW);
			} else {
				materialBean.setShrinkageW("");
			}
		}
		// END SHRINKAGEW

		// START SHRINKAGEL
		if (flexType.contains("Apparel\\Fabric") || flexType.contains("Apparel\\Yarns")) {
			xmlShrinkageL = (String) materialObject.getValue(FLEX_ATT_MATERIAL_SHRINKAGEL);
			if (xmlShrinkageL != null && FormatHelper.hasContent(xmlShrinkageL)) {
				materialBean.setShrinkageL(xmlShrinkage);
			} else {
				materialBean.setShrinkageL("");
			}
		}
		// END SHRINKAGEL

		// START CERTIFICATION
		if (flexType.contains("Apparel\\Fabric")) {
			xmlCertification = materialObject.getFlexType().getAttribute(FLEX_ATT_MATERIAL_CERTIFICATION)
					.getAttValueList().getValueFromValueStore(
							(String) materialObject.getValue(FLEX_ATT_MATERIAL_CERTIFICATION), "SAP CODE");
			if (xmlCertification != null && FormatHelper.hasContent(xmlCertification)) {
				materialBean.setCertification(xmlCertification);
			} else {
				materialBean.setCertification("");
			}
		}
		// END CERTIFICATION

		// START PLANTPROCESS
		if (flexType.contains("Apparel\\Fabric")) {
			xmlPlantProcess = (String) materialObject.getValue(FLEX_ATT_MATERIAL_PLANTPROCESS);
			if (xmlPlantProcess != null && FormatHelper.hasContent(xmlPlantProcess)) {
				materialBean.setProPlanta(xmlPlantProcess);
			} else {
				materialBean.setProPlanta("");
			}
		}
		// END PLANTPROCESS

		// START Fabric Subtype
		if (flexType.contains("Apparel\\Fabric")) {
			xmlFabricSubtype = materialObject.getFlexType().getAttribute(FLEX_ATT_MATERIAL_FABRIC_SUBTYPE)
					.getAttValueList().getValueFromValueStore(
							(String) materialObject.getValue(FLEX_ATT_MATERIAL_FABRIC_SUBTYPE), "SAP CODE");
			if (xmlFabricSubtype != null && FormatHelper.hasContent(xmlFabricSubtype)) {
				materialBean.setKnitSubtype(xmlFabricSubtype);
			} else {
				materialBean.setKnitSubtype("");
			}
		}
		// END Fabric Subtype

		// START Fabric CHARACTERISTICS
		if (flexType.contains("Apparel\\Fabric")) {
			xmlFabricCharacteristic = materialObject.getFlexType()
					.getAttribute(FLEX_ATT_MATERIAL_FABRIC_CHARACTERISTICS).getAttValueList().getValueFromValueStore(
							(String) materialObject.getValue(FLEX_ATT_MATERIAL_FABRIC_CHARACTERISTICS), "SAP CODE");
			if (xmlFabricCharacteristic != null && FormatHelper.hasContent(xmlFabricCharacteristic)) {
				materialBean.setKnitCharacteristic(xmlFabricCharacteristic);
			} else {
				materialBean.setKnitCharacteristic("");
			}
		}
		// END Fabric CHARACTERISTICS

		// START FLAT KNIT SUBTYPE
		if (flexType.contains("Apparel\\Fabric")) {
			xmlFlatKnitSubType = materialObject.getFlexType().getAttribute("FlatKnitSubtype").getAttValueList()
					.getValueFromValueStore((String) materialObject.getValue("FlatKnitSubtype"), "SAP CODE");
			if (xmlFlatKnitSubType != null && FormatHelper.hasContent(xmlFlatKnitSubType)) {
				materialBean.setFlatKnitSubtype(xmlFlatKnitSubType);
			} else {
				materialBean.setFlatKnitSubtype("");
			}
		}
		// END FLAT KNIT SUBTYPE

		// START CATEGORY
		if (flexType.contains("Apparel\\Fabric")) {
			String strCategory = (String) materialObject.getValue(FLEX_ATT_MATERIAL_CATEGORY);
			xmlCategory = (String) (materialObject.getFlexType().getAttribute(FLEX_ATT_MATERIAL_CATEGORY)
					.getAttValueList().getValue(strCategory, java.util.Locale.getDefault()));
			if (xmlCategory != null && FormatHelper.hasContent(xmlCategory)) {
				materialBean.setCategory(xmlCategory);
			} else {
				materialBean.setCategory("");
			}
		}
		// END CATEGORY

		// call the method that will give the values present the diameter and also trim
		// the portion |~*~|
		if (flexType.contains("Apparel\\Fabric")) {
			xmlDiameter = (String) materialObject.getValue(FLEX_ATT_MATERIAL_DIAMETER);
			if (xmlDiameter != null && FormatHelper.hasContent(xmlDiameter)) {
				String key = FLEX_ATT_MATERIAL_DIAMETER;
				String materialEW = xmlDiameter;
				FlexType materialFlexType = materialObject.getFlexType();
				String allValuesWithCommaDelimiter = getMultiAttributeDislayValueAfterTrimming(materialFlexType, key,
						String.valueOf(materialEW));
				materialBean.setDiameter(allValuesWithCommaDelimiter);
			} else {
				materialBean.setDiameter("");
			}

			// call the method that will give the values present the diameter and also trim
			// the portion |~*~|
			xmlSize = (String) materialObject.getValue(FLEX_ATT_MATERIAL_SIZE);
			// AttributeValueList getAttValueList =
			// materialObject.getFlexType().getAttribute(FLEX_ATT_MATERIAL_SIZE).getAttValueList();
			// System.out.println("getAttValueList SIZE : " + getAttValueList);
			// System.out.println("xmlSize : " + xmlSize);
			if (xmlSize != null && FormatHelper.hasContent(xmlSize)) {
				String key = FLEX_ATT_MATERIAL_SIZE;
				String materialEW = xmlSize;
				FlexType materialFlexType = materialObject.getFlexType();
				String allValuesWithCommaDelimiter = getMultiAttributeDislayValueAfterTrimming(materialFlexType, key,
						String.valueOf(materialEW));
				// System.out.println("allValuesWithCommaDelimiter : " +
				// allValuesWithCommaDelimiter);
				materialBean.setSize(allValuesWithCommaDelimiter);
			} else {
				materialBean.setSize("");
			}
		}

		// send the Origin System only in the case of fabric materials
		// START ORIGIN SYSTEM
		String materialType = materialObject.getFlexType().getFullNameDisplay();
		if (materialType.contains("Apparel\\Fabric")) {
			materialBean.setSistema_origen("I1213");
		}
		// END ORIGIN SYSTEM

		// START setting the conversion = 1;
		materialBean.setConversion("1");
		// END setting the conversion = 1;

		// START Code SAP
		if (flexType.contains("Apparel\\Fabric")) {
			Object xmlCodeSAPDouble = materialObject.getValue(FLEX_ATT_MATERIAL_CODESAP);

			// Convert Object to Double
			double codeSAPDouble = ((Number) xmlCodeSAPDouble).doubleValue();

			// Convert double to long using rounding
			long codeSAPLong = Math.round(codeSAPDouble);
			xmlCodeSAP = BigInteger.valueOf(codeSAPLong);
			if (xmlCodeSAP.longValue() != 0 && FormatHelper.hasContent(xmlCodeSAP.toString())) {
				materialBean.setCodeSap(xmlCodeSAP);
			} else {
				materialBean.setCodeSap(null);
			}
		}
		// END Code SAP

		if (Debug) {
			LCSLog.debug("<<xmlFiberContent>> " + xmlFiberContent + " <<xmlShrinkage>> " + xmlShrinkage
					+ " <<xmlStructure>> " + xmlStructure + " <<xmlYarn_Count_Size>> " + xmlYarn_Count_Size
					+ " <<xmlWeight>> " + xmlWeight);
			LCSLog.debug("<<xmlWidthUOM>> " + xmlWidthUOM + " <<xmlWeightUOM>> " + xmlWeightUOM + " <<xmlWidth>> "
					+ xmlWidth);

			LCSLog.debug(
					"#### End of Set Apparel Fabric Attribute Method inside Set Data to Bean of CrystalMaterialSuppOubtBoundProcessor Class####");
		}
	}

	public void setApparelYarnsAttributeBean(LCSMaterial materialObject, PLMMaterialRow materialBean, String action)
			throws WTException {

		if (Debug) {
			LCSLog.debug(
					"#### Start of Set Apparel YARNS Attribute Method inside Set Data to Bean of CrystalMaterialSuppOubtBoundProcessor Class####");
		}

		// UTILLOTE FOR YARN MATERIALS
		String getMaterialType = materialObject.getFlexType().getFullNameDisplay();

		if (getMaterialType.contains("Apparel\\Yarns")) {
			xmlUtilLote = (String) materialObject.getValue(FLEX_ATT_MATERIAL_UTILLOTE);
			if (xmlUtilLote != null && FormatHelper.hasContent(xmlUtilLote)) {
				String key = FLEX_ATT_MATERIAL_UTILLOTE;
				String materialEW = xmlUtilLote;
				FlexType materialFlexType = materialObject.getFlexType();
				String allValuesWithCommaDelimiter = getMultiAttributeDislayValueAfterTrimming(materialFlexType, key,
						String.valueOf(materialEW));
				materialBean.setUtilLote(allValuesWithCommaDelimiter);
			} else {
				materialBean.setUtilLote("");
			}
		}

	}
	
	public void setApparelPackagingAttributeBean(LCSMaterial materialObject, PLMMaterialRow materialBean)
			throws WTException {

		if (Debug) {
			LCSLog.debug(
					"#### Start of Set Apparel Packaging Attribute Method inside Set Data to Bean of CrystalMaterialSuppOubtBoundProcessor Class####");
		}

		// UTILLOTE FOR YARN MATERIALS
		String getMaterialType = materialObject.getFlexType().getFullNameDisplay();

		if (getMaterialType.contains("Apparel\\Packaging")) {
			String strClient = (String) materialObject.getValue(FLEX_ATT_MATERIAL_CLIENT);
			xmlClient = (String) (materialObject.getFlexType().getAttribute(FLEX_ATT_MATERIAL_CLIENT)
					.getAttValueList().getValue(strClient, java.util.Locale.getDefault()));
			if (xmlClient != null && FormatHelper.hasContent(xmlClient)) {
				materialBean.setClient(xmlClient);
			} else {
				materialBean.setClient("");
			}
		}

	}

	// call this method to get the multi list display values [pass the 3 parameteres
	// in it]==>
	// example==> this method is called for xmlDiameter as well as xmlSize too in
	// this code see them to understand
	public String getMultiAttributeDislayValueAfterTrimming(FlexType materialFlexType, String attrKey, String attrValue)
			throws NoSuchElementException, WTException {

		String displayValue = "";
		if (FormatHelper.hasContent(attrValue)) {
			final MultiCharDelimStringTokenizer multiCharDelimTokenizer = new MultiCharDelimStringTokenizer(attrValue,
					"|~*~|");
			String tempDisplayValue = "";
			while (multiCharDelimTokenizer.hasMoreElements()) {
				tempDisplayValue = getSingleDisplayValue(materialFlexType, attrKey,
						multiCharDelimTokenizer.nextToken().trim());
				if (FormatHelper.hasContent(displayValue)) {
					if (FormatHelper.hasContent(tempDisplayValue)) {
						displayValue = displayValue + "," + tempDisplayValue;
					}
				} else {
					displayValue = tempDisplayValue;
				}
			}
		}
		return displayValue;
	}

	public static String getSingleDisplayValue(final FlexType materialFlexType, final String attrKey,
			final String attrValue) throws WTException {

		String displayValue = "";
		if (FormatHelper.hasContentAllowZero(attrValue)) {
			final FlexTypeAttribute flexAtt = materialFlexType.getAttribute(attrKey);

			final AttributeValueList attList = flexAtt.getAttValueList();
			displayValue = attList.getValueFromValueStore(attrValue, "SAP CODE");
		}

		return displayValue;
	}

}