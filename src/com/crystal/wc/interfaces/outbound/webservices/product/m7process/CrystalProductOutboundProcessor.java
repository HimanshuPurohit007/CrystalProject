package com.crystal.wc.interfaces.outbound.webservices.product.m7process;

import java.util.Iterator;
import java.util.Vector;

import wt.fc.PersistenceHelper;
import wt.method.RemoteAccess;
import wt.method.RemoteMethodServer;
import wt.util.WTException;
import wt.util.WTPropertyVetoException;

import com.google.gwt.rpc.client.impl.RemoteException;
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
import com.lcs.wc.product.LCSProduct;
import com.lcs.wc.product.LCSSKU;
import com.lcs.wc.season.LCSSeasonProductLink;
import com.lcs.wc.season.SeasonProductLocator;
import com.lcs.wc.util.FormatHelper;
import com.lcs.wc.util.LCSLog;
import com.lcs.wc.util.LCSProperties;
import com.lcs.wc.util.VersionHelper;
import com.lcs.wc.util.DownloadURLHelper;

/**
 * CrystalProductOutboundProcessor.java
 * This class will helps to process the data from flexPLM to SAP system. Currently we are processing the data
 * in the form of SAP CODE for the most of the attributes, If SAP code is not there then we will send the 
 * key of that attribute. This Processor class will process the data from FlexPLM to PI on create event only on The Style status
 * should be Approved or Development. And on Update event the Style status should be Development or Approved along with
 * SendToSAP should be true then only the Data will push from FlexPLM to SAP. 
 * Author                      Date			Description	       	
 * Kiran.malali@itcinfotech.com 6-09-3013   Version 1.0
 */
public class CrystalProductOutboundProcessor implements RemoteAccess {
	
	private static String username = "";
	private static String password = "";
	private static String productBOflexpath = "";
	private static String productPerRequest="";
	private static int noOfProductPerRequest =0;
	private static String splObjectId="";
	private static String action="";
	private static String productFlexType="";
	private static String transactionId="";
	private static String objectId="";
	static Boolean debug;
	
	static
	{
		try
		{
			/***Getting values from the property file*/
			
			//username=LCSProperties.get("com.crsyatl.wc.interfaces.outbound.webservices.product.username");
			//password=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.product.password");
			debug=LCSProperties.getBoolean("com.crystal.wc.interfaces.outbound.webservices.product.debug");
			username=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.PLMproductS4.username").trim();
			password=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.PLMproductS4.password").trim();
			action=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.product.action").trim();
			transactionId=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.product.transactionId").trim();
			objectId=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.product.objectId").trim();
			productFlexType=LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.product.productFlexType").trim();
			productBOflexpath = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.product.productBOflexpath").trim();
			productPerRequest = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.product.productPerRequest").trim();
			System.out.println("userName ======"+username);
			System.out.println("password======"+password);
		}
		catch (Exception exp) 
		{
			exp.printStackTrace();
		}
	}
	
