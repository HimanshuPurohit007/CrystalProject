package com.crystal.wc.product;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.System.Logger.Level;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import javax.imageio.ImageIO;

import com.ibm.icu.text.SimpleDateFormat;
import com.lcs.wc.client.web.FlexTypeGenerator;
import com.lcs.wc.color.LCSColor;
import com.lcs.wc.color.LCSColorLogic;
import com.lcs.wc.db.FlexObject;
import com.lcs.wc.db.PreparedQueryStatement;
import com.lcs.wc.db.QueryColumn;
import com.lcs.wc.db.SearchResults;
import com.lcs.wc.flexbom.FlexBOMLink;
import com.lcs.wc.flexbom.FlexBOMPart;
import com.lcs.wc.flexbom.LCSFlexBOMQuery;
import com.lcs.wc.flextype.FlexType;
import com.lcs.wc.flextype.FlexTypeCache;
import com.lcs.wc.foundation.LCSQuery;
import com.lcs.wc.product.LCSProduct;
import com.lcs.wc.product.LCSSKU;
import com.lcs.wc.product.LCSSKUQuery;
import com.lcs.wc.product.ProductHeaderQuery;
import com.lcs.wc.sourcing.LCSSourcingConfig;
import com.lcs.wc.sourcing.LCSSourcingConfigQuery;
import com.lcs.wc.specification.FlexSpecQuery;
import com.lcs.wc.specification.FlexSpecification;
import com.lcs.wc.util.FormatHelper;
import com.lcs.wc.util.VersionHelper;
import org.apache.log4j.Logger;

import wt.method.RemoteAccess;
import wt.method.RemoteMethodServer;
import wt.part.WTPartMaster;
import wt.util.WTException;

public class CrystalColorsToEcommerce implements RemoteAccess {
	

	public static Logger imageLog = CrystalLogger.getLogger("EcommersImages", "imageLogs", Level.INFO);
	
