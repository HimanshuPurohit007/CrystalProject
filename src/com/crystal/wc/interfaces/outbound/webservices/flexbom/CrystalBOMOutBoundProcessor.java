package com.crystal.wc.interfaces.outbound.webservices.flexbom;

//Note - 
//Diameter
//This is the future requirement already done on test server,
//On test server - keep it on and on production - comment out this code otherwise will get error on production

import java.math.BigInteger;
import java.rmi.RemoteException;
import java.util.ArrayList;

import java.util.Collection;
import java.util.StringTokenizer;
import java.util.List;
import java.util.Date;
import java.util.Iterator;
import java.util.Map;
import java.util.Vector;

import javax.xml.rpc.ServiceException;

import com.crystal.wc.interfaces.outbound.webservices.util.CrystalFetchSAPCode;
import com.crystal.wc.interfaces.outbound.webservices.util.CrystalIntegrationHelper;
import com.lcs.wc.client.web.TableDataUtil;
import com.lcs.wc.color.LCSColor;
import com.lcs.wc.db.Criteria;
import com.lcs.wc.db.FlexObject;
import com.lcs.wc.db.PreparedQueryStatement;
import com.lcs.wc.db.QueryColumn;
import com.lcs.wc.db.SearchResults;
import com.lcs.wc.flexbom.FlexBOMPart;
import com.lcs.wc.flexbom.FlexBOMLink;
import com.lcs.wc.flexbom.LCSFlexBOMQuery;
import com.lcs.wc.flextype.FlexType;
import com.lcs.wc.flextype.FlexTypeCache;
import com.lcs.wc.foundation.LCSLifecycleManaged;
import com.lcs.wc.foundation.LCSLifecycleManagedHelper;
import com.lcs.wc.foundation.LCSQuery;
import com.lcs.wc.material.LCSMaterial;
import com.lcs.wc.material.LCSMaterialQuery;
import com.lcs.wc.material.LCSMaterialSupplier;
import com.lcs.wc.material.LCSMaterialSupplierQuery;
import com.lcs.wc.product.LCSProduct;
import com.lcs.wc.product.LCSSKU;
import com.lcs.wc.season.LCSSeason;
import com.lcs.wc.season.LCSSeasonProductLink;
import com.lcs.wc.season.LCSSeasonQuery;
import com.lcs.wc.season.SeasonProductLocator;
import com.lcs.wc.supplier.LCSSupplier;
import com.lcs.wc.supplier.LCSSupplierMaster;
import com.lcs.wc.util.FlexObjectUtil;
import com.lcs.wc.util.FormatHelper;
import com.lcs.wc.util.LCSLog;
import com.lcs.wc.util.LCSProperties;
import com.lcs.wc.util.SortHelper;
import com.lcs.wc.util.VersionHelper;
import wt.fc.ObjectIdentifier;
import wt.fc.WTObject;
import com.lcs.wc.util.DownloadURLHelper;

import wt.method.RemoteAccess;
import wt.method.RemoteMethodServer;
import wt.part.WTPartMaster;
import wt.util.WTException;
import wt.util.WTPropertyVetoException;

import java.text.Normalizer;

public class CrystalBOMOutBoundProcessor implements RemoteAccess{
	private static String sapCode = "SAP CODE";
	private static boolean debug = LCSProperties.getBoolean("com.crystal.wc.interfaces.outbound.webservices.bom.CrystalBOMOutboundSSP.verbose");
	private static String username = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.commonforallProductBOM.username").trim();
	private static String password = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.commonforallProductBOM.password").trim();
	private static String flexbomBOFlexpath = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.flexbomBOFlexpath").trim();
	private static String status = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.status").trim();
	private static String objectID = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.objectID").trim();
	private static String productReference = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.productReference").trim();
	private static String seasonReference = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.seasonReference").trim();
	private static String colorWayReference = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.colorWayReference").trim();
	private static String styleStatus = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.styleStatus").trim();
	private static String bomStatusProp = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.bomStatus").trim();
	private static String section = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.section").trim();
	private static String hasProdStatus = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.product.allowedStatus").trim();
	private static String hasMaterialStatus = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.allowedStatus").trim();
	private static String hasBOMStatus = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.allowedStatus").trim();
	private static String action = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.action").trim();
	private static String materialStatusProp = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.materialStatus").trim();
	private static String errorMessage = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.errorMessage").trim();
	private static String colorCode = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.colorCode").trim();
	private static String materialID = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.materialID").trim();
	private static String codeSAP = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.material.codeSAP").trim();
	private static String transactionID = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.transactionID").trim();
	private static String colorProp = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.color").trim();
	private static String quantity = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.quantity").trim();
	private static String cvSize = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.size").trim();
	private static String cvFabricKnitCharacterstics = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.fabricKnitCharacteristics").trim();
	private static String cvFabricYarnQuality = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.fabricYarnQuality").trim();
	private static String cvFabricFinishKnit = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.fabricFinishKnit").trim();
	private static String cvFabricFinishWoven = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.fabricFinishWoven").trim();
	private static String cvParts = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.parts").trim();
	private static String unitOfMeasure = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.unitOfMeasure").trim();
	private static String partName = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.partName").trim();
	private static RemoteMethodServer remoteMethodServer ;
	private static String sapInternalCode;
	private static final String  SAP_CODE="SAP CODE";
	private static String Destination = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.destination").trim();
	private static String cvDiameter = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.flexbom.cvdiameter").trim();
	
	
	/**
	 * This is the main method of the class
	 * Invokes  setBOMData method
	 */

	public static void main(String args[])
	{		
		if(debug){ 
			LCSLog.debug("START --- Inside CrystalBOMOutBoundProcessor.main()--");
			}
		try{
			if (RemoteMethodServer.ServerFlag){
				setBOMData();
			} 
			else{
				remoteMethodServer = RemoteMethodServer.getDefault();
				remoteMethodServer.setUserName(username);
				remoteMethodServer.setPassword(password);
				remoteMethodServer.invoke("setBOMData",
						"com.crystal.wc.interfaces.outbound.webservices.flexbom.CrystalBOMOutBoundProcessor", null,null,null);
			}	
		}
		catch (Exception exception)
		{
			
			LCSLog.debug("error oocured");
			exception.printStackTrace();
		}
		if(debug){
			LCSLog.debug("END --- Inside CrystalBOMOutBoundProcessor.main()--");
			}
	}
	
	
	
