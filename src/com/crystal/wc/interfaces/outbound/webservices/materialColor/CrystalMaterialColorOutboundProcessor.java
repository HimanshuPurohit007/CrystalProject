package com.crystal.wc.interfaces.outbound.webservices.materialColor;

import java.rmi.RemoteException;
import java.util.Iterator;
import java.util.Vector;
import java.lang.String;
import java.lang.Double;

import javax.xml.rpc.ServiceException;

import wt.method.RemoteAccess;
import wt.method.RemoteMethodServer;
import wt.util.WTException;
import wt.util.WTPropertyVetoException;

import com.lcs.wc.material.LCSMaterialColor;
import com.lcs.wc.material.LCSMaterialSupplier;
import com.lcs.wc.material.LCSMaterialSupplierMaster;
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
import com.lcs.wc.util.LCSLog;
import com.lcs.wc.util.LCSProperties;
import com.lcs.wc.util.VersionHelper;
import com.lcs.wc.util.DownloadURLHelper;

/**
 * CrystalMaterialColorOutboundProcessor.java
 * This class will get the business objects related to Material Color and Push the data
 * to PI and update the Business object status attribute based on successful transaction
 * success and failure status.
 * @Draft  author     				       Date 
 * 1.0  Jeyaganeshan.R@itcinfotech.com     31-July-2013 
 */
public class CrystalMaterialColorOutboundProcessor implements RemoteAccess{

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
	private static Boolean DEBUG  = false;
	
	
	static{		
		try {
	
			username=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.commonforallMaterialColor.username");
			if(username!=null){
				username = username.trim();
			}
			password=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.commonforallMaterialColor.password");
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
				setMaterialColorDataToPI();
			}
			else
			{
				remoteMethodServer = RemoteMethodServer.getDefault();
				remoteMethodServer.setUserName(username);
				remoteMethodServer.setPassword(password);
				remoteMethodServer.invoke("setMaterialColorDataToPI", "com.crystal.wc.interfaces.outbound.webservices.materialColor.CrystalMaterialColorOutboundProcessor",null, null, null);
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		if(DEBUG) LCSLog.debug("####End of main Method call####");
	}
	/**
	 * This is the method were we can get the pending status Business objects
	 * and actual required fields so that by setting the Bean data and push it to PI
	 * by using stub.
	 * @throws WTException
	 * @throws WTPropertyVetoException
	 * @throws RemoteException
	 * @throws NumberFormatException
	 * @throws ParseException 
	 */
	public static void setMaterialColorDataToPI() throws WTException, WTPropertyVetoException{
		if(DEBUG) LCSLog.debug("####Start setMaterialColorDataToPI method ####");	
		FlexObject flexObject=null;
		int noOfMaterialColorPerRequest=0;
		String flexBoObjectId = "";
		LCSLifecycleManaged boObject=null;
		double transId=0.0;
		String EventType="";
		String error = null;
		//Number of request to send to pi
		
		 noOfMaterialColorPerRequest=Integer.parseInt(materialColorPerRequest);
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
			   
			   //Calling method setDataToBean
			   PLMMaterialColorRow materialColorBean = materialColorData.setDataToBean(EventType,transactionId,materialColorObject);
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
					   try{
					   Out_PLMMaterialColorServiceLocator loc=new Out_PLMMaterialColorServiceLocator();
					   if(DEBUG) LCSLog.debug("##ServiceLocator class object## Loc"+loc);
					   //declaration of stub details
					   Out_PLMMaterialColorBindingStub stub;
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
							   //stub=(Out_PLMMaterialColorBindingStub)loc.getHTTP_Port();
							      if(DEBUG) LCSLog.debug("******************"+loc.getHTTP_Port());
						   String[] checkURL = DownloadURLHelper.getBaseURL().split(":");
						   if(checkURL[0].equalsIgnoreCase("http"))
						   {
							   if(DEBUG) LCSLog.debug("Request is processed from HTTP Port");
							   stub=(Out_PLMMaterialColorBindingStub)loc.getHTTP_Port();
						   }else{
							   if(DEBUG) LCSLog.debug("Request is processed from HTTPS Port");
							   stub=(Out_PLMMaterialColorBindingStub)loc.getHTTP_Port();
						   }

							   stub.setUsername(username);
							   stub.setPassword(password);
							   if(action.equalsIgnoreCase(create)){
								   //Set bean to stub that pushes data to PI.
								   stub.send(materialColorBeanArray);
								   boObject.setValue(status, success);
							   }
							   else if(action.equalsIgnoreCase(update) && materialSendToSAP.equalsIgnoreCase(trueConstant)){
								   //Set bean to stub that pushes data to PI.
								   stub.send(materialColorBeanArray);
								   boObject.setValue(status, success);
							   }
							   else  if(error != null)
								{
									boObject.setValue(errorMessage, error);
									boObject.setValue(status, fail);
								}
						   }
						  
						   boObject = LCSLifecycleManagedHelper.service.saveLifecycleManaged(boObject);
						  /// count=0;	
					   } catch (ServiceException e) {
						   e.printStackTrace();
					   } catch (RemoteException e) {
						   e.printStackTrace();
					   }
					     } catch (NullPointerException e) {
									e.getLocalizedMessage();
									}
				   }
			   } 
		   }  count=0;	
		}
		
		if(DEBUG) LCSLog.debug("####End setMaterialColorDataToPI method ####");
	}
	/** This method does DB operation by fetching all the business object from DB with status as pending.
	 * @param flexTypeHierarchy
	 * @return
	 * @throws WTException
	 */
	private static Vector<?> getBOCollection(String flexTypeHierarchy) throws WTException
	{	
		if(DEBUG) LCSLog.debug("START ####Inside CrystalMaterialColorOutboundProcessor.getBOCollection()####");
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