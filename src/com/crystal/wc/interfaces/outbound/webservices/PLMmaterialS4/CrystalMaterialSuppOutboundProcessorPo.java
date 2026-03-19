package com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4;

import java.rmi.RemoteException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Vector;
import javax.xml.rpc.ServiceException;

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
import com.lcs.wc.material.LCSMaterialSupplier;
import com.lcs.wc.util.DownloadURLHelper;
import com.lcs.wc.util.LCSLog;
import com.lcs.wc.util.LCSProperties;
import com.lcs.wc.util.VersionHelper;
import wt.method.RemoteAccess;
import wt.method.RemoteMethodServer;
import com.lcs.wc.util.FormatHelper;
import wt.util.WTException;
import wt.util.WTPropertyVetoException;

/**
 * CrystalMaterialSuppOutboundProcessorPo.java
 * This class will get the business objects related to Material and Push the data
 * to PO and update the Business object status attribute based on successful transaction
 * success and failure status.
 *
 */
public class CrystalMaterialSuppOutboundProcessorPo implements RemoteAccess{
	
	private static String username="" ;
	private static String password="" ;
	private static String MaterialPerRequest="";
	private static String materialBOFlexpath="";
	public static String status="";
	private static String transactionID="";
	private static String sendToSAP="";
	private static String hasStatus = "";
	private static String materialStatusValue="";
	private static String errorMessage = "";
	private static String fail = "";
	private static String success ="";
	private static String branchID ="";
	private static String objectID = "";
	private static String eventType="";
	private static boolean Debug;
	//	private static final String FLEX_ATT_MATERIAL_MATERIAL_STATUS="Type";
		
