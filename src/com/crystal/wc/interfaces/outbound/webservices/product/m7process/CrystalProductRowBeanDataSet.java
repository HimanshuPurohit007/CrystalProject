package com.crystal.wc.interfaces.outbound.webservices.product.m7process;

import wt.part.WTPartMaster;
import wt.util.WTException;
import wt.util.WTPropertyVetoException;
import java.util.Map;
import java.util.*;

import com.crystal.wc.interfaces.outbound.webservices.util.CrystalFetchSAPCode;
import com.lcs.wc.db.FlexObject;
import com.lcs.wc.db.SearchResults;
import com.lcs.wc.product.LCSProduct;
import com.lcs.wc.product.LCSSKU;
import com.lcs.wc.season.LCSSeason;
import com.lcs.wc.season.LCSSeasonProductLink;
import com.lcs.wc.sizing.SizingQuery;
import com.lcs.wc.util.FormatHelper;
import com.lcs.wc.util.LCSLog;
import com.lcs.wc.util.LCSProperties;
import com.lcs.wc.util.VersionHelper;
import com.lcs.wc.season.LCSSeasonQuery;
import com.lcs.wc.util.LCSException;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

import com.lcs.wc.carewash.CareWashManager;
import com.lcs.wc.client.ClientContext;
import java.util.Locale;
import com.lcs.wc.season.LCSSeasonQuery;

/**
 * CrystalProductRowBeanDataSet.java This class file will helps to set the
 * Product Bean data to PI and It has calling methods from different classes and
 * Below shown Calling classes,Methods details
 * CrystalFetchSAPCode.fetchSAPCodeWithCaps()-We have to pass the productObject
 * and key name of the attribute. CrystalFetchSAPCode.fetchSAPCode()-We have to
 * pass the product object and Key name of the attribute
 * CrystalProductRowColorsBeanSet.salesColorCodeDat()- we have to pass link
 * object to get the Sales colorcodes Here is the process to send FlexPLM data
 * to PI based on the attribute mapping to PI. using WSDL we will get the
 * attribute definition and Based on the attribute definition and PI rules we
 * are sending the FlexPLM data to PI.
 *
 */
public class CrystalProductRowBeanDataSet {

	private static Boolean debug = LCSProperties
			.getBoolean("com.crystal.wc.interfaces.outbound.webservices.product.debug");

	// XMl Data

	private String xmlKeyWord = "";
	private String xmlStyleName = "";

	// Product Attributes.
	private static String FLEX_ATT_PRODUCT_KEYWORD = "cvKeywords";
	private static String FLEX_ATT_PRODUCT_STYLE_NAME = "cvStyleName";

	static {
		try {
			LCSProperties.get("com.crystal.wc.interfaces.outbound.webservices.product.productBOflexpath");

		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * productDataToBean() This Method will helps to set the flexPLM product data to
	 * PLMProduct row bean And Currently all the data will go through based on the
	 * CrystalProcessor class. Here we have done only getting the data from flexPLM
	 * and Setting it to product bean.
	 * 
	 * @param spLink
	 * @param productObj
	 * @param skuSeason
	 * @param transId
	 * @param Event
	 * @param prodHierarchy
	 * @return productRowBean
	 * @throws WTException
	 * @throws WTPropertyVetoException
	 */
	public PLMProductRow[] productDataToBean(LCSSeasonProductLink spLink, LCSProduct productObj, LCSSKU skuSeason,
			Long transId, String Event, String prodHierarchy) throws WTException, WTPropertyVetoException {

		if (debug) {
			System.out.println("######Start of productDataToBean####");
		}

		int productRowCount = 0;
		int productRowDataCount = 1;

		PLMProductRow plmProductRowDataBean = new PLMProductRow();
		PLMProductRow[] productRowBean = new PLMProductRow[productRowDataCount];

		// String strLinkType=spLink.getSeasonLinkType();

		if (debug) {
			LCSLog.debug(
					">>xmlTransactionId>>" + xmlStyleName + ">>Event>>" + Event + ">>prodHierarchy>>" + prodHierarchy);
		}
		/**
		 * is product set logic implemented here. The business requirement for this
		 * attribute - If the isProduct set attribute is checked the we have to set the
		 * Item category group as "ERLA". else we have send the ItemCatGroup as Normal.
		 * 
		 */

		xmlKeyWord = (String) productObj.getValue(FLEX_ATT_PRODUCT_KEYWORD);
		if (FormatHelper.hasContent(xmlKeyWord)) {
			plmProductRowDataBean.setStyleName(xmlKeyWord);
		} else {
			plmProductRowDataBean.setStyleName("");
		}

		xmlStyleName = (String) productObj.getValue(FLEX_ATT_PRODUCT_STYLE_NAME);
		if (FormatHelper.hasContent(xmlStyleName)) {
			plmProductRowDataBean.setStyleName(xmlStyleName);
		} else {
			plmProductRowDataBean.setStyleName("");
		}

		productRowBean[productRowCount] = plmProductRowDataBean;
		productRowCount++;
		// }

		return productRowBean;
	}

}