	/**
	 * This method is to fetch all the BO's from database with status pending.
	 * @return results - Vector
	 * @throws WTException
	 */
	public static Vector<?> getBOMBOCollection() throws WTException
	{
		/*Fetching the pending BO's from the database*/
		FlexType flextype = FlexTypeCache.getFlexTypeFromPath(flexbomBOFlexpath);
		String statusDBColName = flextype.getAttribute(status).getVariableName();
		PreparedQueryStatement pqs = new PreparedQueryStatement();
		pqs.appendFromTable(LCSLifecycleManaged.class);
		pqs.appendSelectColumn(new QueryColumn(LCSLifecycleManaged.class,
				"thePersistInfo.theObjectIdentifier.id"));
		pqs.appendCriteria(new Criteria(new QueryColumn(LCSLifecycleManaged.class, 
				statusDBColName), "?", "="), "pending");
		if (flextype != null)
		{
			String id = String.valueOf(flextype.getPersistInfo().getObjectIdentifier().getId());
			pqs.appendAnd();
			pqs.appendCriteria(new Criteria(new QueryColumn(LCSLifecycleManaged.class, 
					"flexTypeReference.key.id"), "?", "="), new Long(id));
		}
		pqs.setDistinct(true);
		SearchResults searchResult = LCSQuery.runDirectQuery(pqs);	
		return searchResult.getResults();
	}
	
	
	/**
	 * This  method  process all the BO's and gets the corresponding attribute values and 
	 * set it to the bean and send it to PI interface.
	 * @throws WTException
	 * @throws WTPropertyVetoException
	 * @throws ServiceException 
	 * @throws RemoteException
	 * 
	 */	
	public static void setBOMData() throws WTException, WTPropertyVetoException, ServiceException, RemoteException
	{
		LCSLog.debug("**************inside setBOMData method**********************");
		String scMasterId = null;
		String skuMasterId = null;
		String size1 = null;
		String size2 = null;
		String destinationId = null;
		String wipMode = null;
		Date effectiveDate = null;
		boolean dropped = false;
		boolean linkDataOnly = false;
		String dimensionMode = LCSFlexBOMQuery.ALL_DIMENSIONS;
		String skuMode = "";
		String sourceMode = "";
		String sizeMode = "";
		
		
		FlexObject flexBoObject = null;
		String flexBoObjectID = "";
		LCSLifecycleManaged boObject = null;
		FlexBOMPart bomPart = null;
		
		String salesColorwayCodes = "";
		
		// --- Get all the BOs with status Pending and iterate on each BO ---
		Vector<?> bolist = getBOMBOCollection();
		Iterator<?> iter=bolist.iterator();
		if(debug){LCSLog.debug("bolist---"+bolist);}
		while(iter.hasNext()) // --- For each BO Object get the Product,Season,Colorway Objects -------
		{
			// -- Getting the life cycle managed object for the corresponding BO -----
			flexBoObject = (FlexObject)iter.next();
			flexBoObjectID = "OR:com.lcs.wc.foundation.LCSLifecycleManaged:"+flexBoObject
			.getData("LCSLifecycleManaged.IDA2A2");
			boObject =(LCSLifecycleManaged)LCSQuery.findObjectById(flexBoObjectID);	
			
			Double bomObjectId = (Double)boObject.getValue(objectID);
			try {
			
			bomPart = (FlexBOMPart)LCSQuery.findObjectById("OR:com.lcs.wc.flexbom.FlexBOMPart:"
					+bomObjectId.intValue());
			
			if(debug){	LCSLog.debug("BOM Object:-"+bomPart);}
			} catch (Exception exception)
		{
			
			LCSLog.debug("error oocured");
			exception.printStackTrace();
		}
			//LCSProduct lcsProduct = (LCSProduct)VersionHelper.latestIterationOf(bomPart.getOwnerMaster());
			
			LCSProduct product =(LCSProduct)boObject.getValue(productReference);
			LCSSeason season =(LCSSeason)boObject.getValue(seasonReference);
			LCSSKU skuObj=(LCSSKU)boObject.getValue(colorWayReference);
			String strColorMasterOID = FormatHelper.getNumericObjectIdFromObject(
					(WTObject)skuObj.getMaster());
			if(debug){ LCSLog.debug("*************************************************************");}
			if(debug){ LCSLog.debug("product :: "+product.getName() + ",season ::"+season.getName()+ 
					",skuObj :: "+skuObj.getName() +",strColorMasterOID ::"+strColorMasterOID);}
			//LCSSeasonProductLink seasonProdLink = LCSSeasonQuery.findSeasonProductLink(skuObj, season);
	
			//--- Removed Product Definition Fetch ... moved it to CrystalBOMIntegrationHelper class...
			
			// -- Removed SalesColorwayCode Fetch....moved it to CrystalBOMIntegrationHelper class...
			LCSProduct productRevA = SeasonProductLocator.getProductARev(product);
			 LCSSeasonProductLink seasonPrdLink = LCSSeasonQuery.findSeasonProductLink(productRevA, season);
			 String productStatus = (String)seasonPrdLink.getValue(styleStatus);			
			//String productStatus = (String)productRevA.getValue("cvStyleStatus");
			String bomStatus =(String)bomPart.getValue(bomStatusProp);
			
			System.out.println("bomPart"+bomPart+" scMasterId"+scMasterId+" skuMasterId"+skuMasterId+" size1"+size1+" size2"+size2+" destinationId"+destinationId+" wipMode"+wipMode+" effectiveDate"+effectiveDate);

			Collection bomLinkDataColl= LCSFlexBOMQuery.findFlexBOMData(bomPart,
					scMasterId,skuMasterId, size1,size2, destinationId, wipMode, effectiveDate,
					dropped,linkDataOnly, dimensionMode,skuMode,sourceMode,sizeMode).getResults();
			LCSLog.debug("All BOM Data collection: "+bomLinkDataColl);
			if (bomLinkDataColl != null && !bomLinkDataColl.isEmpty())
			{
				bomLinkDataColl = TableDataUtil.concatIndexes(bomLinkDataColl, 
						"FLEXBOMLINK.branchId", "FLEXBOMLINK.dimensionname", "BRANCH_DIM");
				if(debug) LCSLog.debug("After adding BRANCH_DIM to collection: "+bomLinkDataColl);

				// -- Create a collection of topLevelRows and allVariationRows --//
				Map dimensionMap = FlexObjectUtil.groupIntoCollections(bomLinkDataColl, 
						"FLEXBOMLINK.DIMENSIONNAME");
				Map branchDimMap = TableDataUtil.groupIntoCollections(bomLinkDataColl, "BRANCH_DIM");
				if(debug){ LCSLog.debug("branchDimMap === "+branchDimMap);}

				Collection<FlexObject> topRows = (Collection) dimensionMap.get("");
				
				if (topRows == null) {
					topRows = new ArrayList();
				}
				topRows = SortHelper.sortFlexObjects(topRows, 
						bomPart.getFlexType().getAttribute(section).getSearchResultIndex());
				topRows = SortHelper.sortFlexObjects(topRows, "FLEXBOMLINK.SORTINGNUMBER");

				FlexObject topLevelObj = null;
				FlexObject ovrObj = null;
				String branchId = "";
				Collection colorwayOvrCol = null;
				Collection colorwaySizeOvrCol = null;
				Collection sizeOvrCol = null;
				FlexBOMLink childLink = null;
				
				//This collection is for processing all the top-level,colorway and 
				//colorway-size variations
				Collection finalProcessBOMLinks = new ArrayList();
				
				Iterator<?> topLevelRows = topRows.iterator();
				String idA2A2 = "";
				String strBomId = "";
				int rowCount = 0;
				
				Boolean errorObj = false;
				boolean error = false;
				String errorMsg = "";
				// -- Loop the top level rows and fetch the topLevel flex Object 
				// -- Setting PLMBOMProductBomComponents Array --
				Collection<PLMBOMProductBomComponents> itemColl = new ArrayList<PLMBOMProductBomComponents>();
				PLMBOMProductBomComponents bomPrdBOMComponents = null;
				
				while (topLevelRows.hasNext())
				{
					childLink = null;
					
					topLevelObj = (FlexObject) topLevelRows.next();
					if (topLevelObj != null)
					{
						if(debug){ LCSLog.debug("************************************");}
						if(debug){ LCSLog.debug("Processing TOPLEVEL Link ..");}
						if(debug){ LCSLog.debug("************************************");}
						rowCount++;
						idA2A2 = topLevelObj.getString("FLEXBOMLINK.IDA2A2");
						strBomId = new ObjectIdentifier(FlexBOMLink.class, 
								Long.parseLong(idA2A2)).toString();
						FlexBOMLink parentLink = (FlexBOMLink) LCSQuery.findObjectById(strBomId);

						// -- Fetch the Colorway/Size Variations for this Top-Level Link ---
						branchId = topLevelObj.getString("FLEXBOMLINK.BRANCHID");
						colorwaySizeOvrCol = (Collection<?>) branchDimMap.get(branchId + ":SKU:SIZE1");
						sizeOvrCol = (Collection<?>) branchDimMap.get(branchId + ":SIZE1");
						colorwayOvrCol = (Collection<?>) branchDimMap.get(branchId + ":SKU");
						
						Vector materialData = new Vector();

						boolean isColorwayOverrideExists = false;
						FlexBOMLink tempLink = null;
						int sizeCount = 0;
						//--Process only Colorway variation if it exists..
						if (colorwayOvrCol != null)
						{
							if(debug){ LCSLog.debug("colorwayOvrCol = "+colorwayOvrCol.size());}
							Iterator<?> it = colorwayOvrCol.iterator();
							
							while (it.hasNext())
							{
								if(debug){ LCSLog.debug("************************************");}
								if(debug){ LCSLog.debug("Processing Colorway Overriden Link ..");}
								if(debug){ LCSLog.debug("************************************");}								
								ovrObj = (FlexObject) it.next();
								String ovrSKUMasterOID = ovrObj.getString("FLEXBOMLINK.IDA3E5");
								// --if the Colorway Variation matches with the Colorway on the 
								//BusinessObject then fetch the overridden row ---
								if(strColorMasterOID.equals(ovrSKUMasterOID)){
									if(debug){ LCSLog.debug(" ----- Fetching the Colorway Variation for the passed " +
											"in Colorway Object for the BOM PART ---");}
									idA2A2 = ovrObj.getString("FLEXBOMLINK.IDA2A2");
									isColorwayOverrideExists = true;
									if(debug){ LCSLog.debug("isColorwayOverrideExists == "+isColorwayOverrideExists);}
									strBomId = new ObjectIdentifier(FlexBOMLink.class, 
											Long.parseLong(idA2A2)).toString();
									childLink = (FlexBOMLink) LCSQuery.findObjectById(strBomId);

									//Used for processing Colorway-Size link
									tempLink = childLink;

									materialData = processBOMLink(childLink, parentLink, productStatus,bomStatus, null);
									
									bomPrdBOMComponents = (PLMBOMProductBomComponents)materialData.elementAt(0);
									errorObj = (Boolean)materialData.elementAt(1);
									error = errorObj.booleanValue();
									if(debug){ LCSLog.debug(" Inside colorway override error = "+error);}
									errorMsg = (String)materialData.elementAt(2);
									if(bomPrdBOMComponents!=null) {
										itemColl.add(bomPrdBOMComponents);
									}
									break;
								}
							}
						}  else	if (colorwaySizeOvrCol != null)
						{
							Iterator<?> it = colorwaySizeOvrCol.iterator();
							if(debug){ LCSLog.debug("colorwaySizeOvrCol = "+colorwaySizeOvrCol.size());}
							while (it.hasNext())
							{
								if(debug){ LCSLog.debug("************************************");}
								if(debug){ LCSLog.debug("Processing Colorway-Size Overriden Link ..");}
								if(debug){ LCSLog.debug("************************************");}								
								ovrObj = (FlexObject) it.next();
								if(debug){ LCSLog.debug(" ovrObj == "+ovrObj);}
								String ovrSKUSizeMasterOID = ovrObj.getString("FLEXBOMLINK.IDA3E5");
								// --if the Colorway Variation matches with the Colorway on the 
								//BusinessObject then fetch the overridden row ---
								if(strColorMasterOID.equals(ovrSKUSizeMasterOID)){
									sizeCount++;
									rowCount++;
									if(debug){ LCSLog.debug(" ----- Fetching the Colorway-Size Variation " +
											"for the passed in Colorway Object for the BOM PART ---");}
									idA2A2 = ovrObj.getString("FLEXBOMLINK.IDA2A2");
									strBomId = new ObjectIdentifier(FlexBOMLink.class, 
											Long.parseLong(idA2A2)).toString();
									 childLink = (FlexBOMLink) LCSQuery
									.findObjectById(strBomId);
									
									if(isColorwayOverrideExists && tempLink != null ) {
										LCSColor tempColor = tempLink.getColor();
										//childLink.setColor();
									}
									 
								//Process this size variation link...	 
									 //bomPrdBOMComponents = processBOMLink(childLink, parentLink, productStatus,bomStatus);
										materialData = processBOMLink(childLink, parentLink, productStatus,bomStatus, tempLink);
										bomPrdBOMComponents = (PLMBOMProductBomComponents)materialData.elementAt(0);
										errorObj = (Boolean)materialData.elementAt(1);
										error = errorObj.booleanValue();
										if(debug){ LCSLog.debug(" error = "+error);}
										errorMsg = (String)materialData.elementAt(2);									 
										if(bomPrdBOMComponents!=null) {
											itemColl.add(bomPrdBOMComponents);
										}
								}
							}
						} else if(sizeOvrCol != null){
							Iterator<?> it = sizeOvrCol.iterator();
							if(debug){ LCSLog.debug("sizeOvrCol = "+sizeOvrCol.size());}
							while (it.hasNext())
							{
								if(debug){ LCSLog.debug("************************************");}
								if(debug){ LCSLog.debug("Processing Size Overriden Link ..");}
								if(debug){ LCSLog.debug("************************************");}								
								ovrObj = (FlexObject) it.next();
							//	if(debug){ LCSLog.debug(" ovrObj == "+ovrObj);}
								String ovrSKUSizeMasterOID = ovrObj.getString("FLEXBOMLINK.IDA3E5");
								// --if the Colorway Variation matches with the Colorway on the 
								//BusinessObject then fetch the overridden row ---
								//if(strColorMasterOID.equals(ovrSKUSizeMasterOID)){
								//	sizeCount++;
								//	rowCount++;
									if(debug){ LCSLog.debug(" ----- Fetching the Size Variation " +
											"for the passed in Object for the BOM PART ---");}
									idA2A2 = ovrObj.getString("FLEXBOMLINK.IDA2A2");
									strBomId = new ObjectIdentifier(FlexBOMLink.class, 
											Long.parseLong(idA2A2)).toString();
									 childLink = (FlexBOMLink) LCSQuery
									.findObjectById(strBomId);
									 
									//if(isColorwayOverrideExists && tempLink != null ) {
									//	LCSColor tempColor = tempLink.getColor();
										//childLink.setColor();
								//	}
								//Process this size variation link...	 
									 //bomPrdBOMComponents = processBOMLink(childLink, parentLink, productStatus,bomStatus);
										materialData = processBOMLink(childLink, parentLink, productStatus,bomStatus, tempLink);
										bomPrdBOMComponents = (PLMBOMProductBomComponents)materialData.elementAt(0);
										errorObj = (Boolean)materialData.elementAt(1);
										error = errorObj.booleanValue();
										if(debug){ LCSLog.debug(" error = "+error);}
										errorMsg = (String)materialData.elementAt(2);									 
										if(bomPrdBOMComponents!=null) {
											itemColl.add(bomPrdBOMComponents);
										}
								//}
							}}else{
							//Here child link is null and processes only parent link
							if(debug){ LCSLog.debug("************************************");}
								if(debug){ LCSLog.debug("Processing Parent Link ..");}
								if(debug){ LCSLog.debug("************************************");}								
							materialData = processBOMLink(childLink, parentLink, productStatus,bomStatus, null);
							
							bomPrdBOMComponents = (PLMBOMProductBomComponents)materialData.elementAt(0);
							errorObj = (Boolean)materialData.elementAt(1);
							error = errorObj.booleanValue();
							if(debug){ LCSLog.debug("Inside size override error = "+error);}
							errorMsg = (String)materialData.elementAt(2);
							if(bomPrdBOMComponents!=null) {
								itemColl.add(bomPrdBOMComponents);
							}
						}
						
						//Fetch if Colorway-Size variation exists..		 

						if(debug){ LCSLog.debug("sizeCount = "+sizeCount);}
						if(debug){ LCSLog.debug(" TOP-LEVEL -- error = "+error);}
						if(error) {
							if(debug){ LCSLog.debug(" ---- CAUTION - BREAKING LOOP----");}
							boObject.setValue(status, "failed"); 
							boObject.setValue(errorMessage, errorMsg);
							boObject = LCSLifecycleManagedHelper.service.saveLifecycleManaged(boObject);
							break;
						}
						
					}
				}	//END OF TOP-LEVEL ROWS
				
				if(!error) {
					if(debug){ LCSLog.debug(" ----- ITEM SIZE ---- = "+itemColl.size());}
					PLMBOMProductBomComponents[] bomPrdBOMComponentsArr = new 
					PLMBOMProductBomComponents[itemColl.size()];
					Iterator<?> itemCollIter = itemColl.iterator();
					int i = 0;
					while(itemCollIter.hasNext()){
						PLMBOMProductBomComponents item = (PLMBOMProductBomComponents)itemCollIter.next();
						bomPrdBOMComponentsArr[i] = item;
						i++;
					}
					
					// -- Set BOM Part bean - PLMBOMProductBom -- 
					PLMBOMProductBom bomBean = CrystalBOMIntegrationHelper.setBOMBean(bomPart);
					bomBean.setComponents(bomPrdBOMComponentsArr);
					
					// -- Set BOM Part bean - PLMBOMProductBom -- 
					PLMBOMProduct productBean = CrystalBOMIntegrationHelper.setProductBean(productRevA, season);
					// -- Setting Sales Colorway Code to Product Bean 
					salesColorwayCodes = CrystalIntegrationHelper.fetchSalesColorwayCodes(skuObj, season);
					if(FormatHelper.hasContent(salesColorwayCodes)){
					productBean.setSalesColorCode(salesColorwayCodes);}else
					{productBean.setSalesColorCode("");}

					if(debug){ LCSLog.debug("salesColorwayCodes = "+salesColorwayCodes);}
					
					// -- Setting SeasonName to Product Bean
					productBean.setSeasonName(season.getName());
					if(debug){ LCSLog.debug("Season Name = "+season.getName());}
					
					// -- Fetching STYLE STATUS from Product --
					productBean.setStyleStatus(productStatus);
					if(debug){ LCSLog.debug("styleStatus == "+productStatus);}
					
					// -- Setting Colorway Code to Product Bean  
					LCSColor color =(LCSColor)skuObj.getValue(colorProp); 
					int colorwayCode = ((Double)color.getValue(colorCode)).intValue();
					String cvColorwayCode  = String.valueOf(colorwayCode);
					productBean.setColorwayCode(cvColorwayCode);
					
					if(debug){ LCSLog.debug("cvColorwayCode = "+cvColorwayCode);}
					
					// -- Setting BOM to Product Bean
					PLMBOMProductBom[] bomBeanArr = new PLMBOMProductBom[1];
					bomBeanArr[0] = bomBean;
					productBean.setBom(bomBeanArr);
					
					int transId = ((Double)boObject.getValue(transactionID)).intValue();
					//Long transactionId = (long)transId;
					String transactionId = String.valueOf(transId);
					//Type and action details from Business object
					//String strColorType=(String)boObject.getValue("cvFlexType");
					String strActionId=(String)boObject.getValue(action);
					
					productBean.setTransactionId(transactionId);
					productBean.setEventType(strActionId);
	
					// -- Finally Setting TOP BEAN --
					PLMBOMProduct[] productBeanArr = new PLMBOMProduct[1];
					productBeanArr[0] = productBean;
					ProductBOM topProductBOMBean = new ProductBOM();
					topProductBOMBean.setBOM(productBeanArr);
					
					ProductBOMReplicar_OutServiceLocator serviceLoc = new ProductBOMReplicar_OutServiceLocator();
					ProductBOMReplicar_OutBindingStub stub;
					if(debug){LCSLog.debug("******************"+serviceLoc.getHTTP_Port());}
				   String[] checkURL = DownloadURLHelper.getBaseURL().split(":");
				   if(checkURL[0].equalsIgnoreCase("http"))
				   {
					  if(debug){ LCSLog.debug("Request is processed from HTTP Port");}
					   stub=(ProductBOMReplicar_OutBindingStub)serviceLoc.getHTTP_Port();
					}else{
					  if(debug){ LCSLog.debug("Request is processed from HTTPS Port");}
					   stub=(ProductBOMReplicar_OutBindingStub)serviceLoc.getHTTP_Port();
					}
					stub.setUsername(username);
					stub.setPassword(password);
					LCSLog.debug("get Sector value is " + productBean.getSector() + " format has "+FormatHelper.hasContent((String)productBean.getSector()));
					LCSLog.debug("get BOM type value is " + bomBean.getBOMType()+ " format has "+FormatHelper.hasContent((String)bomBean.getBOMType()));
					LCSLog.debug("get Size value is " + productBean.getSize() + " format has "+FormatHelper.hasContent((String)productBean.getSize()));
LCSLog.debug("get ColorWay Code value is " + productBean.getColorwayCode() + " format has "+FormatHelper.hasContent((String)productBean.getColorwayCode()));
					LCSLog.debug("get Sales ColorWay Code value is " + productBean.getSalesColorCode() + " format has "+FormatHelper.hasContent((String)productBean.getSalesColorCode()));
			LCSLog.debug("color code wvalue is "+(Double)color.getValue(colorCode));
					//if(FormatHelper.hasContent(productBean.getSector()) && FormatHelper.hasContent(bomBean.getBOMType()) && FormatHelper.hasContent(productBean.getSize()) && FormatHelper.hasContent(productBean.getSalesColorCode())){
					if(FormatHelper.hasContent(productBean.getSector()) && FormatHelper.hasContent(bomBean.getBOMType()) && FormatHelper.hasContent(productBean.getSize()) ){
						stub.productBOMReplicar_Async(topProductBOMBean);
					boObject.setValue(status, "success");
					boObject = LCSLifecycleManagedHelper.service.saveLifecycleManaged(boObject);
					}else{
						if(!FormatHelper.hasContent((String)productBean.getSize())){
						boObject.setValue(errorMessage, "Size Value is null");
						boObject.setValue(status, "failed");
						boObject = LCSLifecycleManagedHelper.service.saveLifecycleManaged(boObject);
						}
						else if(!FormatHelper.hasContent((String)bomBean.getBOMType()))
						{
						boObject.setValue(errorMessage, "Get BOM Type Value is null");
						boObject.setValue(status, "failed");
						boObject = LCSLifecycleManagedHelper.service.saveLifecycleManaged(boObject);
						}
						else if(!FormatHelper.hasContent((String)productBean.getSector())){
						boObject.setValue(errorMessage, "Get Sector Value is null");
						boObject.setValue(status, "failed");
						boObject = LCSLifecycleManagedHelper.service.saveLifecycleManaged(boObject);
						}
						/*else if (!FormatHelper.hasContent((String)productBean.getSalesColorCode()))
						{						boObject.setValue(errorMessage, "Get sales color code Value is null");
						boObject.setValue(status, "failed");
						boObject = LCSLifecycleManagedHelper.service.saveLifecycleManaged(boObject);
						}*/
					}
					if(debug){ LCSLog.debug("rowCount ===  "+rowCount
							+" finalProcessBOMLinks.size== "+finalProcessBOMLinks.size());}
					
				}// Error check..
		}	
		}
	}	
	
	
	
