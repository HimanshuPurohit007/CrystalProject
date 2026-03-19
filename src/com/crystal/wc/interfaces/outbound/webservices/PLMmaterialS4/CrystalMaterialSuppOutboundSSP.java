package com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4;

import java.util.Iterator;
import java.util.Vector;

import com.lcs.wc.color.LCSColor;
import com.lcs.wc.color.LCSColorQuery;
import com.lcs.wc.db.FlexObject;
import com.lcs.wc.flextype.FlexType;
import com.lcs.wc.flextype.FlexTypeCache;
import com.lcs.wc.foundation.LCSLifecycleManaged;
import com.lcs.wc.foundation.LCSLifecycleManagedHelper;
import com.lcs.wc.foundation.LCSLogic;
import com.lcs.wc.material.LCSMaterial;
import com.lcs.wc.material.LCSMaterialColor;
import com.lcs.wc.material.LCSMaterialColorQuery;
import com.lcs.wc.material.LCSMaterialSupplier;
import com.lcs.wc.material.LCSMaterialSupplierMaster;
import com.lcs.wc.material.LCSMaterialSupplierQuery;
import com.lcs.wc.supplier.LCSSupplier;
import com.lcs.wc.supplier.LCSSupplierMaster;
import com.lcs.wc.util.FormatHelper;
import com.lcs.wc.util.LCSLog;
import com.lcs.wc.util.LCSProperties;
import com.lcs.wc.util.VersionHelper;

import wt.enterprise.RevisionControlled;
import wt.fc.WTObject;
import wt.part.WTPartMaster;
import wt.util.WTException;
import wt.util.WTPropertyVetoException;
import wt.vc.Mastered;
/**
 *CrystalMaterialOutboundSSP.java
 *@Description: 
 *This class will triggers on post create and post update persist event
 *and It will create business object based on Create event and update event
 *within Business object FlexTypes.
 *@Draft  author     				 Date 
 * 1.0  Gangadhar.Junjappa@itcinfotech.com 22-July-2013 
 */

public class CrystalMaterialSuppOutboundSSP {

	/**@ Description
	 * This method will push the data to Pi based on the attribute status values
	 * and create the Business object for the Create event. 
	 * @param wtObject
	 * @throws WTException
	 */
	private static String strStatus="";
	private static String sendToSAP = "";
	private static String materialStat = "";
	private static String hasStatus = "";
	private static String materialBOFlexpath="";
	private static String boname="";
	private static String status="";
	private static String flexType="";
	private static String objectName="";
	private static String branchID="";
	private static String objectID="";
	private static String eventType="";
	private static boolean Debug;
	private static String materialColorBOFlexpath="";
	private static String pending="";
	private static String action="";
	static
	{
		materialBOFlexpath = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.BOFlextype").trim();
		strStatus = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.pending").trim();
		sendToSAP = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.sendToSAP").trim();
		materialStat = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.materialStatusValue").trim();
		hasStatus = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.allowedStatus").trim();
		boname = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.boname").trim();
		status = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.status").trim();
		flexType = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.flexType").trim();
		objectName = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.objectName").trim();
		branchID = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.branchID").trim();
		objectID = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.objectID").trim();
		eventType = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.eventType").trim();
		Debug = LCSProperties.getBoolean("com.crystal.wc.interfaces.outbound.webservices.material.debug");
		materialColorBOFlexpath = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.materialColorBOFlexpath").trim();
		pending = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.pending").trim().toLowerCase();
		action = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.action").trim();
	}
	
