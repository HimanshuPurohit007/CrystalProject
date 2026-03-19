package com.crystal.wc.interfaces.outbound.webservices.PLMmateriaColorS4;

import java.rmi.RemoteException;
import java.util.Iterator;
import java.util.Vector;

import javax.xml.rpc.ServiceException;

import com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4.CrystalMaterialSuppOutboundProcessorPo;
import java.util.HashMap;
import com.lcs.wc.db.Criteria;
import com.lcs.wc.db.FlexObject;
import com.lcs.wc.db.PreparedQueryStatement;
import com.lcs.wc.db.QueryColumn;
import com.lcs.wc.db.SearchResults;
import com.lcs.wc.flextype.FlexType;
import com.lcs.wc.flextype.FlexTypeCache;
import com.lcs.wc.foundation.LCSLifecycleManaged;
import com.lcs.wc.foundation.LCSLifecycleManagedHelper;
import com.lcs.wc.foundation.LCSQuery;
import com.lcs.wc.material.LCSMaterial;
import com.lcs.wc.material.LCSMaterialColor;
import com.lcs.wc.material.LCSMaterialSupplier;
import com.lcs.wc.material.LCSMaterialSupplierMaster;
import com.lcs.wc.util.DownloadURLHelper;
import com.lcs.wc.util.LCSLog;
import com.lcs.wc.util.LCSProperties;
import com.lcs.wc.util.VersionHelper;
import java.text.DecimalFormat;
import wt.method.RemoteAccess;
import wt.method.RemoteMethodServer;
import wt.util.WTException;
import wt.util.WTPropertyVetoException;

/**
 * CrystalMaterialColorOutboundProcessorPO.java
 * This class will get the business objects related to Material Color and Push the data
 * to PO and update the Business object status attribute based on successful transaction
 * success and failure status.
 * @Draft  author     				       Date 
 * 1.0  Jeyaganeshan.R@itcinfotech.com     31-July-2013 
 */
public class CrystalMaterialColorOutboundProcessorPO implements RemoteAccess{

	private static String username="" ;
	private static String password="" ;
	private static String materialColorPerRequest="";
	private static String materialColorBOFlexpath="";
	private static String transactionID="";
	private static String action="";
	private static String objectID="";
	private static String status="";
	private static String success="";
	private static String fail="";
	private static String errorMessage="";
	private static String sendToSAP="";
	private static String trueConstant="";
	private static String falseConstant = "";
	private static String update="";
	private static String create="";

	private static String branchIDMaterial ="";
	private static String objectIDMaterial = "";
	private static String eventTypeMaterial="";
	private static Boolean DEBUG  = false;

