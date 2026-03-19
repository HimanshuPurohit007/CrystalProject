package com.crystal.wc.interfaces.outbound.webservices.product.m7process;


import wt.fc.WTObject;
import wt.part.WTPartMaster;
import wt.util.WTException;
import wt.util.WTPropertyVetoException;

import com.google.gwt.rpc.client.impl.RemoteException;
import com.lcs.wc.product.LCSProduct;
import com.lcs.wc.season.LCSSeason;
import com.lcs.wc.season.LCSSeasonProductLink;
import com.lcs.wc.season.LCSSeasonQuery;
import com.lcs.wc.sizing.ProdSizeCategoryToSeason;
import com.lcs.wc.sizing.ProductSizeCategory;
import com.lcs.wc.sizing.ProductSizeCategoryMaster;

import com.lcs.wc.util.LCSLog;
import com.lcs.wc.util.VersionHelper;

/**
 * CrystalSizeDefinitionOutboundProcessor
 * This class will helps to fetch the Product Size Definition data from flexPLM and pushes it to SAP system via PI middle-ware.
 * 
 * Author                      Date			Description	       	
 * veena.savadi@itcinfotech.com 08-05-3013   Version 1.0
 */

public class CrystalSizeDefinitionOutboundProcessor {
	
	
	/**
	 * This method is triggered on creation / update of Product Size Definition for Product.
	 * It fetches the required information from Size definition and then makes a call to Product Integration files to create a Product Interface logs
	 * business object.
	 * Post the BO creation the product processor fetches required fields from the business object 
	 * set it to the bean and push it to the PI interface using stub.
	 * @throws WTException
	 * @returns void
	 */
	
public static void createOrUpdateProductRow(WTObject obj) throws WTException{
		
	LCSLog.debug("Inside #### createOrUpdateProductRow{) #####" + obj.getClass());

	/*ProductSizeCategory psd = (ProductSizeCategory)obj;
	WTPartMaster productMaster = psd.getProductMaster();
	if(productMaster != null) {
	LCSProduct product = (LCSProduct)VersionHelper.latestIterationOf(productMaster);
	WTPartMaster seasonMaster = product.getSeasonMaster();
	LCSSeason currentSeason = (LCSSeason)VersionHelper.latestIterationOf(seasonMaster);
	LCSLog.debug("SEASON Name = "+currentSeason.getName());
	LCSSeasonProductLink spl = LCSSeasonQuery.findSeasonProductLink(product, currentSeason);
	CrystalProductOutboundSSP.createOrUpdateSeasonProductLinkOutboundEvent(spl);*/
	
	
	ProdSizeCategoryToSeason prdSzCatToSnObj = (ProdSizeCategoryToSeason)obj;
	LCSSeason currentSeason = (LCSSeason)VersionHelper.latestIterationOf(prdSzCatToSnObj.getSeasonMaster());
	
	ProductSizeCategory psd = (ProductSizeCategory)VersionHelper.latestIterationOf(prdSzCatToSnObj.getSizeCategoryMaster());
	LCSProduct product = (LCSProduct) VersionHelper.latestIterationOf(psd.getProductMaster());
	
	LCSSeasonProductLink spl = LCSSeasonQuery.findSeasonProductLink(product, currentSeason);
	CrystalProductOutboundSSP.createOrUpdateSeasonProductLinkOutboundEvent(spl);
	LCSLog.debug("END OF #### createOrUpdateProductRow{) #####");
	
			
}


}
