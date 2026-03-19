package com.crystal.wc.interfaces.outbound.webservices.PLMmateriaColorS4;

import wt.fc.WTObject;
import wt.util.WTException;
import wt.util.WTPropertyVetoException;
import wt.part.WTPartMaster;

import com.lcs.wc.color.LCSColor;
import com.lcs.wc.material.LCSMaterialColor;
import com.lcs.wc.material.LCSMaterial;
import com.lcs.wc.material.LCSMaterialSupplier;
import com.lcs.wc.material.LCSMaterialSupplierMaster;
import com.lcs.wc.flextype.FlexType;
import com.lcs.wc.flextype.FlexTypeCache;
import com.lcs.wc.foundation.LCSLifecycleManaged;
import com.lcs.wc.foundation.LCSLifecycleManagedHelper;
import com.lcs.wc.foundation.LCSLogic;
import com.lcs.wc.util.FormatHelper;
import com.lcs.wc.util.LCSLog;
import com.lcs.wc.util.LCSProperties;
import com.lcs.wc.util.VersionHelper;
import com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4.*;

/**
* CrystalMaterialColorOutboundSSP.java
* @Description: 
* This class will trigger on post create and post update persist event
* and it will create business object based on create event and update event
* within Business object FlexTypes.
* @Draft  author     				      Date 
* 1.0  Jeyaganeshan.R@itcinfotech.com     31-July-2013 
*/
public class CrystalMaterialColorOutboundSSP {
	private static String materialStatusProp="" ;
	private static String sendToSAP="" ;
	private static String materialColorBOFlexpath="";
	private static String colorStatus="";
	private static String pending="";
	private static String active="";
	private static String saptrue="";
	private static String status="";
	private static String flexType="";
	private static String action="";
	private static String objectID="";
	private static String objectName="";
	private static String approvedStatus="";
	static{		
		try {
			materialStatusProp=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.materialStatus").trim();
			sendToSAP=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.sendToSAP").trim();
			colorStatus = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.colorStatus").trim();
			pending = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.pending").trim().toLowerCase();
			active = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.active").trim();
			materialColorBOFlexpath = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.materialColorBOFlexpath").trim();
			saptrue= LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.saptrue").trim();
			approvedStatus = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.allowedStatus").trim();
			status = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.status").trim();
			flexType = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.flexType").trim();
			action = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.action").trim();
			objectID = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.objectID").trim();
			objectName = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.objectName").trim();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	/**@ Description
	 * This method creates business object based on create event
	 * @param wtObject
	 * @throws WTException
	 */
	public static void createMaterialColorOutboundEvent(WTObject obj) throws WTException{
		
		LCSLog.debug("###Start createMaterialColorOutboundEvent method###");
		
		if(obj instanceof LCSMaterialColor){
			
			//Variable declaration part
			LCSMaterialColor materialColorObj=null;
			materialColorObj = (LCSMaterialColor)obj;

			LCSColor colorObj = materialColorObj.getColor();
			WTPartMaster materialMaster=materialColorObj.getMaterialMaster();
		    LCSMaterial materialObj = (LCSMaterial)VersionHelper.latestIterationOf(materialMaster);
		    
		    LCSMaterialSupplierMaster materialSupplierMaster=materialColorObj.getMaterialSupplierMaster();
		    LCSMaterialSupplier materialSupplierObj = (LCSMaterialSupplier)VersionHelper.latestIterationOf(materialSupplierMaster);
		    String materialStatus = (String)materialObj.getValue(materialStatusProp);
		    String strColorStatus=(String)colorObj.getValue(colorStatus);
			//Check object null condition
			if((colorObj!= null)&&(materialObj!=null)&&(materialSupplierObj!=null)){
						
				if(checkStatusForTrue(materialStatus) == true && strColorStatus.equalsIgnoreCase(active)){
					
			//For Creating PO Business object with Active color status, SendToSap set to True and material status either in active or in development  
				try{
					FlexType materialFlextype = materialObj.getFlexType();
					String materialTypeFullName = materialFlextype.getFullName();
					//Calling Method CreateCrystalPIOutboundBO() 
					if(!materialTypeFullName.contains("Apparel\\Fabric")) {									
					System.out.println("Its not a  Fabric material color!!!--------");	
					createCrystalPIMaterialColorOutboundBO("create",materialColorObj);
					}
				}
				catch(Exception e){
					e.printStackTrace();
				}
			}
			}
		}
		LCSLog.debug("###End createMaterialColorOutboundEvent method ###");
	}
	
	private static boolean checkStatusForTrue(String string) {
		// TODO Auto-generated method stub
		boolean booleanReturn = false;
		String[] temp = approvedStatus.split(",");
		for(String a : temp){
			if(string.equalsIgnoreCase(a.trim())){
				booleanReturn = true;
			}
		}
		return booleanReturn;
	}
	
	/**
	 * This method creates the business object for an update event.
	 * Based on the attributes color status, material status & Send To SAP the plugin will trigger and create the business
	 * object with action Id update. 
	 * @param wtObject
	 * @throws WTException
	 */
	public static void updateMaterialColorOutboundEvent(WTObject wtObject) throws WTException{
		
		if(wtObject instanceof LCSMaterialColor){
			
			//Variable declaration part
			LCSMaterialColor materialColorObj=null;
			materialColorObj = (LCSMaterialColor)wtObject;

			LCSColor colorObj = materialColorObj.getColor();
			WTPartMaster materialMaster=materialColorObj.getMaterialMaster();
		    LCSMaterial materialObj = (LCSMaterial)VersionHelper.latestIterationOf(materialMaster);
		    LCSMaterialSupplierMaster materialSupplierMaster=materialColorObj.getMaterialSupplierMaster();
		    LCSMaterialSupplier materialSupplierObj = (LCSMaterialSupplier)VersionHelper.latestIterationOf(materialSupplierMaster);
	
			String strColorStatus="";
			String strMaterialStatus="";
			String strSendToSap="";

			//Check object null condition
			if((colorObj!= null)&&(materialObj!=null)){
				strColorStatus=(String)colorObj.getValue(colorStatus);
				strMaterialStatus=(String)materialObj.getValue(materialStatusProp);
				strSendToSap=(String)materialSupplierObj.getValue(sendToSAP);
			
				if(strColorStatus != null && strMaterialStatus != null && strSendToSap != null){
					//For Creating PI Business object with Active color status, SendToSap set to True and material status either in active or in development  
					if(strColorStatus.equalsIgnoreCase(active) && strSendToSap.equalsIgnoreCase(saptrue) && checkStatusForTrue(strMaterialStatus) ==  true){
						try{
							//Calling Method CreateCrystalPIOutboundBO()
							
							//if("Apparel\\Fabric\\Woven".equalsIgnoreCase(materialObj.getFlexType().getFullNameDisplay()) || 
							//"Apparel\\Fabric\\Knit".equalsIgnoreCase(materialObj.getFlexType().getFullNameDisplay())) {
							
							FlexType materialFlextype = materialObj.getFlexType();
							String materialTypeFullName = materialFlextype.getFullName();
							if(!materialTypeFullName.contains("Apparel\\Fabric")) {									
								
							//	CrystalMaterialUpdateOutboundSSP.createCrystalUpdatePIMaterialOutboundBO("update",materialSupplierObj,pending);
							
								createCrystalPIMaterialColorOutboundBO("update",materialColorObj);
							}
							
								
							}
							catch(Exception e){
								e.printStackTrace();
							}
					}
				}
			}
		}
		LCSLog.debug("###End updateColorOutboundEvent method ###");
	}
	/**
	 * @Description
	 * This method creates Business object.
	 * @param action
	 * @param materialColorObject
	 * @throws WTException 
	 * @throws WTPropertyVetoException 
	 */
	public static void createCrystalPIMaterialColorOutboundBO(String receivedAction,LCSMaterialColor materialColorObject) throws WTException, WTPropertyVetoException{
		
		LCSLog.debug("###Start createCrystalPIMaterialColorOutboundBO method ###");
		
		LCSLifecycleManaged piMaterialColorBO = LCSLifecycleManaged.newLCSLifecycleManaged();
		
		if(materialColorObject !=null){
			FlexType materialColorFlexType= materialColorObject.getFlexType();
			String strMaterialColorFlexType= materialColorFlexType.getFullNameDisplay();

			//Getting the Object Id
			String strNumericObjectId = FormatHelper.getNumericObjectIdFromObject(materialColorObject);
			Integer objectId = Integer.parseInt(strNumericObjectId);
			
			String strName=materialColorObject.getIdentity();
			
			FlexType boPIType=FlexTypeCache.getFlexTypeFromPath(materialColorBOFlexpath);
			piMaterialColorBO.setFlexType(boPIType);
			piMaterialColorBO.setValue(action,receivedAction);
			piMaterialColorBO.setValue(objectID,objectId);
			piMaterialColorBO.setValue(status,pending);
			piMaterialColorBO.setValue(flexType,strMaterialColorFlexType);
			piMaterialColorBO.setValue(objectName,strName);
			piMaterialColorBO = LCSLifecycleManagedHelper.service.saveLifecycleManaged(piMaterialColorBO);
			LCSLogic.persist(piMaterialColorBO, true);//persist the Business Object
		}
		LCSLog.debug("###End createCrystalPIMaterialColorOutboundBO method ###");
	}
}