	/**
	 * This main method will invokes the pending status business object
	 * and process the business object.
	 * @param args
	 */
	public static void main(String[] args) {
		
		{
		  if(debug){
			LCSLog.debug("##START -Inside CrystalProductOutboundProcessor.main()--##");
			System.out.println("##START -Inside CrystalProductOutboundProcessor.main()--##");
		  }
			RemoteMethodServer remoteMethodServer=null;
		try
		{
			long l = System.currentTimeMillis();;
			if (RemoteMethodServer.ServerFlag) 
			{
				setProductDataToPI();
			} 
			else 
			{
				remoteMethodServer = RemoteMethodServer.getDefault();
				remoteMethodServer.setUserName(username);
				remoteMethodServer.setPassword(password);
				remoteMethodServer.invoke("setProductDataToPI","com.crystal.wc.interfaces.outbound.webservices.product.m7process.CrystalProductOutboundProcessor", null,null,null);
			}
			long l1 = System.currentTimeMillis();
			String s1 = FormatHelper.amountOfTime(l1 - l);

			if(debug){
				LCSLog.debug("setFlexTypeBean Total Run Time: " + s1);
			}
		}
		catch (Exception exception)
		{
			exception.printStackTrace();
		}
		   if(debug){	
			LCSLog.debug("END -Inside CrystalProductOutboundProcessor.main()--");
		   }
		}
	}	
	/**
	 * This is the main logic method where we get the required fields from the business object 
	 * set it to the bean and push it to the PI interface using stub.
	 * @throws WTException
	 * @throws WTPropertyVetoException
	 * @throws RemoteException
	 */
	public static void setProductDataToPI() throws WTException, WTPropertyVetoException{

		String requestId = "";
		double transId = 0.0;
		FlexObject flexBoObject = null;
		String flexBoObjectID = "";
		LCSSeasonProductLink splObject = null;
		LCSProduct productARevObj=null;
		LCSSKU skuSeasonObj=null;
		ProductBOM plmProductBomData=null;
		PLMProductRow[] productColorDataBean= new PLMProductRow[1];
		
		noOfProductPerRequest = Integer.parseInt(productPerRequest);
		ProductBOM[] plmProductBOMBean=new ProductBOM[noOfProductPerRequest];		
		//-- Used for keeping the number of request sent to PI at once 
		int count = 0; 
		
		LCSLifecycleManaged boObject= new LCSLifecycleManaged();
		//fetching Business Object with status pending for Product Interface using ProductBusiness object Flextypepath.
		Vector<?> boList = getBOCollection(productBOflexpath);
		int k=boList.size();
		
		if(debug){
			LCSLog.debug("## BOList For Product##"+k);
		}
		Iterator<?> iter=boList.iterator();

		while(iter.hasNext()) // For each BO Object 
		{
			//Getting the life cycle managed object for the corresponding BO
			flexBoObject = (FlexObject)iter.next();
			flexBoObjectID = "OR:com.lcs.wc.foundation.LCSLifecycleManaged:"+flexBoObject.getData("LCSLifecycleManaged.IDA2A2");;
			boObject =(LCSLifecycleManaged)LCSQuery.findObjectById(flexBoObjectID);	
			if(debug){
				LCSLog.debug("##boObject details##"+boObject);
			}
			//Fetching the Transaction id and Request id 
			transId = (Double)boObject.getValue(transactionId);
			
			Long longTxn = (new Double(transId)).longValue();
			transactionId = Long.toString(longTxn);
			Long transactionId =(long)transId;
			// Fetch the request id only for a fresh batch of BO per request
			if(count == 0) 
			{
				requestId = PersistenceHelper.manager.getNextSequence(com.lcs.wc.sequences.FlexSequence10.class);
			}
			String productAction=(String)boObject.getValue(action);
			String productType=(String) boObject.getValue(productFlexType);
			boObject.setValue("cvRequestId", requestId);
			splObjectId=Long.toString(Math.round((Double)boObject.getValue(objectId)));
			//forming SeasonProductLink object
			splObject = (LCSSeasonProductLink)LCSQuery.findObjectById("OR:com.lcs.wc.season.LCSSeasonProductLink:"+splObjectId);
			
			if(splObject!=null){
			 
			 //This is the SPLink product B rev Object	
			 productARevObj=SeasonProductLocator.getProductSeasonRev(splObject);
			// WTPartMaster seasonMasterObj= productARevObj.getSeasonMaster();
			// LCSSeason seasonObj=(LCSSeason) VersionHelper.latestIterationOf(seasonMasterObj);
			 //We will get Product A rev object and latest data can push from product to PI
			 productARevObj=SeasonProductLocator.getProductARev(productARevObj);
			 System.out.println("M7 Process is Run ----1 ");
			 System.out.println("SeasonProductLocator.getSKUSeasonRev(splObject)==========="+SeasonProductLocator.getSKUSeasonRev(splObject));
			 //skuSeasonObj=SeasonProductLocator.getSKUSeasonRev(splObject);
			  System.out.println("SeasonProductLocator.getSKUARev(splObject)========"+SeasonProductLocator.getSKUARev(splObject));
			 skuSeasonObj=SeasonProductLocator.getSKUARev(splObject);
			 //Getting the latest version of the product object
			 productARevObj=(LCSProduct) VersionHelper.latestIterationOf(productARevObj);
			 skuSeasonObj= (LCSSKU) VersionHelper.latestIterationOf(skuSeasonObj);
			}
			//Checking the null condition for all three required objects
			if(splObject!=null && productARevObj!=null && skuSeasonObj!=null){
				
				CrystalProductRowBeanDataSet productData=new CrystalProductRowBeanDataSet();
				productColorDataBean = productData.productDataToBean(splObject,productARevObj,skuSeasonObj,transactionId,productAction,productType);
				plmProductBomData=new ProductBOM(productColorDataBean,null);
				plmProductBOMBean[count]=plmProductBomData;
				count++;
			 
				if(count==noOfProductPerRequest || !iter.hasNext()){

					try {
							// The service locator details are present in the
							Out_PLMProductBOMServiceLocator loc= new Out_PLMProductBOMServiceLocator();
							ProductBOMReplicar_OutBindingStub stub;
							// The connecting port and stub details.   LCSLog.debug("******************"+loc.getHTTP_Port());
						   String[] checkURL = DownloadURLHelper.getBaseURL().split(":");
						  
						   if(checkURL[0].equalsIgnoreCase("http"))
						   {
							 		if(debug){  LCSLog.debug("Request is processed from HTTP Port");}
							   stub=(ProductBOMReplicar_OutBindingStub)loc.getHTTP_Port();
						   }else{
							 		if(debug){  LCSLog.debug("Request is processed from HTTPS Port");}
							   stub=(ProductBOMReplicar_OutBindingStub)loc.getHTTP_Port();
						   }
							stub.setUsername(username);
							stub.setPassword(password);
							 System.out.println("M7 Process is Run ----3 ");
							
							try{
						    stub.productBOMReplicar_Async(plmProductBomData);
							}
							catch(Exception e){
							e.printStackTrace();
						}
						    
						    boObject.setValue("cvStatus","Success");	
						    boObject = LCSLifecycleManagedHelper.service.saveLifecycleManaged(boObject);
						    count=0;
						
						} catch(Exception e){
							boObject = LCSLifecycleManagedHelper.service.saveLifecycleManaged(boObject);
							count=0;
							e.printStackTrace();
					}
				}
			}
		}
	}
	