	static{
		try {
			MaterialPerRequest = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.noOfMaterialRequests").trim();
			eventType = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.eventType").trim();
			branchID = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.branchID").trim();
			objectID = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.objectID").trim();
			fail = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.fail").trim();
			status = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.status").trim();
			success = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.success").trim();
			errorMessage = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.errorMessage").trim();
			materialStatusValue = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.materialStatusValue").trim();
			hasStatus = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.allowedStatus").trim();
			sendToSAP = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.sendToSAP").trim();
			transactionID = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.transactionID").trim();
			username=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4.username");
			if(username!=null){
				username = username.trim();
			}
			password=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4.password");
			if(password!=null){
				password = password.trim();
			}
			//Debug = LCSProperties.getBoolean("com.crystal.wc.interfaces.outbound.webservices.material.debug");
			Debug = true;
			materialBOFlexpath = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.BOFlextype").trim();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	/**
	 * This main method will invokes the pending status business object
	 * and process the business object.
	 * @param args
	 */
public static void main(String[] args) {
		
		if(Debug){LCSLog.debug("####Start of main Method call after reload####");}
		
		RemoteMethodServer remoteMethodServer=null;
		try {
			if(RemoteMethodServer.ServerFlag){
				setMaterialDataToPO();
			}
			else
			{
				remoteMethodServer = RemoteMethodServer.getDefault();
				remoteMethodServer.setUserName(username);				
				remoteMethodServer.setPassword(password);
				remoteMethodServer.invoke("setMaterialDataToPO", "com.crystal.wc.interfaces.outbound.webservices.PLMmaterialS4.CrystalMaterialSuppOutboundProcessorPo",null, null, null);
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		if(Debug){LCSLog.debug("####End of main Method call####");}
	}
	/**
	 * This is the method were we can get the pending status Business objects
	 * and actual required fields so that by setting the Bean data and push it to PO
	 * by using stub.
	 *  @throws WTException
	 * @throws WTPropertyVetoException
	 * @throws RemoteException
	 * @throws NumberFormatException
	 * @throws ParseException 
	 * 
	 */
	public static void setMaterialDataToPO() throws WTException, WTPropertyVetoException{
		LCSLog.debug("#### Start setMaterialDataToPO method ####");
		int noOfMaterialPerRequest=0;
		LCSMaterial materialObject;
		LCSMaterialSupplier materialSuppObject;
		FlexObject flexObject=null;
		String flexBoObjectId = "";
		LCSLifecycleManaged boObject=null;
		double transId=0.0;
		PLMMaterialRow[] materialBeanArray;
		int count = 0;
		String materialSuppObjectId;
		String error="";
		//Get the Status with "pending" Business object List
	try {
		Vector <?> boList = getBOCollection(materialBOFlexpath);
		
		//Number of request to be sent to pi
		//noOfMaterialPerRequest = boList.size();
		noOfMaterialPerRequest=Integer.parseInt(MaterialPerRequest);
		materialBeanArray = new PLMMaterialRow[noOfMaterialPerRequest];
		Iterator<?> itr = boList.iterator();
		
		//Getting the life cycle managed object for respective BO.
		while(itr.hasNext()){
			flexObject=(FlexObject)itr.next();
			flexBoObjectId ="OR:com.lcs.wc.foundation.LCSLifecycleManaged:"+flexObject.getData("LCSLifecycleManaged.IDA2A2");
			
			boObject =(LCSLifecycleManaged)LCSQuery.findObjectById(flexBoObjectId);
			// -- Fetching the Transaction id and Action(Create or Update) --
			transId = (Double)boObject.getValue(transactionID);
			Long transactionId = (long)transId;
			String action = (String)boObject.getValue(eventType);
			if(action.equalsIgnoreCase("Create"))
			{				
				materialSuppObjectId=Long.toString(Math.round((Double)boObject.getValue(branchID)));
				materialSuppObject =(LCSMaterialSupplier) LCSQuery.findObjectById("VR:com.lcs.wc.material.LCSMaterialSupplier:"+materialSuppObjectId);	
			}
			else
			{				
				materialSuppObjectId=Long.toString(Math.round((Double)boObject.getValue(objectID)));
				materialSuppObject =(LCSMaterialSupplier) LCSQuery.findObjectById("OR:com.lcs.wc.material.LCSMaterialSupplier:"+materialSuppObjectId);
			}
			//Get the material objectId from the MaterialSupplier Object
			 materialObject = (LCSMaterial)VersionHelper.latestIterationOf(materialSuppObject.getMaterialMaster());
			 if(materialSuppObject != null)
			   {
				 
				   //Creating instance of CrystalPLMMaterialSetBeanData class
				   CrystalPLMMaterialSetBeanData materialSetBean = new CrystalPLMMaterialSetBeanData();
				   
				 //Below we are initiating the bean
				   materialBeanArray=new PLMMaterialRow[1];	  
				 //With MaterialSupplier Processor object calling bean setdataToBeanMethod and return MaterialBean
				   String tempAction = (String)boObject.getValue(eventType);
				  
				    PLMMaterialRow materialBean =  materialSetBean.setDataToBean(transactionId,materialSuppObject,boObject,materialObject, tempAction);
				    String materialStatus = (String)materialObject.getValue(materialStatusValue);
				    String materialBeanStatus = materialBean.getStatus();
				    String materialBeanVendor = materialBean.getVendorId();
				    String materialProductUse = materialBean.getProductEndUse();
					System.out.println("=====lead time=====in processor==="+materialBean.getLeadTime());
				    materialBeanArray[count] = materialBean;
				  //Check for the count and It should be equals the number of request.
				    count++;
				   if(count<=noOfMaterialPerRequest){ 
					   if(count==noOfMaterialPerRequest || !itr.hasNext()){
						
				    if(materialBeanStatus == null && (materialBeanVendor == null || materialBeanVendor.equals("0.0")))
				    {
				    	error = "Enter Status and Vendor Id Values";
				    }
				    else if(materialBeanStatus == null)
				    {
				    	error = "Enter Status Value";
				    }
				    else if(materialBeanVendor == null || materialBeanVendor.equals("0.0"))
				    {
				    	error = "Enter Vendor Id Value";
				    }
				    else if(FormatHelper.hasContent(materialProductUse) == false)
				    {
				    	error = "Enter product End use Value";
				    }
				    String tempSendToSAP = (String)materialSuppObject.getValue(sendToSAP);
					if(Debug){LCSLog.debug("Send to SAP Value is "+tempSendToSAP+"has content "+FormatHelper.hasContent(tempSendToSAP));
					if(Debug) LCSLog.debug("Action is "+tempAction+"error is "+error+ "has content of error "+FormatHelper.hasContent(error));}
					//materialbean with the approved for all and the indevelopement for the leather
				   if(checkStatusForTrue(materialStatus) == true)// || materialStatus.equalsIgnoreCase(inDevelopment))
				   {
					   //materialBeanArrayStudSend[count1] =materialBean;
					   //count++;
				   	   //Initialize service locator class file
						  MaterialReplicar_OutServiceLocator loc=new MaterialReplicar_OutServiceLocator();
						  if(Debug){LCSLog.debug("##ServiceLocator class object## Loc"+loc);}
						   //declaration of stub details
						   MaterialReplicar_OutBindingStub stub;
						   try {
							   String[] checkURL = DownloadURLHelper.getBaseURL().split(":");
							   if(checkURL[0].equalsIgnoreCase("http"))
							   {
								   if(Debug){ LCSLog.debug("Request is processed from HTTP Port");}
								   stub=(MaterialReplicar_OutBindingStub)loc.getHTTP_Port();
							   }else{
								   if(Debug){LCSLog.debug("Request is processed from HTTPS Port");}
								   stub=(MaterialReplicar_OutBindingStub)loc.getHTTP_Port();
							   }
							   //setting the username and password to stub.
							   
							   stub.setUsername(username);
							   stub.setPassword(password);
							   //Set bean to stub that pushes data to PO upon update the condition of materialReplicar_Async to sap is true and action is update.
								   if(tempAction.equalsIgnoreCase("Create") && FormatHelper.hasContent(error) ==  false){
									  
									   stub.materialReplicar_Async(materialBeanArray);
									   boObject.setValue(status, success);
								   }
								   else if(FormatHelper.hasContent(tempSendToSAP) ==  true && tempSendToSAP.equalsIgnoreCase("true") && tempAction.equalsIgnoreCase("Update") && FormatHelper.hasContent(error) == false){
								   							   
								   stub.materialReplicar_Async(materialBeanArray);
								   boObject.setValue(status, success);
								   }
								   else if((FormatHelper.hasContent(tempSendToSAP) ==  true && tempSendToSAP.equalsIgnoreCase("False"))&& tempAction.equalsIgnoreCase("Update") && error.equalsIgnoreCase("")){
									  
									   stub.materialReplicar_Async(materialBeanArray);
									   boObject.setValue(status, success);
									   }
									    else if(FormatHelper.hasContent(tempSendToSAP) ==  false && tempAction.equalsIgnoreCase("Update") && FormatHelper.hasContent(error) == false){
									   stub.materialReplicar_Async(materialBeanArray);
									   boObject.setValue(status, success);
									   }
									 
								   else if(FormatHelper.hasContent(error) ==  true)
								   {
									   boObject.setValue(errorMessage, error);
									   boObject.setValue(status, fail);
								   }
							   boObject = LCSLifecycleManagedHelper.service.saveLifecycleManaged(boObject);
						   } catch (ServiceException e) {
							    e.printStackTrace();
						   } catch (RemoteException e) {
							   e.printStackTrace();
						   }
					   }
				   //materialBeanArray = null;
			   }}  count=0;
			   }
		}
		} catch (WTException e) {
			e.printStackTrace();
		}
		if(Debug){LCSLog.debug("####End setMaterialDataToPO method ####");}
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
	
	/** This method does DB operation by fetching all the business object from DB with status as pending.
	 * @param flexTypeHierarchy
	 * @return
	 * @throws WTException
	 */
	public static Vector<?> getBOCollection(String flexTypeHierarchy) throws WTException
	{	
		if(Debug){LCSLog.debug("#### Start Inside CrystalMaterialOutboundProcessor.getBOCollection()####"+flexTypeHierarchy);}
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
	    if(Debug) LCSLog.debug("statement: "+ pqs);
		SearchResults searchResult = LCSQuery.runDirectQuery(pqs);
		Vector<?> results = searchResult.getResults();
		if(Debug){LCSLog.debug("####END Inside CrystalMaterialOutboundProcessor.getBOCollection()####");}
		return results;
	}	
}