	public static String materialBOFlexpath="";
	
	
	static{		
		try {
			username=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.PLMmateriaColorS4.username");
			if(username!=null){
				username = username.trim();
			}
			password=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.PLMmateriaColorS4.password");
			if(password!=null){
				password = password.trim();
			}
			action=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.action").trim();
			materialColorPerRequest = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.materialColorPerRequest").trim();
			materialColorBOFlexpath = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.materialColorBOFlexpath").trim();
			transactionID = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.transactionID").trim();
			objectID = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.objectID").trim();
			status = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.status").trim();
			success = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.success").trim();
			fail = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.fail").trim();
			errorMessage = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.errorMessage").trim();			
			sendToSAP = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.sendToSAP").trim();
			trueConstant = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.trueConstant").trim();
			falseConstant = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.falseConstant").trim();
			update = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.update").trim();
			create = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.materialColor.create").trim();
			materialBOFlexpath = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.BOFlextype").trim();
			eventTypeMaterial = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.eventType").trim();
			branchIDMaterial = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.branchID").trim();
			objectIDMaterial = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.objectID").trim();
			
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	/**
	 * This main method invokes the pending status business object
	 * and process the business object.
	 * @param args
	 */
	public static void main(String[] args) {
		
		if(DEBUG) LCSLog.debug("####Start of main Method call####");
		RemoteMethodServer remoteMethodServer=null;
		try {
			if(RemoteMethodServer.ServerFlag){
				setMaterialColorDataToPO();
			}
			else
			{
				remoteMethodServer = RemoteMethodServer.getDefault();
				remoteMethodServer.setUserName(username);
				remoteMethodServer.setPassword(password);
				remoteMethodServer.invoke("setMaterialColorDataToPO", "com.crystal.wc.interfaces.outbound.webservices.PLMmateriaColorS4.CrystalMaterialColorOutboundProcessorPO",null, null, null);
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		if(DEBUG) LCSLog.debug("####End of main Method call####");
	}
	/**
	 * This is the method were we can get the pending status Business objects
	 * and actual required fields so that by setting the Bean data and push it to PO
	 * by using stub.
	 * @throws WTException
	 * @throws WTPropertyVetoException
	 * @throws RemoteException
	 * @throws NumberFormatException
	 * @throws ParseException 
	 */
	public static void setMaterialColorDataToPO() throws WTException, WTPropertyVetoException{
		if(DEBUG) LCSLog.debug("####Start setMaterialColorDataToPO method ####");	
		FlexObject flexObject=null;
		String flexBoObjectId = "";
		LCSLifecycleManaged boObject=null;
		double transId=0.0;
		String EventType="";
		String error = null;
		String materialSuppObjectId;
		LCSMaterial materialObject;
		LCSMaterialSupplier materialSuppObject;
		Double transIdMaterial;
		
		HashMap transactionIdSAPmap = new HashMap<Object, Long>();
		
			 //get material transaction id from bussiness object - START
				
				String transactionIdSAP= "";
				CrystalMaterialSuppOutboundProcessorPo materialPoObject = new CrystalMaterialSuppOutboundProcessorPo();
				Vector <?> materialBoList  = materialPoObject.getBOCollection(materialBOFlexpath);
				Iterator<?> materialitr = materialBoList.iterator();
				while(materialitr.hasNext()){
					
					//System.out.println("INSIDE WHILE FOR boList iteration");
					flexObject=(FlexObject)materialitr.next();
					flexBoObjectId ="OR:com.lcs.wc.foundation.LCSLifecycleManaged:"+flexObject.getData("LCSLifecycleManaged.IDA2A2");
					//System.out.println("flexBoObjectId : "+ flexBoObjectId);
					boObject =(LCSLifecycleManaged)LCSQuery.findObjectById(flexBoObjectId);
					// -- Fetching the Transaction id and Action(Create or Update) --
					 transIdMaterial = (Double)boObject.getValue(transactionID);
					System.out.println("transId :"+ transIdMaterial);
					
					String action = (String)boObject.getValue(eventTypeMaterial);
					if(action.equalsIgnoreCase("Create"))
					{				
						materialSuppObjectId=Long.toString(Math.round((Double)boObject.getValue(branchIDMaterial)));
						materialSuppObject =(LCSMaterialSupplier) LCSQuery.findObjectById("VR:com.lcs.wc.material.LCSMaterialSupplier:"+materialSuppObjectId);	
					}
					else
					{				
						materialSuppObjectId=Long.toString(Math.round((Double)boObject.getValue(objectIDMaterial)));
						materialSuppObject =(LCSMaterialSupplier) LCSQuery.findObjectById("OR:com.lcs.wc.material.LCSMaterialSupplier:"+materialSuppObjectId);
					}
					transactionIdSAPmap.put(materialSuppObject, transIdMaterial);
					//System.out.println("Name of the material supplier-------->"+materialSuppObject.getName());
					
					}
				 //get material transaction id from bussiness object - END
			  
		
		
		
		
		
		
		//Number of request to send to po
		int noOfMaterialColorPerRequest=Integer.parseInt(materialColorPerRequest);
		//Get the Status with pending Business object List
		Vector <?> boList = getBOCollection(materialColorBOFlexpath);
		//Below we are initiating the bean
		PLMMaterialColorRow[] materialColorBeanArray=new PLMMaterialColorRow[noOfMaterialColorPerRequest];
		int count = 0;
		Iterator<?> itr=boList.iterator();
		
		//Getting the life cycle managed object for respective BO.
		while(itr.hasNext()){
			
			flexObject=(FlexObject)itr.next();
			flexBoObjectId ="OR:com.lcs.wc.foundation.LCSLifecycleManaged:"+flexObject.getData("LCSLifecycleManaged.IDA2A2");
			boObject =(LCSLifecycleManaged)LCSQuery.findObjectById(flexBoObjectId);
			
			// -- Fetching the Transaction id and Request id --
			transId = (Double)boObject.getValue(transactionID);
			Long transactionId = (long)transId;
			EventType = (String) boObject.getValue(action);
			//Get the material color objectId from the Business Object
		   String materialColorObjectId=Long.toString(Math.round((Double)boObject.getValue(objectID)));
		   //Using materialColorObjectId get the material color object 
		   LCSMaterialColor materialColorObject =(LCSMaterialColor) LCSQuery.findObjectById("OR:com.lcs.wc.material.LCSMaterialColor:"+materialColorObjectId);
		   
		   if(materialColorObject!=null){
			   //Getting materialsupplier instance from materialcolorobject via materialsupplier master.
			   LCSMaterialSupplierMaster materialSupplierMaster = (LCSMaterialSupplierMaster)materialColorObject.getMaterialSupplierMaster();
			   LCSMaterialSupplier materialSupplierObject = (LCSMaterialSupplier)VersionHelper.latestIterationOf(materialSupplierMaster);

			   //Creating material color instance of CrystalPLMMaterialColorBeanData.
			   CrystalPLMMaterialColorBeanData materialColorData=new CrystalPLMMaterialColorBeanData();
			   
			   //System.out.println("Name of the material materialSupplierObject 11111-------->"+materialSupplierObject.getName());
			  // LCSMaterial materialFromColor = (LCSMaterial) VersionHelper.latestIterationOf(materialColorObject.getMaterialMaster());
			   if (transactionIdSAPmap != null && !transactionIdSAPmap.isEmpty() && materialSupplierObject != null && transactionIdSAPmap.containsKey(materialSupplierObject)) {
					try {
						transIdMaterial = (Double) transactionIdSAPmap.get(materialSupplierObject);
						// System.out.println("Name of the material transIdMaterial
						// 11111-------->"+transIdMaterial);
						DecimalFormat df = new DecimalFormat("#");
						if (transIdMaterial != null) {
							transactionIdSAP = df.format(transIdMaterial);
						} else {
							// handle missing key case here if needed
							System.out.println("transIdMaterial is null for materialSupplierObject: " + materialSupplierObject.getName());
						}
			   
				   } catch (Exception e)
				   {
					   e.printStackTrace();//  transactionIdSAP = Double.toString(transIdMaterial; 
				   }
			  }
			   
			   //Calling method setDataToBean
			   PLMMaterialColorRow materialColorBean = materialColorData.setDataToBean(EventType,transactionId,materialColorObject,transactionIdSAP);
			   materialColorBeanArray[count]=materialColorBean;
			   count++;
			   String colorCode = (String)materialColorBean.getColorCode();
			   String materialID= (String)materialColorBean.getMaterialID();
			   String colorType = (String)materialColorBean.getColorType();
			   String materialType = (String)materialColorBean.getMaterialType();
			   String action = (String)materialColorBean.getEventType();
			   String materialSendToSAP = (String)materialSupplierObject.getValue(sendToSAP);
			   //Check for the count and It should be equals the number of request.
			   if(count<=noOfMaterialColorPerRequest){
				   if(count==noOfMaterialColorPerRequest||!itr.hasNext()){
					   //Initialize service locator class file
					   MaterialColorReplicar_OutServiceLocator loc=new MaterialColorReplicar_OutServiceLocator();
					   if(DEBUG) LCSLog.debug("##ServiceLocator class object## Loc"+loc);
					   //declaration of stub details
					   MaterialColorReplicar_OutBindingStub stub;
					   try {
						   if(colorCode ==null && materialID == null && colorType == null && materialType == null)
						   {
							   error = "Enter the ColorCode, Material ID, Color Type and MaterialType Values";
						   }
						   else if(materialID == null && colorType == null && materialType == null)
						   {
							   error = "Enter the Material ID, Color Type and MaterialType Values";
						   }
						   else if(colorType == null && materialType == null)
						   {
							   error = "Enter the Color Type and MaterialType Values";
						   }
						   else if(colorCode == null)
						   {
							   error = "Enter the colorCode Values";
						   }
						   else if(materialID == null)
						   {
							   error = "Enter the materialID Values";
						   }
						   else if(colorType == null)
						   {
							   error = "Enter the colorType Values";
						   }
						   else if(materialType == null)
						   {
							   error = "Enter the materialType Values";
						   }
						   else if(action.equalsIgnoreCase(update) && (materialSendToSAP == null || materialSendToSAP.equalsIgnoreCase(falseConstant)))
						   {
							   error = "materialSendToSAP Value is null or false";
						   }
						   else{
							   //setting the username and password to stub.
							   //stub=(materialColorReplicar_Async)loc.getHTTP_Port();
							      if(DEBUG) LCSLog.debug("******************"+loc.getHTTP_Port());
						   String[] checkURL = DownloadURLHelper.getBaseURL().split(":");
						   if(checkURL[0].equalsIgnoreCase("http"))
						   {
							   if(DEBUG) LCSLog.debug("Request is processed from HTTP Port");
							   stub=(MaterialColorReplicar_OutBindingStub)loc.getHTTP_Port();
						   }else{
							   if(DEBUG) LCSLog.debug("Request is processed from HTTPS Port");
							   stub=(MaterialColorReplicar_OutBindingStub)loc.getHTTP_Port();
						   }

							   stub.setUsername(username);
							   stub.setPassword(password);
							   if(action.equalsIgnoreCase(create)){
								   //Set bean to stub that pushes data to PO.
								   stub.materialColorReplicar_Async(materialColorBeanArray);
								   boObject.setValue(status, success);
							   }
							   else if(action.equalsIgnoreCase(update) && materialSendToSAP.equalsIgnoreCase(trueConstant)){
								   //Set bean to stub that pushes data to PO.
								   stub.materialColorReplicar_Async(materialColorBeanArray);
								   boObject.setValue(status, success);
							   }
							   else  if(error != null)
								{
									boObject.setValue(errorMessage, error);
									boObject.setValue(status, fail);
								}
						   }
						  
						   boObject = LCSLifecycleManagedHelper.service.saveLifecycleManaged(boObject);
						   count=0;	
					   } catch (ServiceException e) {
						   e.printStackTrace();
					   } catch (RemoteException e) {
						   e.printStackTrace();
					   }
				   }
			   } 
		   }
		}
		if(DEBUG) LCSLog.debug("####End setMaterialColorDataToPO method ####");
	}
	/** This method does DB operation by fetching all the business object from DB with status as pending.
	 * @param flexTypeHierarchy
	 * @return
	 * @throws WTException
	 */
	private static Vector<?> getBOCollection(String flexTypeHierarchy) throws WTException
	{	
		if(DEBUG) LCSLog.debug("START ####Inside CrystalMaterialColorOutboundProcessorPO.getBOCollection()####");
		FlexType flextype = FlexTypeCache.getFlexTypeFromPath(flexTypeHierarchy);
		String statusDBColName = flextype.getAttribute(status).getVariableName();//fetch BO with status pending
		PreparedQueryStatement pqs = new PreparedQueryStatement();
		pqs.appendFromTable(LCSLifecycleManaged.class);
		pqs.appendSelectColumn(new QueryColumn(LCSLifecycleManaged.class, "thePersistInfo.theObjectIdentifier.id"));
		pqs.appendCriteria(new Criteria(new QueryColumn(LCSLifecycleManaged.class, statusDBColName), "?", "="), "pending");
		if (flextype != null)
		{
			String id = String.valueOf(flextype.getPersistInfo().getObjectIdentifier().getId());
			pqs.appendAnd();
			pqs.appendCriteria(new Criteria(new QueryColumn(LCSLifecycleManaged.class, "flexTypeReference.key.id"), "?", "="), new Long(id));
		}
		pqs.setDistinct(true);
	    if(DEBUG) LCSLog.debug("statement: "+ pqs);
		SearchResults searchResult = LCSQuery.runDirectQuery(pqs);
		Vector<?> results = searchResult.getResults();
	    if(DEBUG) LCSLog.debug("####END Inside CrystalColorOutboundProcessor.getBOCollection()####");
		return results;
	}
}