	/**
	 * In this method we do the DB operation of fetching all the business object from DB with status as pending.
	 *Is public since other classes can call this too.
	 * @param flexTypeHierarchy
	 * @return results
	 * @throws WTException
	 */
	public static Vector<?> getBOCollection(String flexTypeHierarchy) throws WTException
	{	
		if(debug){
			LCSLog.debug("##START: getBOCollection##");
		}
		FlexType flextype = FlexTypeCache.getFlexTypeFromPath(flexTypeHierarchy);
		String statusDBColName = flextype.getAttribute("cvStatus").getVariableName();
		PreparedQueryStatement pqs = new PreparedQueryStatement();
		pqs.appendFromTable(LCSLifecycleManaged.class);
		pqs.appendSelectColumn(new QueryColumn(LCSLifecycleManaged.class, "thePersistInfo.theObjectIdentifier.id"));
		pqs.appendCriteria(new Criteria(new QueryColumn(LCSLifecycleManaged.class, statusDBColName), "?", "="), "pending");
		if (flextype != null)
		{
			String id = String.valueOf(flextype.getPersistInfo().getObjectIdentifier().getId());
			pqs.appendAnd();
			pqs.appendCriteria(new Criteria(new QueryColumn(LCSLifecycleManaged.class,"flexTypeReference.key.id"), "?", "="), new Long(id));
		}
		pqs.setDistinct(true);
		 System.out.println("M7 Process is Run ----2 ");
		SearchResults searchResult = LCSQuery.runDirectQuery(pqs);
		Vector<?> results = searchResult.getResults();

		if(debug){
			LCSLog.debug("##END: getBOCollection##");
		}
		return results;
	}

}
