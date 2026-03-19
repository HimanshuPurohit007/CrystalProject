package com.crystal.wc.interfaces.outbound.webservices.product.m7process;

import java.util.Iterator;
import java.util.Vector;

import com.lcs.wc.client.web.FlexTypeGenerator;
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
import com.lcs.wc.util.DownloadURLHelper;
import com.lcs.wc.util.FormatHelper;
import com.lcs.wc.util.LCSLog;
import com.lcs.wc.util.LCSProperties;
import com.lcs.wc.util.VersionHelper;

import wt.fc.PersistenceHelper;
import wt.method.RemoteAccess;
import wt.method.RemoteMethodServer;
import wt.part.WTPartMaster;
import wt.util.WTException;

public class setKeywordOnM7Task implements RemoteAccess {

	private static String username = "";
	private static String password = "";
	private static String productBOflexpath = "";
	private static String productPerRequest = "";
	private static int noOfProductPerRequest = 0;
	private static String splObjectId = "";
	private static String action = "";
	private static String productFlexType = "";
	private static String transactionId = "";
	private static String objectId = "";

	static {
		try {

			username = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.PLMproductS4.username").trim();
			password = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.PLMproductS4.password").trim();
			action = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.product.action").trim();
			transactionId = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.product.transactionId")
					.trim();
			objectId = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.product.objectId").trim();
			productFlexType = LCSProperties
					.get("com.crystal.wc.interfaces.outbound.webservices.product.productFlexType").trim();
			productBOflexpath = LCSProperties
					.get("com.crystal.wc.interfaces.outbound.webservices.product.productBOflexpath").trim();
			productPerRequest = LCSProperties
					.get("com.crystal.wc.interfaces.outbound.webservices.product.productPerRequest").trim();
		} catch (Exception exp) {
			exp.printStackTrace();
		}
	}

	public static void main(String[] args) {
		try {

			RemoteMethodServer server = RemoteMethodServer.getDefault();

			server.setUserName("wcadmin");
			server.setPassword("cryst4lfl3x2015.");
			Class[] argTypes = { String.class };
			Object[] args1 = { args[0] };
			server.invoke("execute1",
					"com.crystal.wc.interfaces.outbound.webservices.product.m7process.setKeywordOnM7Task", null,
					argTypes, args1);

		} catch (java.rmi.RemoteException rex) {
			rex.printStackTrace();
		} catch (java.lang.reflect.InvocationTargetException iex) {
			iex.printStackTrace();
		}

	}

	// how it will pass without clicking product at UI
	public static LCSProduct findProductByName(String name) throws WTException {
		FlexType productAGType;
		productAGType = FlexTypeCache.getFlexTypeFromPath("Product\\Apparel");
		if (!FormatHelper.hasContent(name)) {
			return null;
		}
		LCSProduct productRevA = null;
		PreparedQueryStatement statement = new PreparedQueryStatement();
		statement.appendFromTable("LCSProduct");
		statement.appendSelectColumn(new QueryColumn("LCSProduct", "branchIditerationInfo"));
		statement.appendSelectColumn(new QueryColumn("LCSProduct", "idA2A2"));
		statement.addPossibleSearchCriteria(
				new QueryColumn("LCSProduct", productAGType.getAttribute("productName").getVariableName()), name,
				false);
		// wanna see output of this line

		FlexTypeGenerator flexg = new FlexTypeGenerator();
		flexg.setScope("PRODUCT"); // what is scope?
		flexg.setLevel("PRODUCT");

		statement.appendFromTable(FlexType.class);
		statement.appendJoin(new QueryColumn(LCSProduct.class, // output of statement?
				"flexTypeReference.key.id"), new QueryColumn(FlexType.class, "thePersistInfo.theObjectIdentifier.id"));

		SearchResults results = null;
		results = LCSQuery.runDirectQuery(statement);

		if (results != null && results.getResultsFound() > 0) {
			Iterator prodIter = results.getResults().iterator();
			while (prodIter.hasNext()) {
				FlexObject prodFO = (FlexObject) prodIter.next();

				productRevA = (LCSProduct) LCSQuery
						.findObjectById("OR:com.lcs.wc.product.LCSProduct:" + prodFO.getString("LCSPRODUCT.IDA2A2"));

				productRevA = (LCSProduct) VersionHelper.getVersion((WTPartMaster) productRevA.getMaster(), "A");

			}
		} else {
			System.out.println("Product Name is not available ===::" + name);
		}
		return productRevA;
	}

