package com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4;

import java.util.Iterator;
import java.util.Vector;

import com.lcs.wc.db.FlexObject;
import com.lcs.wc.flextype.FlexType;
import com.lcs.wc.flextype.FlexTypeCache;
import com.lcs.wc.foundation.LCSLifecycleManaged;
import com.lcs.wc.foundation.LCSLifecycleManagedHelper;
import com.lcs.wc.foundation.LCSLogic;
import com.lcs.wc.foundation.LCSQuery;
import com.lcs.wc.material.LCSMaterial;
import com.lcs.wc.material.LCSMaterialSupplier;
import com.lcs.wc.material.LCSMaterialSupplierQuery;
import com.lcs.wc.util.FormatHelper;
import com.lcs.wc.util.LCSLog;
import com.lcs.wc.util.LCSProperties;
import com.lcs.wc.util.VersionHelper;

import wt.enterprise.RevisionControlled;
import wt.fc.WTObject;
import wt.part.WTPartMaster;
import wt.util.WTException;
import wt.util.WTPropertyVetoException;

public class CrystalMaterialUpdateOutboundSSP {
	
	private static String materialBOFlexpath="";
	private static String strStatus="";
	private static String materialStat = "";
	private static String hasStatus = "";
	private static String boname="";
	private static String status="";
	private static String flexType="";
	private static String objectName="";
	private static String branchID="";
	private static String objectID="";
	private static String eventType="";
	private static boolean Debug;
	static
	{
		materialBOFlexpath = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.BOFlextype");
		strStatus = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.pending");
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
		//development = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.development").trim();
	}
	
	/**@ Description
	 * This method will push the data to Pi based on the attribute status values
	 * and create the Business object for the Create event. 
	 * @param wtObject
	 * @throws WTException
	 */
	
	public static void updateMaterialOutboundEvent(WTObject obj) throws WTException{		
		if(Debug){LCSLog.debug("###Start updateMaterial OutboundEvent method ###");}
		//System.out.println("inside material update outbound ssp.........");
		
		//to make the below case work, just comment in the line number 16 in crystal.plugins.properties - 
		//#com.lcs.wc.foundation.LCSPluginManager.eventPlugin.2005=targetClass|com.lcs.wc.material.LCSMaterial^targetType|ALL^pluginClass|com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4.CrystalMaterialUpdateOutboundSSP^pluginMethod|updateMaterialOutboundEvent^event|POST_UPDATE_PERSIST^priority|1
		//THE BELOW CODE IS FOR SENDING THE MATERIAL DURING THE UPDATE OF THE MATERIAL ONLY
		
		if(obj instanceof LCSMaterial){
			LCSMaterial materialObj = (LCSMaterial)obj;			
			if(materialObj!= null){
				Vector<?> returnNoOfSuppObject = LCSMaterialSupplierQuery.findMaterialSuppliers(materialObj).getResults();
				Iterator<?> itr =returnNoOfSuppObject.iterator();
				String materialStatus = (String)materialObj.getValue(materialStat);
				while(itr.hasNext())
				{
					FlexObject obj1 = (FlexObject)itr.next();
					String flexBoObjectId ="VR:com.lcs.wc.material.LCSMaterialSupplier:"+obj1.getData("LCSMaterialSupplier.branchIditerationInfo");
					LCSMaterialSupplier flexObjectName = (LCSMaterialSupplier)LCSQuery.findObjectById(flexBoObjectId);
					//System.out.println("flexObjectName : " + flexObjectName);
					if(checkStatusForTrue(materialStatus) == true){
						try
						{
							
							//Calling Method CreateCrystalPIOutboundBO() && For Creating PI Business object with Pending State
							FlexType materialFlextype = materialObj.getFlexType();
							String materialTypeFullName = materialFlextype.getFullName();
							
							
							//Calling Method CreateCrystalPIOutboundBO()
							if(!materialTypeFullName.contains("Apparel\\Fabric")) {	
							createCrystalUpdatePIMaterialOutboundBO("update",flexObjectName,strStatus);
							}
						}
						catch(Exception e)
						{
							e.printStackTrace();
						}
					}
					}
				}
			}
		
		//Case if object is of material supplier i.e. - sending the material [!Fabrics] to SAP side when MaterialSupplier is updated.
		if(obj instanceof LCSMaterialSupplier){
			LCSMaterialSupplier supplier = (LCSMaterialSupplier) obj;
			//System.out.println("obj is of Material Supplier =====> " + supplier.getName());
			LCSMaterial material = (LCSMaterial) VersionHelper.latestIterationOf(supplier.getMaterialMaster());
			//System.out.println("material ==> "+ material.getName());
			String materialStatus = (String)material.getValue(materialStat);
			
			if(checkStatusForTrue(materialStatus) == true){
				try
				{					
					//Calling Method CreateCrystalPIOutboundBO() && For Creating PI Business object with Pending State
					FlexType materialFlextype = material.getFlexType();
					String materialTypeFullName = materialFlextype.getFullName();
					//System.out.println("materialTypeFullName==> " + materialTypeFullName);
					
					
					//Calling Method CreateCrystalPIOutboundBO()
					if(!materialTypeFullName.contains("Apparel\\Fabric")) {			
					createCrystalUpdatePIMaterialOutboundBO("update",supplier,strStatus);
					}
				}
				catch(Exception e)
				{
					e.printStackTrace();
				}
			}
		}
		
		if(Debug){LCSLog.debug("###End updateMaterial OutboundEvent method ###");}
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
public static void createCrystalUpdatePIMaterialOutboundBO(String actionReceived,LCSMaterialSupplier materialObject,String statusReceived) throws WTException, WTPropertyVetoException{
		
	if(Debug){LCSLog.debug("###Start Material createCrystalPIMaterialOutboundBO method ###");}
		
		LCSLifecycleManaged piMaterialBO = LCSLifecycleManaged.newLCSLifecycleManaged();
		
		if(materialObject !=null){
			
			//Getting the Object Id
			String strObjectId = FormatHelper.getNumericObjectIdFromObject(materialObject);
			Integer objectId = Integer.parseInt(strObjectId);
			String branchId = FormatHelper.getNumericVersionIdFromObject((RevisionControlled)materialObject);
			int branchIdInt = Integer.parseInt(branchId);
			String flexObjectName = materialObject.getName();
			FlexType flexObjectType = materialObject.getFlexType();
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
		if(Debug){LCSLog.debug("###End material createCrystalPIMaterialOutboundBO method ###");}
	}
}