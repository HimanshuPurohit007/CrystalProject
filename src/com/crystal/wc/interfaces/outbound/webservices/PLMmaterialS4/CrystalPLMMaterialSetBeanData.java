package com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4;

import wt.util.WTException;

import com.crystal.wc.interfaces.outbound.webservices.util.CrystalFetchSAPCode;
import com.lcs.wc.foundation.LCSLifecycleManaged;
import com.lcs.wc.material.LCSMaterial;
import com.lcs.wc.material.LCSMaterialSupplier;
import com.lcs.wc.util.FormatHelper;
import com.lcs.wc.util.LCSLog;
import com.lcs.wc.util.LCSProperties;
/**
 * CrystalPLMMaterialSetBeanData.java
 * This class will called when the setBean data call from the CrystalMaterialSuppOutboundProcessor class 
 * 
 */
public class CrystalPLMMaterialSetBeanData {
	
	com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4.CrystalMaterialBeanSetterMethods materialSetBean;
	com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4.CrystalMaterialBeanSettingMethods materialSettingBean;
	com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4.CrystalMaterialConstantMethods materialConstantMethod;
	private String xmlEventType="";
	private String xmlOrigin="";
	private String xmlNoOfholes="";
	private String xmlWarningInstructions="";
	private String xmlReferencenumber="";
	private String xmlSubType="";
	private String xmlSize="";
	private String xmlDiameter="";
	private String xmlElongation="";
	private String xmlWidth="";
	private String xmlWeight="";
	private String xmlWeightUOM="";
	private String xmlConstruction="";
	private String xmlBuckleSize="";
	private String xmlWireSize="";
	private String xmlThickness=""; //ADDED ON 3RD AUGUST 
	private String xmlGauge=""; //ADDED ON 4th AUGUST 
	private String xmlZipperLength=""; // added on 4th aug 
	private String xmlLines="";
	private String xmlPosition="";
	private String xmlCharacteristic="";
	private String xmlType="";
	private String xmlFinish="";
	private String xmlBase="";
	private String xmlConsumption="";
	private String xmlEndtype="";
	private String xmlLeadTime = ""; //Added on 20 July 2020
	
	private static final String FLEX_ATT_MATERIAL_EVENTTYPE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.eventType").trim();
	private static final String FLEX_ATT_MATERIAL_CONSTRUCTION = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.construction").trim();
	private static final String FLEX_ATT_MATERIAL_ORIGIN = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.origin").trim();
	private static final String FLEX_ATT_MATERIAL_TRIMS_CONTENT = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.content").trim();
	private static final String FLEX_ATT_MATERIAL_NOOFHOLES = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.noOfHoles").trim();
	private static final String FLEX_ATT_MATERIAL_WARNINGINSTRUCTIONS = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.warningInstructions").trim();
	private static final String FLEX_ATT_MATERIAL_REFERENCENUMBER = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.referenceNumber").trim();
	private static final String FLEX_ATT_MATERIAL_RIVETSUBTYPE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.rivetSubType").trim();
	private static final String FLEX_ATT_MATERIAL_LININGSUBTYPE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.liningSubType").trim();
	private static final String FLEX_ATT_MATERIAL_BUTTONSIZE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.trimsButtonSize").trim();
	private static final String FLEX_ATT_MATERIAL_SIZE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.hangTagSize").trim();
	private static final String FLEX_ATT_MATERIAL_DIAMETER = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.diameter").trim();
	private static final String FLEX_ATT_MATERIAL_ELONGATION = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.elongation").trim();
	private static final String FLEX_ATT_MATERIAL_DRAWELONGATION = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.drawElongation").trim();	
	private static final String FLEX_ATT_MATERIAL_WIDTH = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.width").trim();
	private static final String FLEX_ATT_MATERIAL_GUIPUREWIDTH = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.guiperWidth").trim();	
	private static final String FLEX_ATT_MATERIAL_WEIGHTUOM = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.weightUOM").trim();
	private static final boolean Debug = LCSProperties.getBoolean("com.crystal.wc.interfaces.outbound.webservices.material.debug");
	private static final String FLEX_ATT_MATERIAL_WEIGHT = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.weight").trim();
	private static final String FLEX_ATT_MATERIAL_BUCKLE_SIZE=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.buckleSize").trim();
	private static final String FLEX_ATT_MATERIAL_WIRE_SIZE=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.wireSize").trim();
	private static final String FLEX_ATT_MATERIAL_THICKNESS = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.thickness").trim();//added on 3rd aug
	private static final String FLEX_ATT_MATERIAL_GAUGE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.gauge").trim();//added on 3rd aug
	private static final String FLEX_ATT_MATERIAL_ZIPPER_LENGTH = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.zipperLength").trim();//added on 4TH aug
	private static final String FLEX_ATT_MATERIAL_LINES =  LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.lines").trim();//added on 4TH aug
	private static final String FLEX_ATT_MATERIAL_POSITION =  LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.position").trim();//added on 4TH aug
	private static final String FLEX_ATT_MATERIAL_CHARACTERISTIC = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.characteristic").trim();
	private static final String FLEX_ATT_MATERIAL_TYPE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.type").trim();
	private static final String FLEX_ATT_MATERIAL_FINISH = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.finish").trim();
	private static final String FLEX_ATT_MATERIAL_BASE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.base").trim();
	private static final String FLEX_ATT_MATERIAL_CONSUMPTION = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.consumption").trim();
	private static final String FLEX_ATT_MATERIAL_ENDTYPE = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.endtype").trim();
	private static final String FLEX_ATT_MATERIAL_LEADTIME = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.leadtime").trim();
	