	@SuppressWarnings("rawtypes")
	public static void main(String[] args) {
		try {

			RemoteMethodServer server = RemoteMethodServer.getDefault();

			server.setUserName("wcadmin");
			server.setPassword("cryst4lfl3x2015.");
			Class[] argTypes = { String.class };
			Object[] args1 = { args[0] };
			server.invoke("execute1", "com.crystal.wc.product.CrystalColorsToEcommerce", null, argTypes, args1);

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

			LCSProduct product = findProductByName(prodName);
			System.out.println("product===============" + product);
			execute(product);

		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public static void execute(LCSProduct prodName) throws WTException {
		CrystalColorsToEcommerce utility = new CrystalColorsToEcommerce();
		// CrystalColorsToEcommerce??
		if (prodName != null) {
			try {
				utility.process(prodName);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} // utility??
		try {
			CrystalColorsToEcommerce obj = new CrystalColorsToEcommerce();
			obj.sftpApp();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public void sftpApp() {
		String arr[] = { "cmd.exe", "/K", "Start", "E:\\ptc\\Windchill_10.1\\Windchill\\codebase\\sftpApp.bat" };
		try {
			Runtime.getRuntime().exec(arr);
			System.out.println("files copied ===============");
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	public static void process(LCSProduct product) throws IOException {
		if (product != null) {
			System.out.println("product name :: " + product.getName());
		}

		try {
			if (product != null) {
				CrystalColorsToEcommerce utility = new CrystalColorsToEcommerce();
				String sector = (String) product.getValue("cvSector");
				String brand = (String) product.getValue("cvBrand");
				Collection<LCSSKU> allSKUs = null;
				try {
					ProductHeaderQuery productQueryHeader = new ProductHeaderQuery();

					allSKUs = productQueryHeader.findSKUs(product, null, null, false);
				} catch (Exception e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
				ArrayList colorNameList = new ArrayList();
				for (final LCSSKU skuObject : allSKUs) {

					Object attValue = skuObject.getValue("color");
					if (attValue instanceof LCSColor) {
						LCSColor colorObj = (LCSColor) attValue;
						String colorName = colorObj.getName() != null ? colorObj.getName() : "";
						colorNameList.add(colorName);
					}
				}
				if (FormatHelper.hasContent(sector) && ("vestuarioPlano".equalsIgnoreCase(sector)
						|| "vestuarioPunto".equalsIgnoreCase(sector) || "seamless".equalsIgnoreCase(sector))) {
					LCSSourcingConfigQuery sQuery = new LCSSourcingConfigQuery();
					Collection sources = sQuery.getSourcingConfigForProduct((WTPartMaster) product.getMaster());
					LCSSourcingConfig config = null;
					FlexSpecification spec = null;
					if (sources != null && sources.size() > 0) {
						Iterator srcItr = sources.iterator();
						while (srcItr.hasNext()) {
							config = (LCSSourcingConfig) srcItr.next();
							if (config != null) {
								FlexSpecQuery fQuery = new FlexSpecQuery();
								Collection<FlexObject> specs = fQuery.findExistingSpecs(product, null, config)
										.getResults();
								if (specs != null && specs.size() > 0) {

									for (FlexObject obj : specs) {

										spec = (FlexSpecification) LCSQuery
												.findObjectById("VR:com.lcs.wc.specification.FlexSpecification:"
														+ obj.getString("FLEXSPECIFICATION.BRANCHIDITERATIONINFO"));
										if (spec != null) {
											System.out.println("spec name == " + spec.getName());
											String specType = (String) spec.getValue("cvSpecType");
											if (FormatHelper.hasContent(specType)
													&& "inspection".equalsIgnoreCase(specType)) {
												break;
											} else {
												spec = null;
											}
										}

									}

								}
								if (spec != null) {
									break;
								}
							}
						}
					}
					if (spec != null) {

						// App appObj = new App();
						Collection allBOMs = new LCSFlexBOMQuery().findBOMPartsForOwner(product, null, "MAIN", spec);

						System.out.println("allBoms----------?" + allBOMs);
						if (allBOMs != null && allBOMs.size() > 0) {
							Iterator itr = allBOMs.iterator();
							FlexBOMPart bom = (FlexBOMPart) itr.next();
							// System.out.println("allBoms----------?"+bom.get);
							if (bom != null) {
								Map bomLinks = sectionDataSorted(bom, "fabric");
								if (bomLinks == null || bomLinks.size() < 1) {
									bomLinks = sectionDataSorted(bom, "yarns");
								}
								if (bomLinks != null && bomLinks.size() > 0) {
									Set keySet = bomLinks.keySet();
									List sortedList = new ArrayList();
									sortedList.addAll(keySet);
									Collections.sort(sortedList);
									String firstKey = "";
									if (sortedList.size() > 0) {
										firstKey = (String) sortedList.get(0);
									}
									FlexBOMLink link1 = (FlexBOMLink) bomLinks.get(firstKey);
									Collection linksDimension = LCSFlexBOMQuery.getAllLinksForBranch(link1);
									Iterator linkItr = linksDimension.iterator();
									while (linkItr.hasNext()) {
										FlexBOMLink dimLink = (FlexBOMLink) linkItr.next();
										LCSColor color1 = null;

										if (":SKU".equalsIgnoreCase(dimLink.getDimensionName())) {
											String colorDimId = dimLink.getDimensionId();
											String dimensionId = colorDimId.substring(
													colorDimId.indexOf("SKU:wt.part.WTPartMaster:") + 25,
													colorDimId.length());

											WTPartMaster skuMaster = (WTPartMaster) LCSQuery
													.findObjectById("OR:wt.part.WTPartMaster:" + dimensionId);
											// LCSSKU skuObj =
											// (LCSSKU)LCSProductQuery.findObjectById("VR:com.lcs.wc.product.LCSSKU:"
											// +dimensionId);
											LCSSKU skuObj = (LCSSKU) VersionHelper.latestIterationOf(skuMaster);
											LCSSKU colorway = (LCSSKU) LCSSKUQuery.findObjectById(
													"VR:com.lcs.wc.product.LCSSKU:" + skuObj.getBranchIdentifier());
											colorway = (LCSSKU) VersionHelper.latestIterationOf(colorway.getMaster());

											Object value = colorway.getValue("color");
											if (value instanceof LCSColor) {
												color1 = (LCSColor) value;

											}
										}
										LCSColor color = dimLink.getColor();

										if (color != null) {
											String colorName = color.getName().toString();
											String Color1Name = color1.getName().toString();
											// RGB values
											String hexValue = color.getColorHexidecimalValue();

											LCSColorLogic logic = new LCSColorLogic();
											String redString = null;
											String greenString = null;
											String blueString = null;
											if (hexValue != null) {
												int redInt = logic.toDex(hexValue.substring(0, 2)); // ????????
												int greenInt = logic.toDex(hexValue.substring(2, 4));
												int blueInt = logic.toDex(hexValue.substring(4, 6));

												redString = Integer.toString(redInt);
												greenString = Integer.toString(greenInt);
												blueString = Integer.toString(blueInt);

												// *****************************************
												FlexType colorType = color.getFlexType();
												Double colorCodeDoubleValue = (Double) color1.getValue("cvColorCode");

												String colorCode = String.format("%.0f", colorCodeDoubleValue);

												Double styleNumberDoubleValue = (Double) product
														.getValue("cvStyleNumber");
												String styleNumber = String.format("%.0f", styleNumberDoubleValue);

												// int colorCode = Integer.valueOf(colorCodeDoubleValue);

												String destImgName = styleNumber + "-" + colorCode;

												String typePAth = colorType.getFullName();
												System.out.println("-----TYPE PATH Above Pattern----> " + typePAth);
												if (typePAth.contains("Pattern")) {
													// copy the image on req path
													String imagePath = (String) color.getThumbnail();

													if (FormatHelper.hasContent(imagePath)) {
														String imgName = imagePath.substring(
																imagePath.lastIndexOf("/") + 1, imagePath.length());
														imagePath = "E:\\ptc\\Windchill_10.1\\Windchill\\codebase\\images\\"
																+ imgName;

														if (FormatHelper.hasContent(imagePath)) {
															copyImage(imagePath, destImgName, color.getName(), brand);

															// appObj.setFileNames(destImgName);
															// ftpProtocolMethod (imagePath, destImgName);
														} else {
															System.out.println("No Image Path recieved..!!");
														}
													}
												} else {
													System.out.println("colorNameList------>" + colorNameList);
													String basePath = "E://ECommerceImages//" + brand;
													if (colorNameList.contains(Color1Name)) {
														String desinerName = color1.getValue("cvDesignerColorName")
																.toString();
														destImgName = desinerName + "-" + colorCode;
														basePath = basePath + "//Solidos//";
													} else {
														basePath = basePath + "//Especificos//";
													}

													Color c1 = new Color(redInt, greenInt, blueInt);
													int width = 250;
													int height = 250;
													BufferedImage img = new BufferedImage(width, height,
															BufferedImage.TYPE_INT_RGB);
													Graphics2D g = img.createGraphics();
													g.setColor(c1);
													g.fillRect(0, 0, width, height);
													g.dispose();

													File file = new File(basePath + destImgName + ".png");
													ImageIO.write(img, "png", file);
													String nm = "Images_";
													String currentDate = new SimpleDateFormat("yyyyMMdd")
															.format(new java.util.Date());
													String fileName = "E://ECommerceImages//" + nm + currentDate
															+ ".txt";

													String content = destImgName + ".png" + ",";

													// Call the method to create the text file
													createTextFile(fileName, content);
												}
											} else {
												copyImage("E://ECommerceImages//noImageAvailable.jpg",
														String.valueOf(product.getValue("cvStyleNumber"))
																+ color.getName(),
														color.getName(), "");

											}
										}

									}
								}

							}
						}

					}

					if (brand != null) {

					}
				}

			}
		} catch (WTException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public static void createTextFile(String fileName, String content) {
		try {
			// Create FileWriter and close immediately to create an empty file
			FileWriter fileWriter = new FileWriter(fileName);

			// Write the content to the file
			fileWriter.write(content);

			// Close the FileWriter
			fileWriter.close();

			System.out.println("Text file '" + fileName + "' created successfully.");
		} catch (IOException e) {
			System.err.println("Error creating the text file: " + e.getMessage());
		}
	}

	public static void copyImage(String srcImage, String destImgName, String colorName, String brand) { // ????????????????
		try {
			File sourceFile = new File(srcImage);
			colorName = colorName.replaceAll(" ", "");
			File destinationFile = new File("E://ECommerceImages//" + brand + "//Especificos//" + destImgName + ".png");
			FileInputStream fileInputStream = new FileInputStream(sourceFile);
			FileOutputStream fileOutputStream = new FileOutputStream(destinationFile);
            imageLog.info("Destination Image -----> "+destImgName);
			int bufferSize;
			byte[] bufffer = new byte[512];
			while ((bufferSize = fileInputStream.read(bufffer)) > 0) {
				fileOutputStream.write(bufffer, 0, bufferSize);
			}
			fileInputStream.close();
			fileOutputStream.close();
		} catch (Exception ex) {
			System.out.println("error while copying image");
			ex.printStackTrace();

		}

	}

	// *****************************************************************************

	public static HashMap sectionDataSorted(FlexBOMPart bomPart, String section) throws WTException {
		Collection bomLinks = new LCSFlexBOMQuery().getAllFlexBOMLinks(bomPart, null, null, null, null, null);

		HashMap hm = new HashMap();
		Iterator iter11 = bomLinks.iterator();
		while (iter11.hasNext()) {
			FlexBOMLink link = (FlexBOMLink) iter11.next();
			String sectionKey = (String) link.getValue("section");
			String sortingNum = String.valueOf(link.getSortingNumber());
			if (sectionKey.equals(section) && link.getOutDate() == null && !link.isDropped()
					&& link.getMasterBranchId() == 0 && !FormatHelper.hasContent(link.getDimensionName())) {
				hm.put(sortingNum, link);

			}
		}
		return hm;
	}

}