	public static void createMaterialSuppOutboundEvent(WTObject wtObject) throws WTException
	{
		if(Debug){LCSLog.debug("###Start createMaterialSuppOutboundEvent method###");}
		
		if(wtObject instanceof LCSMaterialSupplier){
			LCSMaterialSupplier materialSuppObj=null;
			materialSuppObj = (LCSMaterialSupplier)wtObject;
			LCSMaterial materialObject = (LCSMaterial)VersionHelper.latestIterationOf(materialSuppObj.getMaterialMaster());
			String materialStatus = (String)materialObject.getValue(materialStat);
			//Check material object null condition
			if(materialSuppObj!= null){
				//Check for the material Supplier condition through placeholder
				if(!materialSuppObj.isPlaceholder() && checkStatusForTrue(materialStatus) == true){
					try{
						//Calling Method CreateCrystalPIMaterialOutboundBO() For Creating PI Business object with Pending State
						createCrystalPIMaterialSuppOutboundBO("create",materialSuppObj,strStatus);
					}
					catch(Exception e){
						e.printStackTrace();
					}	
				}
			}		
		}
		if(Debug){LCSLog.debug("###End createMaterialSuppOutboundEvent method ###");}
	}

	
	public static LCSMaterial latestIterationOf(WTPartMaster msmMaster) throws WTException{
		return (LCSMaterial)VersionHelper.latestIterationOf( (Mastered)msmMaster);		
	}	
	
	public static void updateMaterialSuppOutboundEvent(WTObject obj) throws WTException, WTPropertyVetoException{		
		if(Debug){LCSLog.debug("###Start updateMaterialSuppOutboundEvent method ###");}
		LCSMaterialSupplier materialSuppObj = (LCSMaterialSupplier)obj;
		
		//hp
		LCSMaterialSupplierMaster material_supplier_master = (LCSMaterialSupplierMaster) materialSuppObj.getMaster();
		
		WTPartMaster msmMaster = material_supplier_master.getMaterialMaster();
		
		LCSMaterialColorQuery matColQuery = new LCSMaterialColorQuery();
		LCSSupplierMaster suppMaster = materialSuppObj.getSupplierMaster();
		//System.out.println("SUPPLIER MASTER ==> " + suppMaster.getSupplierName());
		
		LCSSupplier supplier = (LCSSupplier) VersionHelper.latestIterationOf(suppMaster);
		LCSMaterial material = latestIterationOf(msmMaster); 
		FlexType materialFlextype = material.getFlexType();
		String materialType = materialFlextype.getFullNameDisplay();	
		
		Vector matColRes = matColQuery.findMaterialColorData(material, supplier).getResults();
		//System.out.println("HERERE-26 Sept-->>>" + matColQuery.findMaterialColorData(material, supplier).getQueryStatement());
		
		//System.out.println("<===========VECTOR CONTENTS==========>");
		
		String tempSendToSAP = (String)materialSuppObj.getValue(sendToSAP);
		LCSMaterial materialObject = (LCSMaterial)VersionHelper.latestIterationOf(materialSuppObj.getMaterialMaster());
		String materialStatus = (String)materialObject.getValue(materialStat);	
	
		//Check the wtobject is lcsmaterialsupplier instance
		if(obj instanceof LCSMaterialSupplier){		
			//check if the material supplier object is null
			if(tempSendToSAP != null){
				
				if(materialSuppObj!= null && tempSendToSAP.equalsIgnoreCase("true") && matColRes.size()>0){
					try{
						
							Iterator colItr = matColRes.iterator();
							int i=1;
							
							//Requirement => If the material object is of Fabric type then only send the material-color in outbound otherwise dont send it
														
							if (materialType.contains("Apparel\\Fabric")) {
								
								//System.out.println("***-------------START PI OUTBOUND BO TASK-------------***");
								//Calling Method CreateCrystalPIOutboundBO() && For Creating PI Business object with Pending State
								createCrystalPIMaterialSuppOutboundBO("update",materialSuppObj,strStatus);
								//System.out.println("***-------------END PI OUTBOUND BO TASK-------------***");
								
								while (colItr.hasNext()) {									
									
									FlexObject colFlexob = (FlexObject)colItr.next();
									String colLinkId = colFlexob.getString("LCSMATERIALCOLOR.IDA2A2");
									
									LCSMaterialColor materialColorObj = (LCSMaterialColor)LCSMaterialSupplierQuery.findObjectById("OR:com.lcs.wc.material.LCSMaterialColor:"+colLinkId);
										
									String name = colFlexob.getString("LCSCOLOR.COLORNAME");
									
									
										Object sendToSap = materialColorObj.getValue("cvSendToSap");
										//System.out.println("name : " + name +  " ::LCSMaterialColor - cvSendToSap  : " + sendToSap );
										
										//if Send to SAP of that particular color is Yes then only send the Material Color to SAP side
										if(sendToSap != null) {
											String sendToSAPColor = sendToSap.toString();
											if("true".equalsIgnoreCase(sendToSAPColor)) {
												//System.out.println(i + "=> Details :: Name = " +name.toString() + " :: Send To SAP Color = " + sendToSAPColor);
												
												createCrystalPIMaterialColorOutboundBO("update",materialColorObj);
												
												i++;
											}
										}
									
								}	
							}else {
								//System.out.println("MATERIAL IS OF : " + materialObject.getFlexType().getFullNameDisplay());
								//System.out.println("MATERIAL IS NOT OF FLEXTYPE Apparel\\Fabric thus not creating the material-color outbound BO.");
								
								//System.out.println("Requirement is --> Material Should go when Material Supplier is Updated--->");
								
								//giving that material supplier only which is updated
								CrystalMaterialUpdateOutboundSSP.updateMaterialOutboundEvent(materialSuppObj);
							}		
					}
					catch(Exception e){
						e.printStackTrace();
					}
				}
			}
		}
		
		
		
		if(Debug){LCSLog.debug("###End updateMaterialSuppOutboundEvent method ###");}
	}
	