	public CrystalPLMMaterialSetBeanData(){
		materialSetBean = new CrystalMaterialBeanSetterMethods();
		materialSettingBean = new CrystalMaterialBeanSettingMethods();
		materialConstantMethod = new CrystalMaterialConstantMethods();
	}

	/**
	 * @Description setting the bean data.
	 * @param transId
	 * @param materialObj
	 * @return materialBean
	 * @throws WTException
	 */

	public PLMMaterialRow setDataToBean(Long transId,LCSMaterialSupplier materialSuppObject ,LCSLifecycleManaged boObject,LCSMaterial materialObject, String Action) throws WTException{
		
		if(Debug){LCSLog.debug("#### Start of Set Data to Bean Method in CrystalMaterialSuppOutboundProcessor Class ####");}
		PLMMaterialRow materialBean=new PLMMaterialRow();
	
		String flexObjectType = materialSuppObject.getFlexType().getFullNameDisplay();
		String flex[] = flexObjectType.split(":?\\\\");
		String conditionMatch = flex[flex.length-1].trim().replace(" ","").replace("&","_").replace("-","_");
		if(flexObjectType != null && FormatHelper.hasContent(flexObjectType)){
			materialBean.setMaterialType(flexObjectType);
		}else{
			materialBean.setMaterialType("");
		}
		materialSetBean.setMaterialAttributeBean(materialObject, materialBean,boObject);
		materialBean.setTransactionId((transId.toString()));
		materialSetBean.setApparelAttributeBean(materialSuppObject, materialObject, materialBean, Action);
		materialSetBean.setSupplierAttributeBean(materialSuppObject, materialObject, materialBean);
		xmlEventType=(String)boObject.getValue(FLEX_ATT_MATERIAL_EVENTTYPE);
		if(xmlEventType != null && FormatHelper.hasContent(xmlEventType)){
			materialBean.setEventType(xmlEventType);
		}else{
			materialBean.setEventType("");
		}
		
		/*
		xmlLeadTime=String.valueOf(materialSuppObject.getValue(FLEX_ATT_MATERIAL_LEADTIME));
		//System.out.println("lead time added to xml--xmlLeadTime---------"+xmlLeadTime);
		if(xmlLeadTime != null && FormatHelper.hasContent(xmlLeadTime)){
			materialBean.setLeadTime(xmlLeadTime);
		}else{
			materialBean.setLeadTime("");
		}			
		*/
		
		if (!"Apparel\\Fabric\\Textile Trims".equalsIgnoreCase(materialObject.getFlexType().getFullNameDisplay())) {
		//System.out.println("conditionMatch------->"+CrysatlMaterialEnumConstants.SubContentType.valueOf(conditionMatch));
		//Switch case depends on the enum constants after replace of '-' to '_' from the last string obtained from the flexobject type
		if(Debug){LCSLog.debug("Sub Type Condition is "+CrysatlMaterialEnumConstants.SubContentType.valueOf(conditionMatch));}
		switch(CrysatlMaterialEnumConstants.SubContentType.valueOf(conditionMatch))
		{
		case Material:
		case Apparel:
			break;
			
		case Chemical:
		case Auxiliary:
		case Chemicalproduct:
		case Dye:
		case Pigment:
		case Applique_patch:	
		case Denimfinishes:
		case GarmentDyeing:
	    case LaserCut:
	    case Print:
	    case Sequin_Beading:
	    case Washing:
	    	break;
	    
	    case Embroidery:
			materialSettingBean.setApparelEmbrioderyAttributeBean(materialObject, materialBean);
			break;
			
	    case Fabric:			
			materialSetBean.setApparelFabricAttributeBean(materialObject, materialBean, conditionMatch);
			break;
			
		case Knit:
			materialSetBean.setApparelFabricAttributeBean(materialObject, materialBean, conditionMatch);
		//	materialSettingBean.setFabricKnitAttributeBean(materialObject, materialBean);
			break;
			
		case Woven:
			materialSetBean.setApparelFabricAttributeBean(materialObject, materialBean, conditionMatch);
			materialSettingBean.setFabricWovenAttributeBean(materialObject, materialBean);
			break;
			
		case Faux:
		case Leather:
			materialSettingBean.setApparelLeatherAttributeBean(materialObject, materialBean);
			break;
			
		case Natural:
			materialSettingBean.setApparelLeatherAttributeBean(materialObject, materialBean);
			xmlOrigin = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_ORIGIN);
			//xmlOrigin=(String)materialObject.getValue(FLEX_ATT_MATERIAL_ORIGIN);
		    if(xmlOrigin != null && FormatHelper.hasContent(xmlOrigin)){
		    	materialBean.setOrigin(xmlOrigin);
		    }else{
		    	materialBean.setOrigin("");
		    }
		    break;
		
		case AdhesiveTape:
			materialSetBean.setApparelPackagingAttributeBean(materialObject, materialBean);
			materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
			xmlType = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_TYPE );
			if( xmlType != null && FormatHelper.hasContent(xmlType)){
				materialBean.setType(xmlType);
			}else{
				materialBean.setType("");
			}
			break;
	    case Boxes:
	    	materialSetBean.setApparelPackagingAttributeBean(materialObject, materialBean);
			materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
			break;
		//case HangTag:
	    case HangTag:
	    	materialSetBean.setApparelPackagingAttributeBean(materialObject, materialBean);
			materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
			xmlSize=(String)materialObject.getValue(FLEX_ATT_MATERIAL_SIZE);
			if(xmlSize != null && FormatHelper.hasContent(xmlSize)){
				materialBean.setSize(xmlSize);
			}else{
				materialBean.setSize("");
			} 
			break;
		
	    case PolyCover:
	    	materialSetBean.setApparelPackagingAttributeBean(materialObject, materialBean);
			materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
			break;
			
	    case Stickers:
	    	materialSetBean.setApparelPackagingAttributeBean(materialObject, materialBean);
			xmlSize = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_SIZE);
			if(xmlSize != null && FormatHelper.hasContent(xmlSize)){
				materialBean.setSize(xmlSize);
			}else{
				materialBean.setSize("");
			}
			