	/**
	 * This  method  process each BOMLink and generates PLMBOMProductBomComponents bean
	 * for every link.This method is called by setBOMData() inside the BOMLink data looping.
	 * This method fetches the top-row information for every overridden row
	 * @throws WTException
	 * @throws WTPropertyVetoException
	 * @return PLMBOMProductBomComponents - Component Bean
	 */	
	public static Vector processBOMLink(FlexBOMLink childLink, FlexBOMLink parentLink,
			String productStatus, String bomStatus, FlexBOMLink tempLink) 
	throws WTException, WTPropertyVetoException
	{
		if(debug){ LCSLog.debug("START:Processing BOMLinks Child Link="+childLink
				+" ParentLink="+parentLink);}
		Vector materialData = new Vector();
		boolean childFlagSet = false;
		FlexBOMLink bomLink = parentLink;
		WTPartMaster materialMaster = parentLink.getChild();
		LCSSupplierMaster  supMaster = parentLink.getSupplier();
		//LCSColor color = parentLink.getColor();
		if(debug){ LCSLog.debug("Parent materialMaster = "+materialMaster);}
		String placementStr =(String) bomLink.getValue(partName);
		placementStr=sanitizeString(placementStr);
		float floatComsumption = (float)0.0;

		String strColorCode = "";
		if(tempLink != null) {
			LCSColor color = tempLink.getColor();
			if (color != null) {
				if(debug){ LCSLog.debug("Temp color == "+color.getName());}
				floatComsumption = ((Double)tempLink.getValue(quantity)).floatValue();
				int colorCodeInt = ((Double)color.getValue(colorCode)).intValue();
					strColorCode = Integer.toString(colorCodeInt);
				childFlagSet = true;
				//materialData = setMessageBean(materialMaster,supMaster,bomLink, productStatus,bomStatus, placementStr, floatComsumption, strColorCode);
			}
		} else 					
		//Replace Child Link's Material and Supplier if it is a Placeholder
		if(childLink!=null) {
			if(debug){ LCSLog.debug("childLink = "+childLink);}
			bomLink = childLink;
			if(childLink != null){
			floatComsumption = ((Double)bomLink.getValue(quantity)).floatValue();
			
			if(debug){ LCSLog.debug("floatComsumption = "+floatComsumption);}
			}else{
			floatComsumption = ((Double)parentLink.getValue(quantity)).floatValue();
			if(debug){ LCSLog.debug("floatComsumption parent = "+floatComsumption);}}
			// -- Fetch the Material from the link and make a PlACEHOLDER check
			WTPartMaster childMaterialMaster = childLink.getChild(); 
			String matMasterIDA2A2 = FormatHelper.getNumericObjectIdFromObject(childMaterialMaster);
			LCSSupplierMaster childSupMaster = childLink.getSupplier();
			
			if(debug){ LCSLog.debug("childMaterialMaster = "+childMaterialMaster);}
			if(debug){ LCSLog.debug("matMasterIDA2A2 = "+matMasterIDA2A2);}
			
			if(childMaterialMaster!= null && !matMasterIDA2A2.equalsIgnoreCase
					(FormatHelper.getNumericFromOid(LCSMaterialQuery.PLACEHOLDERID))) {
				if(debug){ LCSLog.debug("Replacing Material and Supplier with Child's data");}
				materialMaster = childMaterialMaster; 
				supMaster = childSupMaster;

				//materialData = setMessageBean(materialMaster,supMaster,bomLink, productStatus,bomStatus, placementStr, floatComsumption, strColorCode);
				//color = childLink.getColor();
			}
				childFlagSet = true;			
			}else{
		LCSColor color = bomLink.getColor();
		if (color != null) {
			if(debug){ LCSLog.debug("Parent color == "+color.getName());}
			int colorCodeInt = ((Double)color.getValue(colorCode)).intValue();
			floatComsumption = ((Double)bomLink.getValue(quantity)).floatValue();//added on 29
			strColorCode = Integer.toString(colorCodeInt);
		}
		}

		
		//materialData = setMessageBean(materialMaster,supMaster,bomLink, productStatus,bomStatus, placementStr, floatComsumption, strColorCode, parentLink, childFlagSet);
		materialData = setMessageBean(materialMaster,supMaster,bomLink, productStatus,bomStatus, placementStr, floatComsumption, strColorCode, parentLink, childFlagSet);
		if(debug){ LCSLog.debug("END:Processing BOMLinks");}
		return materialData;
	}
	
