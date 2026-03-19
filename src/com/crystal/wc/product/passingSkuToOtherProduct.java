package com.crystal.wc.product;

import com.lcs.wc.util.VersionHelper;
import com.lcs.wc.foundation.LCSQuery;
import com.lcs.wc.product.LCSSKU;
import com.lcs.wc.season.LCSSeason;
import com.lcs.wc.season.LCSSeasonLogic;
import com.lcs.wc.product.LCSProduct;
import wt.method.RemoteAccess;
import wt.method.RemoteMethodServer;
import wt.util.WTException;
import wt.vc.Versioned;	

public class passingSkuToOtherProduct implements RemoteAccess {
	@SuppressWarnings("rawtypes")
	public static void main(String[] args) {
		try {
			RemoteMethodServer server = RemoteMethodServer.getDefault();

			server.setUserName("wcadmin");
			server.setPassword("cryst4lfl3x2015.");
			
			String arg3 = args[2];
			String arg4 = args[3];
			String arg5 = args[4];
			
			Class[] argTypes = { String.class, String.class, String.class};
			Object[] args1 = { arg3, arg4, arg5};   
			//THIS .invoke IS UNABLE TO INVOKE REMOTE METHOD; NESTED EXEMPTION -> NO SUCH METHOD EXEPTION
			server.invoke("execute", "com.crystal.wc.product.passingSkuToOtherProduct", null, argTypes, args1);

		} catch (java.rmi.RemoteException rex) {
			rex.printStackTrace();
		} catch (java.lang.reflect.InvocationTargetException iex) {
			iex.printStackTrace();
		} 
	}


	@SuppressWarnings("static-access")
	public static void execute(String seasonBranchId, String skuBranchID, String level) throws WTException {
		System.out.println("level --->"+level);
		if ("product".equalsIgnoreCase(level)) {
			executeProduct(seasonBranchId, skuBranchID);
			return;
		}
		
		//Line 1 
		try {
			LCSSeason season = (LCSSeason)VersionHelper.latestIterationOf((Versioned)LCSQuery.findObjectById("VR:com.lcs.wc.season.LCSSeason:" + seasonBranchId));
			System.out.println("SEASON: " + season.getName());
			//Line 2
			LCSSKU sku= (LCSSKU)LCSQuery.findObjectById("VR:com.lcs.wc.product.LCSSKU:" + skuBranchID);
			System.out.println("skuName: " + sku.getName());


			//Line 3
			LCSSeasonLogic logic = new LCSSeasonLogic();
			logic.addSKU(sku, season);
		} catch(Exception e) {
			e.printStackTrace();
		}

	} 
	public static void executeProduct(String seasonBranchId, String productBranchID) throws WTException {
	
		
		//Line 1 
		try {
			LCSSeason season = (LCSSeason)VersionHelper.latestIterationOf((Versioned)LCSQuery.findObjectById("VR:com.lcs.wc.season.LCSSeason:" + seasonBranchId));
			System.out.println("SEASON: " + season.getName());
			//Line 2
			LCSProduct product=(LCSProduct)(VersionHelper.latestIterationOf((LCSProduct)LCSQuery.findObjectById("VR:com.lcs.wc.product.LCSProduct:" + productBranchID)));
			System.out.println("productName: " + product.getName());


			//Line 3
			LCSSeasonLogic logic = new LCSSeasonLogic();
			logic.addProduct(product, season);
		} catch(Exception e) {
			e.printStackTrace();
		}

	}







}