			xmlThickness=(String)materialObject.getValue(FLEX_ATT_MATERIAL_THICKNESS); 
			if( xmlThickness != null && FormatHelper.hasContent(xmlThickness)){
				materialBean.setThickness(xmlThickness);
			}else{
				materialBean.setThickness("");
			}
			
			
		
		break;
	    case Sizer:
	    	materialSetBean.setApparelPackagingAttributeBean(materialObject, materialBean);
	    	materialConstantMethod.setThicknessAndDimension(materialObject, materialBean);
	    	materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
			xmlSize = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_SIZE);
			if(xmlSize != null && FormatHelper.hasContent(xmlSize)){
				materialBean.setSize(xmlSize);
			}else{
				materialBean.setSize("");
			}
	    	break;
	    	
		case Stick: // added on 29th august 
			materialSetBean.setApparelPackagingAttributeBean(materialObject, materialBean);
			materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
			materialConstantMethod.setThicknessAndDimension(materialObject, materialBean);
			
			xmlType = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_TYPE );
			if( xmlType != null && FormatHelper.hasContent(xmlType)){
				materialBean.setType(xmlType);
			}else{
				materialBean.setType("");
			}
			
			xmlFinish = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_FINISH );
			if( xmlFinish != null && FormatHelper.hasContent(xmlFinish)){
				materialBean.setFinish(xmlFinish);
			}else{
				materialBean.setFinish("");
			}
			
			break;
	    case Hangers:
	    	materialSetBean.setApparelPackagingAttributeBean(materialObject, materialBean);
	    	materialConstantMethod.setThicknessAndDimension(materialObject, materialBean);
	    	materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
	   		materialSettingBean.setTrimsSubAttributeBean(materialObject, materialBean); 	
	    	break;
			
		
		case Paper: // added on 29th august
			materialSetBean.setApparelPackagingAttributeBean(materialObject, materialBean);
			materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
			materialConstantMethod.setThicknessAndDimension(materialObject, materialBean);
			
			xmlType = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_TYPE );
			if( xmlType != null && FormatHelper.hasContent(xmlType)){
				materialBean.setType(xmlType);
			}else{
				materialBean.setType("");
			}
			
			xmlFinish = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_FINISH );
			if( xmlFinish != null && FormatHelper.hasContent(xmlFinish)){
				materialBean.setFinish(xmlFinish);
			}else{
				materialBean.setFinish("");
			}
			
			break;
	    
	    case ShippingStickers:
	    	materialSetBean.setApparelPackagingAttributeBean(materialObject, materialBean);
			materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
			break;
			
	    case SwiftTag:
	    	materialSetBean.setApparelPackagingAttributeBean(materialObject, materialBean);
	    	materialConstantMethod.setThicknessAndDimension(materialObject, materialBean);
	    	materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
	    	//xmlSize=(String)materialObject.getValue(FLEX_ATT_MATERIAL_SIZE);
			xmlSize = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_SIZE);
			if(xmlSize != null && FormatHelper.hasContent(xmlSize)){
				materialBean.setSize(xmlSize);
			}else{
				materialBean.setSize("");
			}
	    	break;
	    
	    case Cards_Bands_Jokers:
	    	materialSetBean.setApparelPackagingAttributeBean(materialObject, materialBean);
	    	materialConstantMethod.setThicknessAndDimension(materialObject, materialBean);
	    	materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
			xmlReferencenumber=(String)materialObject.getValue(FLEX_ATT_MATERIAL_REFERENCENUMBER);
			if(xmlReferencenumber != null && FormatHelper.hasContent(xmlReferencenumber)){
			   	materialBean.setReferencenumber(xmlReferencenumber);
			}else{
			   	materialBean.setReferencenumber("");
			}
			break;
			    
		case Carton:
			materialSetBean.setApparelPackagingAttributeBean(materialObject, materialBean);
			materialSettingBean.setApparelCartonAttributeBean(materialObject, materialBean);
	    	materialConstantMethod.setThicknessAndDimension(materialObject, materialBean);
	    	materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
			break;
		
		case Clips:
			materialSetBean.setApparelPackagingAttributeBean(materialObject, materialBean);
			materialConstantMethod.setThicknessAndDimension(materialObject, materialBean);
			materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
			
			
			xmlFinish = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_FINISH );
			if( xmlFinish != null && FormatHelper.hasContent(xmlFinish)){
				materialBean.setFinish(xmlFinish);
			}else{
				materialBean.setFinish("");
			}
			
			xmlType = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_TYPE );
			if( xmlType != null && FormatHelper.hasContent(xmlType)){
				materialBean.setType(xmlType);
			}else{
				materialBean.setType("");
			}
			
			break;
		case Polybag:
			if(Debug){LCSLog.debug("Start of PolyBag");}
			materialSetBean.setApparelPackagingAttributeBean(materialObject, materialBean);
	    	materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
			materialConstantMethod.setThicknessAndDimension(materialObject, materialBean);
			xmlWarningInstructions=(String)materialObject.getValue(FLEX_ATT_MATERIAL_WARNINGINSTRUCTIONS);
			if(xmlWarningInstructions != null && FormatHelper.hasContent(xmlWarningInstructions)){
				materialBean.setWarningInstructions(xmlWarningInstructions);
			}else{
				materialBean.setWarningInstructions("");
			}
			if(Debug){LCSLog.debug("End of PolyBag ");}
			break;
				
		case Adjuster:	
			materialSettingBean.setTrimsSubAttributeBean(materialObject, materialBean);
			//xmlContent=(String)materialObject.getValue(FLEX_ATT_MATERIAL_TRIMSCONTENT);
			//materialConstantMethod.setContentValue(materialObject, materialBean);
			materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
			materialConstantMethod.setSubTypeValue(materialObject, materialBean);
			materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
			break;

		case Button:
				//xmlSize=(String)materialObject.getValue(FLEX_ATT_MATERIAL_BUTTONSIZE);
				xmlSize = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_BUTTONSIZE);
				if(xmlSize != null && FormatHelper.hasContent(xmlSize)){
					materialBean.setSize(xmlSize);
				}else{
					materialBean.setSize("");
				}
			   xmlNoOfholes=(String)materialObject.getValue(FLEX_ATT_MATERIAL_NOOFHOLES);
			   if(xmlNoOfholes != null && FormatHelper.hasContent(xmlNoOfholes)){
					materialBean.setNoofholes(xmlNoOfholes);
				}
				else{
					materialBean.setNoofholes("");
				}
			   materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
			   break;
		
		case Packaging:
			materialSetBean.setApparelPackagingAttributeBean(materialObject, materialBean);
			break;
			
		case Stopper:
			materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
			break;
		case Hook_Eye_Bar:
			materialConstantMethod.setContentValueWithSAP(materialObject, materialBean); // added on 03-aug
			
			
			xmlLines = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_LINES);
			if(xmlLines != null && FormatHelper.hasContent(xmlLines)){
				materialBean.setLines(xmlLines);
			}else{
				materialBean.setLines("");
			} 
			
			xmlPosition = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_POSITION);
			if(xmlPosition != null && FormatHelper.hasContent(xmlPosition)){
				materialBean.setPositions(xmlPosition);
			}else{
				materialBean.setPositions("");
			} 
			materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
			break;
			
		case Snap_PressStud:
			xmlSize = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_SIZE);
			if(xmlSize != null && FormatHelper.hasContent(xmlSize)){
				materialBean.setSize(xmlSize);
			}else{
				materialBean.setSize("");
			}
			materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
		break;
		case Toggle:
			materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
			break;
		case Velcro:
			materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
			break;
		case Eyelet:
			//materialSettingBean.setTrimsSubAttributeBean(materialObject, materialBean);
			xmlSize = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_SIZE);
			if(xmlSize != null && FormatHelper.hasContent(xmlSize)){
				materialBean.setSize(xmlSize);
			}else{
				materialBean.setSize("");
			}
			
			materialConstantMethod.setContentValueWithSAP(materialObject, materialBean); //sania 03-aug-- added for content single list attribute .
			materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
			break;
		
		case Thread:
			//materialSettingBean.setTrimsSubAttributeBean(materialObject, materialBean);
			xmlSize = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_SIZE);
					if(xmlSize != null && FormatHelper.hasContent(xmlSize)){
						materialBean.setSize(xmlSize);
					}else{
						materialBean.setSize("");
					}
			//materialConstantMethod.setContentValue(materialObject, materialBean);
			materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
			materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
			break;
			
		case Felt:
			materialSettingBean.setTrimsSubAttributeBean(materialObject, materialBean);
			materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);// Changed from setContentValue  to setContentValueWithSAP
			materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
			break;
		case Label:
				//materialSettingBean.setTrimsSubAttributeBean(materialObject, materialBean);
					xmlSize = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_SIZE);
					if(xmlSize != null && FormatHelper.hasContent(xmlSize)){
						materialBean.setSize(xmlSize);
					}else{
						materialBean.setSize("");
					}
				
				materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
				materialConstantMethod.setThicknessAndDimension(materialObject, materialBean);
				xmlConstruction=(String)materialObject.getValue(FLEX_ATT_MATERIAL_CONSTRUCTION);
				if(FormatHelper.hasContent(xmlConstruction)){
					materialBean.setConstruction(xmlConstruction);
				}else{
					materialBean.setConstruction("");
				}
				materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
				break;
			
		case CollarClips:
			materialConstantMethod.setThicknessAndDimension(materialObject, materialBean);
			materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
			break;
			
	    case Fill:
	    	materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
	    	break;
	    case Puller:
	    	materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
			break;
	    case Zipper:
			materialConstantMethod.setContentValueWithSAP(materialObject, materialBean); // added on 03-aug
			
			xmlSize=CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_SIZE);
			if(xmlSize != null && FormatHelper.hasContent(xmlSize)){
				materialBean.setSize(xmlSize);
			}else{
				materialBean.setSize("");
			}
			
			
		/*	xmlZipperLength=(String)materialObject.getValue(FLEX_ATT_MATERIAL_ZIPPER_LENGTH);
			if(xmlZipperLength != null && FormatHelper.hasContent(xmlZipperLength)){
				materialBean.setZipperLength(xmlZipperLength);
			}else{
				materialBean.setZipperLength("");
			} */
			
			materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
			
			break;
		
	    case Pads:
		
		     materialConstantMethod.setContentValueWithSAP(materialObject, materialBean); 
			
			//xmlThickness=(String)materialObject.getValue(FLEX_ATT_MATERIAL_THICKNESS); //whole code added on 03 aug 
			xmlThickness = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_THICKNESS);
			if( xmlThickness != null && FormatHelper.hasContent(xmlThickness)){
				materialBean.setThickness(xmlThickness);
			}else{
				materialBean.setThickness("");
			}
		//	 break;
			
			xmlGauge = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_GAUGE);
			if(xmlGauge != null && FormatHelper.hasContent(xmlGauge)){
				materialBean.setGauge(xmlGauge);
			}else{
				materialBean.setGauge("");
			}
			
			//xmlSize=(String)materialObject.getValue(FLEX_ATT_MATERIAL_SIZE);
			xmlSize = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_SIZE);
			if(xmlSize != null && FormatHelper.hasContent(xmlSize)){
				materialBean.setSize(xmlSize);
			}else{
				materialBean.setSize("");
			}
			
			xmlCharacteristic = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_CHARACTERISTIC );
			if( xmlCharacteristic != null && FormatHelper.hasContent(xmlCharacteristic)){
				materialBean.setCharacteristic(xmlCharacteristic);
			}else{
				materialBean.setCharacteristic("");
			}
			
			xmlBase=(String)materialObject.getValue(FLEX_ATT_MATERIAL_BASE);
			if(xmlBase != null){
			if(FormatHelper.hasContent(xmlBase)){
				materialBean.setBase(xmlBase);
			}
			}else{
			materialBean.setBase("");
			}
			
			materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
			
			break; 
			
			
			//Start  Code added for the New attribute called size 4-Dec-2013- Kiran 
	    case Buckle:
	    	materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
			xmlBuckleSize=(String)materialObject.getValue(FLEX_ATT_MATERIAL_BUCKLE_SIZE);
			if(xmlBuckleSize != null && FormatHelper.hasContent(xmlBuckleSize)){
				materialBean.setSize(xmlBuckleSize);
			}else{
				materialBean.setSize("");
			}
			materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
			break;
			//end  Code added for the New attribute called size 4-Dec-2013 - Kiran 
	   //Code modification start on date 02-10-2013 'Kiran Malali  
	   // case Tape:
	   // case Ribbon:
	   //case HangerLoop:
	    case Guipure:
	    	materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
			
			xmlWidth=(String)materialObject.getValue(FLEX_ATT_MATERIAL_GUIPUREWIDTH);
			if(xmlWidth != null && FormatHelper.hasContent(xmlWidth)){
				materialBean.setWidth(xmlWidth);
			}else{
				materialBean.setWidth("");
			}
			
			xmlElongation=(String)materialObject.getValue(FLEX_ATT_MATERIAL_ELONGATION);
			if(xmlElongation != null && FormatHelper.hasContent(xmlElongation)){
				materialBean.setElongation(xmlElongation);
			}else{
				materialBean.setElongation("");
			}		
			
			materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
			
	    	break;
        
		case Tape:
		materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
		materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
		break;
		case HangerLoop:

			materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
			xmlWidth=(String)materialObject.getValue("cvWidth");
			if(xmlWidth != null && FormatHelper.hasContent(xmlWidth)){
				materialBean.setWidth(xmlWidth);
			}else{
				materialBean.setWidth("");
			}
			
			materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
			
			break;

		case Ribbon:
			materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
			xmlWidth=(String)materialObject.getValue("cvLaceWidth");
			if(xmlWidth != null && FormatHelper.hasContent(xmlWidth)){
				materialBean.setWidth(xmlWidth);
			}else{
				materialBean.setWidth("");
			}
			
			xmlConsumption=(String)materialObject.getValue(FLEX_ATT_MATERIAL_CONSUMPTION);
			if(xmlConsumption != null && FormatHelper.hasContent(xmlConsumption)){
				materialBean.setConsumption(xmlConsumption);
			}else{
				materialBean.setConsumption("");
			}
			
			materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
			
			break;
		 //Code modification end on date 02-10-2013 'Kiran Malali  


	    case DrawCord:
	    	materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
			xmlDiameter=(String)materialObject.getValue("cvDiameter");
			if(FormatHelper.hasContent(xmlDiameter)){
				materialBean.setDiameter(xmlDiameter);
			}else{
				materialBean.setDiameter("");
			}
			/*
			-->The below code is commented out by as per requirement - It should not travel to SAP side on prod so commented out in both prod and test
			xmlElongation=(String)materialObject.getValue(FLEX_ATT_MATERIAL_DRAWELONGATION);
			if(FormatHelper.hasContent(xmlElongation)){
				materialBean.setElongation(xmlElongation);
			}else{
				materialBean.setElongation("");
			}
			-->The above code is commented out by as per requirement - It should not travel to SAP side on prod so commented out in both prod and test
			*/
			
			//xmlEndtype = CrystalFetchSAPCode.fetchSAPCode(materialObject, FLEX_ATT_MATERIAL_ENDTYPE );
			/*xmlEndtype=(String)materialObject.getValue(FLEX_ATT_MATERIAL_ENDTYPE);
			if(xmlEndtype != null && FormatHelper.hasContent(xmlEndtype)){
				materialBean.setEndtype(replaceSpecialCharactersInString(xmlEndtype));
			}else{
				materialBean.setEndtype("");
			}
			*/
			
			materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
			
			break;
			
	    case Elastic:
	    	//System.out.println("------In Elastic condition---->");
	    	materialConstantMethod.setElasticContentValueWithSAP(materialObject, materialBean);
			xmlElongation=(String)materialObject.getValue(FLEX_ATT_MATERIAL_ELONGATION);
			if(FormatHelper.hasContent(xmlElongation)){
				materialBean.setElongation(xmlElongation);
			}else{
				materialBean.setElongation("");
			}
			xmlWidth=(String)materialObject.getValue(FLEX_ATT_MATERIAL_WIDTH);
			if(xmlWidth != null && FormatHelper.hasContent(xmlWidth)){
				materialBean.setWidth(xmlWidth);
			}else{
				materialBean.setWidth("");
			}
			
			xmlBase=(String)materialObject.getValue(FLEX_ATT_MATERIAL_BASE);
			if(xmlBase != null){
			if(FormatHelper.hasContent(xmlBase)){
				materialBean.setBase(xmlBase);
			}
			}else{
			materialBean.setBase("");
			}
			
			materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
			
			break;
	    case Rivet_Stud:
	    	materialSettingBean.setTrimsSubAttributeBean(materialObject, materialBean);
	    	xmlSubType = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_RIVETSUBTYPE);
			if(xmlSubType != null && FormatHelper.hasContent(xmlSubType)){
				materialBean.setSubtype(xmlSubType);
			}else{
				materialBean.setSubtype("");
			}
			
			materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
			
			break;
		
			
			//Start  Code added for the New attribute called size 4-Dec-2013- Kiran 
	    case Wire:
	    	materialConstantMethod.setContentValueWithSAP(materialObject, materialBean);
	    	materialConstantMethod.setSubTypeValueWithSAP(materialObject, materialBean);
			xmlWireSize=(String)materialObject.getValue(FLEX_ATT_MATERIAL_WIRE_SIZE);
			//xmlWireSize = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_WIRE_SIZE);
			if(xmlWireSize != null && FormatHelper.hasContent(xmlWireSize)){
				materialBean.setSize(xmlWireSize);
			}else{
				materialBean.setSize("");
			}
			
			materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
			
	    	break;
		
		//End  Code added for the New attribute called size 4-Dec-2013- Kiran 
	    case Interlining:
		
			xmlSize =(String)materialObject.getValue(FLEX_ATT_MATERIAL_SIZE);
			if(xmlSize != null && FormatHelper.hasContent(xmlSize)){
				materialBean.setSize(xmlSize);
			}else{
				materialBean.setSize("");
			}
			
			xmlSubType = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_LININGSUBTYPE);
			if(xmlSubType != null){
				if(FormatHelper.hasContent(xmlSubType)){
				materialBean.setSubtype(xmlSubType);
				}
			}else{
				materialBean.setSubtype("");
			}
			
			materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
			
			break;
		
	    case Lining:
	    	//materialConstantMethod.setSubTypeValueWithSAP(materialObject, materialBean);
	    	xmlSubType = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_LININGSUBTYPE);
			if(xmlSubType != null){
				if(FormatHelper.hasContent(xmlSubType)){
				materialBean.setSubtype(xmlSubType);
				}
			}else{
				materialBean.setSubtype("");
			}
			
			xmlWeightUOM = CrystalFetchSAPCode.fetchSAPCode(materialObject,FLEX_ATT_MATERIAL_WEIGHTUOM);
			if(xmlWeightUOM != null && FormatHelper.hasContent(xmlWeightUOM)){
		    	materialBean.setWeightUOM(xmlWeightUOM);
		    }else{
		    	materialBean.setWeightUOM("");
		    }
			
			materialSetBean.setTrimsAttributeBean(materialObject, materialBean);
			
		    break;
		
		case Supplier:
			break;
		
		case Yarns:
			materialSetBean.setApparelYarnsAttributeBean(materialObject, materialBean, conditionMatch);
			materialSettingBean.setApparelYarnsAttributeBean(materialObject, materialBean);
			break;
	
		default:
			break;
		}
		}
		else {
			//System.out.println("<---In Apparel\\\\Fabric\\\\Textile Trims Condition--->");
		materialSetBean.setApparelFabricAttributeBean(materialObject, materialBean, conditionMatch);
		}
		if(Debug){LCSLog.debug("#### End of Set Data to Bean Method in CrystalMaterialSuppOutboundProcessor Class ####");}
	  	return materialBean;
	}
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
}