	private static boolean checkStatusForTrue(String string, String hasStatus) {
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
	
	/**
	 * This  method sets bom component bean and send it to PI interface.
	 * @throws WTException
	 * @throws WTPropertyVetoException
	 * @return PLMBOMProductBomComponents - Component Bean 
	 */
	public static Vector setMessageBean(WTPartMaster materialMaster, LCSSupplierMaster  supMaster, 
			FlexBOMLink childLink,String productStatus, String bomStatus, String placementStr, 
			float parentConumption, String parentColorCode, FlexBOMLink parentLink, boolean checkFlag) 
	throws WTException, WTPropertyVetoException
	{
		if(debug){ LCSLog.debug("START : Setting message bean");}
		
		BigInteger materialIDInt = BigInteger.ZERO;
		BigInteger xmlCodeSAP=null;
		String strColorCode = ""; //parentColorCode;
		String strSize = "";
		String strFabricKnitCharacterstics = "";
		String strFabricYarnQuality = "";
		String strFabricFinishKnit = "";
		String strFabricFinishWoven = "";
		String strParts = "";
		String tmp = "";
		String part = "";
		int len = 0;
		float floatComsumption = parentConumption;
		String strMaterialUOM = "";
		String placement = placementStr;
		boolean approvedRequired = false;
		//Collection materialData = new ArrayList();
		Vector materialData = new Vector();
		PLMBOMProductBomComponents bomPrdBOMComponent = null;
		boolean error = false;
		String errorMsg = "";
		
		if(debug){ LCSLog.debug("childLink == "+childLink);
		LCSLog.debug("checkFlag == "+checkFlag);}
		String matMasterIDA2A2 = FormatHelper.getNumericObjectIdFromObject(materialMaster);
		if(materialMaster!= null && !matMasterIDA2A2.equalsIgnoreCase(FormatHelper
				.getNumericFromOid(LCSMaterialQuery.PLACEHOLDERID))) 
		{
			
			// -- Fetching MATERIAL-ID from Material -- 
			LCSMaterial materialObj = (LCSMaterial)VersionHelper.latestIterationOf(materialMaster);
			if(debug){ LCSLog.debug("materialObj == "+materialObj.getName());}
			
			String materialStatus = (String)materialObj.getValue(materialStatusProp);
			
			if(debug){ LCSLog.debug("productStatus == "+productStatus+" bomStatus ="+bomStatus);}
			if(checkStatusForTrue(productStatus, hasProdStatus) && checkStatusForTrue(bomStatus, hasBOMStatus)) {
				LCSLog.debug("productStatus ==> " + productStatus + " :: and  bomStatus ==> " + bomStatus);
				approvedRequired = true;
				if(debug){ LCSLog.debug("approvedRequired == "+approvedRequired);}
			}else {
				LCSLog.debug("productStatus4.4 ==> " + productStatus + " :: and  bomStatus ==> " + bomStatus);
			}
			
			if(checkStatusForTrue(materialStatus, hasMaterialStatus) ) {
				// -- Check if Material Approved Validation Rules -- 
				if((productStatus.equalsIgnoreCase("approved") && bomStatus.equalsIgnoreCase("approved") && "development".equalsIgnoreCase(materialStatus) && approvedRequired) || approvedRequired == false) {
					System.out.println("productstatus1 = " + productStatus + " :: bomStatus = " + bomStatus +" :: material status = " + materialStatus + " :: approvedRequired = " + approvedRequired);
					error = true;
					errorMsg = materialObj.getName() + "Material is not approved";
					if(debug){ LCSLog.debug("errorMsg == "+errorMsg);}
				} else {
					System.out.println("productstatus2 = " + productStatus + " :: bomStatus = " + bomStatus +" :: material status = " + materialStatus + " :: approvedRequired = " + approvedRequired);
					bomPrdBOMComponent = new PLMBOMProductBomComponents();
					
					long matID = ((Double)materialObj.getValue(materialID)).longValue();
					
					materialIDInt = BigInteger.valueOf(matID);
					
					
					//
					if(materialObj.getFlexType().getFullNameDisplay().contains("Apparel\\Fabric")) {
						Double xmlCodeSAPDouble=(Double)materialObj.getValue(codeSAP);
						long tempDoubleToLong = Long.valueOf(xmlCodeSAPDouble.longValue());
						xmlCodeSAP = BigInteger.valueOf(tempDoubleToLong);
						bomPrdBOMComponent.setMaterialID(xmlCodeSAP);
					} else {
						bomPrdBOMComponent.setMaterialID(materialIDInt);
					}			
					
					//-
					
					
					if(debug){ LCSLog.debug("materialID == "+materialIDInt);}
					
					// -- Fetching COLORCODE from LCSColor --
					LCSColor color;
					if(checkFlag == true){color = childLink.getColor();

										}else{
					color = parentLink.getColor();	
								}				
					if (color != null) {
						if(debug){ LCSLog.debug("color11 == "+color.getName());}
						int colorCodeInt = ((Double)color.getValue(colorCode)).intValue();
						strColorCode = Integer.toString(colorCodeInt);
						if(!FormatHelper.hasContent(strColorCode)) {
							strColorCode = "";	
						}
						bomPrdBOMComponent.setColorCode(strColorCode);
					}else{
						bomPrdBOMComponent.setColorCode(parentColorCode);
					}
					
					
					//LCSColor color = childLink.getColor();
					//if (color != null) {
					//	if(debug){ LCSLog.debug("color11 == "+parentColorCode);}
					//	if(!FormatHelper.hasContent(parentColorCode)) {
					//		parentColorCode = "";	
					//	}
						//bomPrdBOMComponent.setColorCode(strColorCode);
					//}
					//bomPrdBOMComponent.setColorCode(parentColorCode);
					if(debug){ LCSLog.debug("color == "+bomPrdBOMComponent.getColorCode());}
					
				
					// -- Fetching SIZE from BOMLink --
					
				/**	strSize = childLink.getSize1();
					if(FormatHelper.hasContent(strSize)) {
						strSize = "";
					}
					bomPrdBOMComponent.setSize(strSize);
					if(debug){ LCSLog.debug("Size 1 == "+strSize);}

				*/
				//start Added code kiran Malali-29-09-2013
					//strSize = childLink.getSize1();
					
					// Size
					//strSize = (String) childLink.getValue(cvSize);
					strSize = (String) parentLink.getValue(cvSize);
				    if(debug){ LCSLog.debug("Size 1 == "+strSize);}

					if(FormatHelper.hasContent(strSize)) {
						StringBuffer buff = new StringBuffer();
						StringTokenizer strTokenizer = new StringTokenizer(strSize,"|~*~|");
						while (strTokenizer.hasMoreTokens()) {
						String size = (String) strTokenizer.nextToken();
						if (FormatHelper.hasContent(size)) {
						String sizeStr = parentLink.getFlexType().getAttribute(cvSize).getAttValueList().get(size, sapCode);
						buff.append(sizeStr);
						buff.append(",");
						
						}
					}
					String strBuff = buff.substring(0,buff.length() - 1);
					bomPrdBOMComponent.setSize(strBuff);
					}
					 else{
					 
					   bomPrdBOMComponent.setSize("");
					    
					 }
					  if(debug){ LCSLog.debug("Size 1 == "+bomPrdBOMComponent.getSize());}
					// Fabric Knit Characterstics
					  strFabricKnitCharacterstics = (String) parentLink.getValue(cvFabricKnitCharacterstics);
				    if(debug){ LCSLog.debug("strFabricKnitCharacterstics 1 == "+strFabricKnitCharacterstics);}

					if(FormatHelper.hasContent(strFabricKnitCharacterstics)) {
						
						bomPrdBOMComponent.setFabricKnitCharacteristic(strFabricKnitCharacterstics);
					}
					 else{
					 
					   bomPrdBOMComponent.setFabricKnitCharacteristic("");
					    
					 }
					  if(debug){ LCSLog.debug("Size 1 == "+bomPrdBOMComponent.getSize());}
					  
					// Fabric Yarn Quality  
					  strFabricYarnQuality = (String) parentLink.getValue(cvFabricYarnQuality);
				    if(debug){ LCSLog.debug("strFabricYarnQuality 1 == "+strFabricYarnQuality);}
					if(FormatHelper.hasContent(strFabricYarnQuality)) {
						StringBuffer buff = new StringBuffer();
						StringTokenizer strTokenizer = new StringTokenizer(strFabricYarnQuality,"|~*~|");
						while (strTokenizer.hasMoreTokens()) {
						String strYarnQuality = (String) strTokenizer.nextToken();
						if (FormatHelper.hasContent(strYarnQuality)) {
						String yarn = parentLink.getFlexType().getAttribute(cvFabricYarnQuality).getAttValueList().get(strYarnQuality, sapCode);
						buff.append(yarn);
						buff.append(",");
						
						}
					}
					String strBuff = buff.substring(0,buff.length() - 1);
					bomPrdBOMComponent.setFabricYarnQuality(strBuff);
					}
					 else{
					 
					   bomPrdBOMComponent.setFabricYarnQuality("");
					    
					 }
					  if(debug){ LCSLog.debug("strFabricYarnQuality 1 == "+bomPrdBOMComponent.getFabricYarnQuality());}
					  
					// Fabric Finish Knit  
					  strFabricFinishKnit = (String) parentLink.getValue(cvFabricFinishKnit);
				    if(debug){ LCSLog.debug("strFabricFinishKnit 1 == "+strFabricFinishKnit);}
					if(FormatHelper.hasContent(strFabricFinishKnit)) {
						StringBuffer buff = new StringBuffer();
						StringTokenizer strTokenizer = new StringTokenizer(strFabricFinishKnit,"|~*~|");
						while (strTokenizer.hasMoreTokens()) {
						String strFinishKnit = (String) strTokenizer.nextToken();
						if (FormatHelper.hasContent(strFinishKnit)) {
						String knit = parentLink.getFlexType().getAttribute(cvFabricFinishKnit).getAttValueList().get(strFinishKnit, sapCode);
						buff.append(knit);
						buff.append(",");
						
						}
					}
					String strBuff = buff.substring(0,buff.length() - 1);
					bomPrdBOMComponent.setFabricFinishKnit(strBuff);
					}
					 else{
					 
					   bomPrdBOMComponent.setFabricFinishKnit("");
					    
					 }
					  if(debug){ LCSLog.debug("strFabricFinishKnit 1 == "+bomPrdBOMComponent.getFabricFinishKnit());}
					// Fabric Finish Woven
					  strFabricFinishWoven = (String) parentLink.getValue(cvFabricFinishWoven);
				    if(debug){ LCSLog.debug("strFabricFinishWoven 1 == "+strFabricFinishWoven);}
					if(FormatHelper.hasContent(strFabricFinishWoven)) {
						StringBuffer buff = new StringBuffer();
						StringTokenizer strTokenizer = new StringTokenizer(strFabricFinishWoven,"|~*~|");
						while (strTokenizer.hasMoreTokens()) {
						String strFinishWoven = (String) strTokenizer.nextToken();
						if (FormatHelper.hasContent(strFinishWoven)) {
						String woven = parentLink.getFlexType().getAttribute(cvFabricFinishWoven).getAttValueList().get(strFinishWoven, sapCode);
						buff.append(woven);
						buff.append(",");
						
						}
					}
					String strBuff = buff.substring(0,buff.length() - 1);
					bomPrdBOMComponent.setFabricFinishWoven(strBuff);
					}
					 else{
					 
					   bomPrdBOMComponent.setFabricFinishWoven("");
					    
					 }
					  if(debug){ LCSLog.debug("strFabricFinishWoven 1 == "+bomPrdBOMComponent.getFabricFinishWoven());}
					// Parts  
					  strParts = (String) parentLink.getValue(cvParts);
				    if(debug){ LCSLog.debug("strParts 1 == "+strParts);}

					if(FormatHelper.hasContent(strParts)) {
						StringBuffer buff = new StringBuffer();
						StringTokenizer strTokenizer = new StringTokenizer(strParts,"|~*~|");
						while (strTokenizer.hasMoreTokens()) {
						String stringParts = (String) strTokenizer.nextToken();
						if (FormatHelper.hasContent(stringParts)) {
						String parts = parentLink.getFlexType().getAttribute(cvParts).getAttValueList().get(stringParts, sapCode);
						buff.append(parts);
						buff.append(",");
						
						}
					}
					String strBuff = buff.substring(0,buff.length() - 1);
					bomPrdBOMComponent.setParts(strBuff);
					}
					 else{
					 
					   bomPrdBOMComponent.setParts("");
					    
					 }
					  if(debug){ LCSLog.debug("strParts == "+bomPrdBOMComponent.getParts());}
					  
					  
					  
					  
				//End Added code kiran Malali-29-09-2013	 
					// -- Fetching COMSUMPTION from BOMLink --
					  
					  if(materialObj.getFlexType().getFullNameDisplay().contains("Apparel")) {
						  Object childLinkConsumptionValue = childLink.getValue(quantity);
						  Object parentLinkConsumptionValue = parentLink.getValue(quantity);
						  
						  //System.out.println("materialObj - "  + materialObj.getName());
						  //System.out.println("childLinkConsumptionValue raw value = " + childLinkConsumptionValue);
						  //System.out.println("parentLinkConsumptionValue raw value = " + parentLinkConsumptionValue);
						  
						  float consumption = 0.0f;

						  if (childLinkConsumptionValue instanceof Number) {
						      float child = ((Number) childLinkConsumptionValue).floatValue();
						      if (Math.abs(child) > 0.000001f) {
						    	  //System.out.println("child consumption will be set !!");
						          consumption = child;
						      }
						  }

						  if (consumption == 0.0f && parentLinkConsumptionValue instanceof Number) {
						      float parent = ((Number) parentLinkConsumptionValue).floatValue();
						      if (Math.abs(parent) > 0.000001f) {
						    	  //System.out.println("parent consumption will be set !!");
						          consumption = parent;
						      }
						  }
						  
						  if(consumption == 0.0f) {
							  //System.out.println("consumption will be set to 0.0f !!");
						  }

						  bomPrdBOMComponent.setConsumption(consumption);

						  
					  } 
					  
					  /*
					float childConsumption = ((Double)childLink.getValue(quantity)).floatValue();
					if (!(childConsumption == 0.0))
					{
						floatComsumption = childConsumption;
					}
					
					bomPrdBOMComponent.setConsumption(floatComsumption);
					if(debug){ LCSLog.debug("floatComsumption == "+floatComsumption);}
				*/
					
					// -- Fetching MATERIAL-UOM from MaterialObject --
					strMaterialUOM = CrystalFetchSAPCode.fetchSAPCode(materialObj,unitOfMeasure);
					if(!FormatHelper.hasContent(strMaterialUOM)) {
						strMaterialUOM = "";
					}
					bomPrdBOMComponent.setMaterialUOM(strMaterialUOM);
					if(debug){ LCSLog.debug("strMaterialUOM == "+strMaterialUOM);}
					
					//Destination
					String strDestination = (String) parentLink.getValue(Destination);
					if(strDestination != null && FormatHelper.hasContent(strDestination)) {
						StringBuffer buff = new StringBuffer();
						StringTokenizer strTokenizer = new StringTokenizer(strDestination,"|~*~|");
						while (strTokenizer.hasMoreTokens()) {
						String str = (String) strTokenizer.nextToken();
						if (FormatHelper.hasContent(str)) {
						String Destination1 = parentLink.getFlexType().getAttribute(Destination).getAttValueList().get(str, sapCode);
						//buff.append(Destination1);
						if (Destination1 != null) {
						    buff.append(Destination1);
						} else {
						    buff.append(""); // or log a warning
						}
						buff.append(",");
						
						}
					}
					//String strBuff = buff.substring(0,buff.length() - 1);
					//NOTE - buff.substring(0, buff.length() - 1) ==> Will throw StringIndexOutOfBoundsException if buff.length() is 0 (happens if tokens exist but all were empty after filtering).
					String strBuff = buff.length() > 0 ? buff.substring(0, buff.length() - 1) : "";
					bomPrdBOMComponent.setDestination(strBuff);
					}
					 else{
					   bomPrdBOMComponent.setDestination("");
					 }
					
					//Diameter
					//This is the future requirement already done, if it is needed on production just comment it in.
					//This is already working on Test but not on production.
					//Because on test cvdiameter exists at BOM level but on production it does not exists
					//so for test below code is active but for production below code is inactive
					
					String strDiameter = (String) parentLink.getValue(cvDiameter);
					if(FormatHelper.hasContent(strDiameter)) {
						StringBuffer buff = new StringBuffer();
						StringTokenizer strTokenizer = new StringTokenizer(strDiameter,"|~*~|");
						while (strTokenizer.hasMoreTokens()) {
						String str = (String) strTokenizer.nextToken();
						if (FormatHelper.hasContent(str)) {
						String Diameter1 = parentLink.getFlexType().getAttribute(cvDiameter).getAttValueList().get(str, sapCode);
						buff.append(Diameter1);
						buff.append(",");
						
						}
					}
					String strBuff = buff.substring(0,buff.length() - 1);
					bomPrdBOMComponent.setDiameter(strBuff);
					}
					 else{
					 
					   bomPrdBOMComponent.setDiameter("");
					    
					 }
					
					
					// -- Fetching PLACEMENT from BOMLink --
					/*placement = (String)childLink.getValue(partName);
					if(!FormatHelper.hasContent(placement)) {
						placement = "";
					}*/
					bomPrdBOMComponent.setPlacement(placement);
					if(debug){ LCSLog.debug("placement == "+placement);}
					//LCSSupplierMaster  supMaster = bomLink.getSupplier();
					// -- If Supplier Master is null then skip the loop..
					
					// -- Fetching 
					LCSSupplier supplier = (LCSSupplier)VersionHelper.latestIterationOf(supMaster); 
					if(debug){ LCSLog.debug("supplier == "+supplier.getName());}
					if(supMaster != null)
					{
						LCSMaterialSupplier matSupplier =LCSMaterialSupplierQuery
						.findMaterialSupplier(materialMaster, supMaster);
						
						if(debug){ LCSLog.debug("materialObj == "+materialObj.getName());}
						//String styleStatus = (String)product.getValue("cvStyleStatus");
						
					}
				}
			}				
		}
		
		materialData.add(bomPrdBOMComponent);
		materialData.add(error);
		materialData.add(errorMsg);
		strColorCode = "";
		materialIDInt = BigInteger.ZERO;
		floatComsumption = (float)0.0;
		strMaterialUOM = "";
		
		return materialData;
	}
	/**
	 * This method is replace Latin characters to equal English characters and also
	 * replace ACUTE ACCENT (U+00B4) to APOSTROPHE (U+0027)
	 */
	private static String sanitizeString(String input) {
	    if (input == null) {
	        return ""; // sometime we may get null rather then "", thus empty string is safest for XML
	    }
		String normalized = Normalizer.normalize(input, Normalizer.Form.NFD);
		String accentRemoved = normalized.replaceAll("\\p{InCombiningDiacriticalMarks}+", "");
		return accentRemoved.replaceAll("�", "'");
	}
}