	private static boolean checkStatusForTrue(String string) {
		// TODO Auto-generated method stub
		boolean booleanReturn = false;
		String[] temp = hasStatus.split(",");
		for(String a : temp){
			if(string.equalsIgnoreCase(a.trim())){
 				booleanReturn = true;
			}
		}
		return booleanReturn;
	}
	
	private static void createCrystalPIMaterialSuppOutboundBO(String actionReceived,LCSMaterialSupplier materialSuppObject,String statusReceived) throws WTException, WTPropertyVetoException{
		
		if(Debug){LCSLog.debug("###Start createCrystalPIMaterialSuppOutboundBO method ###");}
		
		LCSLifecycleManaged piMaterialBO = LCSLifecycleManaged.newLCSLifecycleManaged();
		
		if(materialSuppObject !=null){
			//Getting the Object Id
			materialSuppObject=(LCSMaterialSupplier) VersionHelper.latestIterationOf(materialSuppObject);
			String strObjectId = FormatHelper.getNumericObjectIdFromObject(materialSuppObject);
			Integer objectId = Integer.parseInt(strObjectId);
			String branchId = FormatHelper.getNumericVersionIdFromObject((RevisionControlled)materialSuppObject);//materialObject.getBranchIdentifier();
			int branchIdInt = Integer.parseInt(branchId);
			String flexObjectName = materialSuppObject.getName();
			FlexType flexObjectType = materialSuppObject.getFlexType();	
			FlexType boPIType=FlexTypeCache.getFlexTypeFromPath(materialBOFlexpath);
			piMaterialBO.setFlexType(boPIType);
			piMaterialBO.setValue(boname,flexObjectName);
			piMaterialBO.setValue(eventType,actionReceived);
			piMaterialBO.setValue(objectID,objectId);
			piMaterialBO.setValue(branchID,branchIdInt);
			piMaterialBO.setValue(objectName,flexObjectName);
			piMaterialBO.setValue(flexType,flexObjectType.getFullNameDisplay());
			piMaterialBO.setValue(status,statusReceived);
			
			piMaterialBO = LCSLifecycleManagedHelper.service.saveLifecycleManaged(piMaterialBO);
			
			LCSLogic.persist(piMaterialBO, true);//persist the Business Object
		}
		if(Debug){LCSLog.debug("###End createCrystalPIMaterialSuppOutboundBO method ###");}
	}
	
	/**
	 * @Description
	 * This method creates Business object.
	 * @param action
	 * @param materialColorObject
	 * @throws WTException 
	 * @throws WTPropertyVetoException 
	 */
	private static void createCrystalPIMaterialColorOutboundBO(String receivedAction,LCSMaterialColor materialColorObject) throws WTException, WTPropertyVetoException{
		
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