	public static void execute1(String prodName) {
		try {

			String username = "";
			String password = "";

			String requestId = "";
			double transId = 0.0;
			FlexObject flexBoObject = null;
			String flexBoObjectID = "";
			LCSSeasonProductLink splObject = null;
			LCSProduct productARevObj = null;
			LCSSKU skuSeasonObj = null;
			ProductBOM plmProductBomData = null;
			PLMProductRow[] productColorDataBean = new PLMProductRow[1];
			ProductBOM[] plmProductBOMBean = new ProductBOM[1];
			int count = 0;

			LCSLifecycleManaged boObject = new LCSLifecycleManaged();
			// fetching Business Object with status pending for Product Interface using
			// ProductBusiness object Flextypepath.
			Vector<?> boList = getBOCollection(productBOflexpath);
			int k = boList.size();

			Iterator<?> iter = boList.iterator();

			while (iter.hasNext()) // For each BO Object
			{
				// Getting the life cycle managed object for the corresponding BO
				flexBoObject = (FlexObject) iter.next();
				flexBoObjectID = "OR:com.lcs.wc.foundation.LCSLifecycleManaged:"
						+ flexBoObject.getData("LCSLifecycleManaged.IDA2A2");
				;
				boObject = (LCSLifecycleManaged) LCSQuery.findObjectById(flexBoObjectID);

				LCSLog.debug("##boObject details##" + boObject);

				// Fetching the Transaction id and Request id
				transId = (Double) boObject.getValue(transactionId);

				splObjectId = Long.toString(Math.round((Double) boObject.getValue(objectId)));
				// forming SeasonProductLink object
				splObject = (LCSSeasonProductLink) LCSQuery
						.findObjectById("OR:com.lcs.wc.season.LCSSeasonProductLink:" + splObjectId);

				if (splObject != null) {

					Long longTxn = (new Double(transId)).longValue();
					transactionId = Long.toString(longTxn);
					Long transactionId = (long) transId;
					// Fetch the request id only for a fresh batch of BO per request
					if (count == 0) {
						requestId = PersistenceHelper.manager
								.getNextSequence(com.lcs.wc.sequences.FlexSequence10.class);
					}
					String productAction = (String) boObject.getValue(action);
					String productType = (String) boObject.getValue(productFlexType);
					boObject.setValue("cvRequestId", requestId);

					username = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.PLMproductS4.username")
							.trim();
					password = LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.PLMproductS4.password")
							.trim();

					LCSProduct product = findProductByName(prodName);
					System.out.println("product===============" + product);
					if (product != null) {

						CrystalProductRowBeanDataSet productData = new CrystalProductRowBeanDataSet();
						productColorDataBean = productData.productDataToBean(null, product, null, transactionId,
								productAction, productType);
						plmProductBomData = new ProductBOM(productColorDataBean, null);
						plmProductBOMBean[count] = plmProductBomData;
						count++;
					}

					if (count >= 0) {

						try {
							// The service locator details are present in the
							Out_PLMProductBOMServiceLocator loc = new Out_PLMProductBOMServiceLocator();
							com.crystal.wc.interfaces.outbound.webservices.product.m7process.ProductBOMReplicar_OutBindingStub stub;
							// The connecting port and stub details.
							LCSLog.debug("******************" + loc.getHTTP_Port());
							String[] checkURL = DownloadURLHelper.getBaseURL().split(":");

							if (checkURL[0].equalsIgnoreCase("http")) {
								LCSLog.debug("Request is processed from HTTP Port");
								stub = (ProductBOMReplicar_OutBindingStub) loc.getHTTP_Port();
							} else {
								LCSLog.debug("Request is processed from HTTPS Port");
								stub = (ProductBOMReplicar_OutBindingStub) loc.getHTTP_Port();
							}
							stub.setUsername(username);
							stub.setPassword(password);
							System.out.println("M7 Process is Run ----3 ");

							try {
								stub.productBOMReplicar_Async(plmProductBomData);
							} catch (Exception e) {
								e.printStackTrace();
							}

							boObject.setValue("cvStatus", "Success");
							boObject = LCSLifecycleManagedHelper.service.saveLifecycleManaged(boObject);
							count = 0;

						} catch (Exception e) {
							boObject = LCSLifecycleManagedHelper.service.saveLifecycleManaged(boObject);
							count = 0;
							e.printStackTrace();
						}
					}
				}

			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	private static Vector<?> getBOCollection(String flexTypeHierarchy) throws WTException {

		LCSLog.debug("##START: getBOCollection##");

		FlexType flextype = FlexTypeCache.getFlexTypeFromPath(flexTypeHierarchy);
		String statusDBColName = flextype.getAttribute("cvStatus").getVariableName();
		PreparedQueryStatement pqs = new PreparedQueryStatement();
		pqs.appendFromTable(LCSLifecycleManaged.class);
		pqs.appendSelectColumn(new QueryColumn(LCSLifecycleManaged.class, "thePersistInfo.theObjectIdentifier.id"));
		pqs.appendCriteria(new Criteria(new QueryColumn(LCSLifecycleManaged.class, statusDBColName), "?", "="),
				"pending");
		if (flextype != null) {
			String id = String.valueOf(flextype.getPersistInfo().getObjectIdentifier().getId());
			pqs.appendAnd();
			pqs.appendCriteria(
					new Criteria(new QueryColumn(LCSLifecycleManaged.class, "flexTypeReference.key.id"), "?", "="),
					new Long(id));
		}
		pqs.setDistinct(true);
		System.out.println("M7 Process is Run ----2 ");
		SearchResults searchResult = LCSQuery.runDirectQuery(pqs);
		Vector<?> results = searchResult.getResults();

		LCSLog.debug("##END: getBOCollection##");

		return results;

	}
}
