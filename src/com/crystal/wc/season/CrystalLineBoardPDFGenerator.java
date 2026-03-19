package com.crystal.wc.season;

import java.beans.PropertyVetoException;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import com.lcs.wc.client.web.ColorChipTableColumn;
import com.lcs.wc.client.web.MultiObjectTableColumn;
import com.lcs.wc.client.web.PDFGeneratorHelper;
import com.lcs.wc.client.web.TableColumn;
import com.lcs.wc.client.web.TableData;
import com.lcs.wc.client.web.TableDataUtil;
import com.lcs.wc.client.web.pdf.PDFContent;
import com.lcs.wc.db.Criteria;
import com.lcs.wc.db.FlexObject;
import com.lcs.wc.db.PreparedQueryStatement;
import com.lcs.wc.db.QueryColumn;
import com.lcs.wc.document.FileRenamer;
import com.lcs.wc.document.LCSDocument;
import com.lcs.wc.document.LCSDocumentHelper;
import com.lcs.wc.foundation.LCSQuery;
import com.lcs.wc.product.LCSProduct;
import com.lcs.wc.product.ProductHeaderQuery;
import com.lcs.wc.report.ColumnList;
import com.lcs.wc.season.LCSSeason;
import com.lcs.wc.season.LCSSeasonProductLink;
import com.lcs.wc.season.LineBoardPDFGenerator;
import com.lcs.wc.season.SeasonGroup;
import com.lcs.wc.season.SeasonGroupQuery;
import com.lcs.wc.season.SeasonProductLocator;
import com.lcs.wc.specification.FlexSpecQuery;
import com.lcs.wc.specification.FlexSpecification;
import com.lcs.wc.util.FileLocation;
import com.lcs.wc.util.FormatHelper;
import com.lcs.wc.util.LCSLog;
import com.lcs.wc.util.LCSProperties;
import com.lcs.wc.util.MOAHelper;
import com.lcs.wc.util.VersionHelper;
import com.lowagie.text.Chunk;
import com.lowagie.text.Document;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.FontFactory;
import com.lowagie.text.Image;
import com.lowagie.text.PageSize;
import com.lowagie.text.Paragraph;
import com.lowagie.text.Phrase;
import com.lowagie.text.pdf.FontSelector;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;
import com.lowagie.text.pdf.PdfWriter;

import wt.content.ApplicationData;
import wt.content.ContentHelper;
import wt.content.ContentItem;
import wt.fv.FvFileDoesNotExist;
import wt.method.MethodContext;
import wt.method.RemoteAccess;
import wt.part.WTPartMaster;
import wt.util.WTException;
import wt.util.WTProperties;

public class CrystalLineBoardPDFGenerator extends LineBoardPDFGenerator implements RemoteAccess, PDFContent {
	public static final String IMAGE_TYPE = LCSProperties.get("com.crystal.wc.season.CrystalLCSImagePlugin.imageType",
			"colorway");
	private SeasonGroup group;

	int rows = 0;
	int cols = 0;
	String orderString = "";
	String pageOrientation = "portrait";
	String paperSize = "letter";
	ColumnList cl = null;

	float docWidth = 0;
	float tableWidth = 0;
	float cellWidth = 0;

	float vPadding = 1.f;//
	float hPadding = 1.0f;

	float cellPadding = 3.0f;

	float pageHeight = 0;
	float cellHeight = 0;

	boolean includeAttributes = false;

	private String textLayout = "BOTTOM";
	private String useBorders = "YES";
	private String reportType = "OOTB";
	Collection<TableData> data = null;
	Map<Object, Object> columnMap = null;
	Vector<Object> attList = null;

	private String pageTitle = "";

	public static String LINEBOARD_ID = "LINEBOARD_ID";
	public static String TEXT_LAYOUT = "TEXT_LAYOUT";
	public static String USE_BORDERS = "USE_BORDERS";
	public static String DATA = "DATA";

	static String IMAGE_URL = LCSProperties.get("com.lcs.wc.content.imageURL");
	public static final String defaultCharsetEncoding = LCSProperties.get("com.lcs.wc.util.CharsetFilter.Charset",
			"UTF-8");
	private static final boolean DISPLAY_COLORCHIPS = LCSProperties
			.getBoolean("com.lcs.wc.client.web.DefaultTileCellRenderer.displayColorChips");
	private static float BODY_CELL_PERCENTAGE = Float
			.parseFloat(LCSProperties.get("com.lcs.wc.season.LineBoardPDFGenerator.bodyCellPercentage", ".3"));
	private static final String PDF_SUPPORTED_FILE_EXTENSION_CONSTANT = LCSProperties
			.get("com.crystal.wc.document.imageGeneration.lineboardPDFImageAllowedExts").trim();

	Object styleHash = null;
	int styleNumber=0;
	Object styleName = null;
	boolean newlineAddedAtEndOfP = false; // to add the new line at the end of the Paragraph p - so that everything come
											// in next line for only one time
	LCSProduct lcsproduct = null;
	LCSSeason lcsseason = null;

	static final boolean DEBUG = true;

	static PDFGeneratorHelper pgh = new PDFGeneratorHelper();
	private static CrystalLineBoardPDFGenerator crysPDFGenerator = new CrystalLineBoardPDFGenerator();

	/**
	 * Constructor for the class
	 */
	public CrystalLineBoardPDFGenerator() {
	}

	/**
	 * Creates a new instance of LineBoardPDFGenerator, taking the Line Board
	 * (SeasonGroup) as it's parameter
	 * 
	 * @param group the Season Group of FlexType LineBoard required to make the PDF
	 * @throws WTException
	 */
	public CrystalLineBoardPDFGenerator(SeasonGroup group, Collection<TableData> data, Map<?, ?> columnMap,
			Vector<?> attList) throws WTException {
		super(group, data, columnMap, attList);
		this.setGroup(group);
		this.setData(data);
		this.setColumnMap(columnMap);
		this.setAttList(attList);

	}

	/**
	 * sets the required SeasonGroup object for creating the PDF
	 * 
	 * @param group the Season Group of FlexType LineBoard required to make the PDF
	 * @throws WTException
	 */
	public void setGroup(SeasonGroup group) throws WTException {
		this.group = group;
		// Usually restricted to a value between 1 and 8
		this.rows = (new Integer((String) this.group.getValue("rowsPerPage"))).intValue();
		// Usually restricted to a value between 1 and 8
		this.cols = (new Integer((String) this.group.getValue("cellsPerRow"))).intValue();

		// Bottom, Top, Left, Right
		this.textLayout = ((String) group.getValue("textLayout")).toUpperCase();
		// True or False
		this.useBorders = ((String) group.getValue("useBorders")).toUpperCase();

		// Portrait or Landscape
		this.pageOrientation = (String) group.getValue("pageOrientation");

		// Legal or Letter
		this.paperSize = (String) group.getValue("paperSize");

		this.pageTitle = (String) this.group.getValue("name");

		// The View used to limit attributes displayed in each cell of the lineboard
		// layout
		this.reportType = (String) this.group.getValue("cvReportType");
		if (DEBUG)
			LCSLog.debug("REPORT TYPE = " + reportType);

		String id = (String) this.group.getValue("viewId");

		if (FormatHelper.hasContent(id)) {
			this.cl = (ColumnList) SeasonGroupQuery.findObjectById(id);
			this.includeAttributes = true;
		}

		// ***** Check if the report is of type Custom **************
		if (FormatHelper.hasContent(this.reportType) && "custom".equalsIgnoreCase(this.reportType)) {
			if (DEBUG)
				LCSLog.debug("inside the view check");
			this.textLayout = "TOP";
			ColumnList cl2 = findLineboardViewByName("Crystal Lineboard View");
			if (cl2 != null) {
				// this.cl = cl2;
				this.includeAttributes = true;
			}
			// LCSLog.debug("View Collection Size = "+existingViewCollection.size());

		}
		this.orderString = (String) this.group.getValue("orderString");

	}

	/**
	 * Fetches the View from the database for a given view name
	 * 
	 * @param viewName
	 * @return ColumnList
	 * @throws WTException
	 */

	@SuppressWarnings("unchecked")
	ColumnList findLineboardViewByName(String viewName) throws WTException {
		ColumnList cl = null;
		Collection<Object> results = new ArrayList<Object>();

		PreparedQueryStatement statement = new PreparedQueryStatement();
		statement.appendFromTable("ColumnList", "COLUMNLIST");
		statement.appendSelectColumn(new QueryColumn("COLUMNLIST", com.lcs.wc.report.ColumnList.class,
				"thePersistInfo.theObjectIdentifier.id"));
		statement.appendSelectColumn(
				new QueryColumn("COLUMNLIST", com.lcs.wc.report.ColumnList.class, "flexTypeReference.key.id"));
		statement.appendSelectColumn(
				new QueryColumn("COLUMNLIST", com.lcs.wc.report.ColumnList.class, "principalReference.key.id"));
		statement.appendSelectColumn(new QueryColumn("COLUMNLIST", com.lcs.wc.report.ColumnList.class, "displayName"));
		statement.appendSelectColumn(
				new QueryColumn("COLUMNLIST", com.lcs.wc.report.ColumnList.class, "relevantActivity"));
		if (viewName != null) {
			statement.appendAndIfNeeded();
			statement.appendCriteria(
					new Criteria(new QueryColumn("COLUMNLIST", com.lcs.wc.report.ColumnList.class, "displayName"), "?",
							"="),
					viewName);
		}
		results.addAll(LCSQuery.runDirectQuery(statement).getResults());
		if (DEBUG) {
			LCSLog.debug("result size = " + results.size());
		}

		if (!results.isEmpty()) {
			FlexObject fob = (FlexObject) results.iterator().next();
			cl = (ColumnList) LCSQuery
					.findObjectById("OR:com.lcs.wc.report.ColumnList:" + fob.getString("COLUMNLIST.IDA2A2"));
		}

		return cl;

	}

	private ArrayList<String> getContents() throws WTException {
		try {
			ArrayList<String> productList = new ArrayList<String>();
			productList.addAll(MOAHelper.getMOACollection(this.orderString));

			return productList;
		} catch (Exception e) {
			throw new WTException(e);
		}
	}

	/**
	 * Prepares custom report orderedProducts
	 * 
	 * @param dataMap
	 * @param orderedProducts
	 * @return ArrayList
	 * @throws WTException
	 */

	private ArrayList<String> getCustomContents(Map<?, ?> dataMap, Collection<String> orderedProducts)
			throws WTException {
		try {
			if (DEBUG) {
				LCSLog.debug("orderedProducts = " + orderedProducts);
			}
			ArrayList<String> productList = new ArrayList<String>();
			if (DEBUG) {
				LCSLog.debug("productList = " + productList);
			}
			String productInfo = "";

			for (String bid : orderedProducts) {
				if ("empty".equals(bid)) {
					productList.add("empty");
				} else {

					// continue with next product/colorway if the object was removed from the
					// seasonal linesheet
					if (dataMap.get(bid) == null) {
						continue;
					}

					FlexObject productData = (FlexObject) dataMap.get(bid);
					productInfo = (String) productData.get("LCSPRODUCT.BRANCHIDITERATIONINFO");
					if (!productList.contains(productInfo)) {
						productList.add(productInfo);
					}

				}
			}
			if (DEBUG) {
				LCSLog.debug("productList = " + productList);
			}
			return productList;
		} catch (Exception e) {
			throw new WTException(e);
		}
	}

	private PdfPCell createPDFCell(Paragraph p, String filename, PdfPCell colorChipCell, boolean createEmptyCell,
			PdfWriter pw) throws WTException {
		try {
			// only used for vertical cell layout of inner table
			// BODY_CELL_PERCENTAGE = 0.3f;
			// float imageCellPer = 0.7f;
			if (DEBUG) {
				LCSLog.debug("BODY_CELL_PERCENTAGE = " + BODY_CELL_PERCENTAGE);
			}
			float textCellHeight = cellHeight * BODY_CELL_PERCENTAGE;
			if (DEBUG) {
				LCSLog.debug("textCellHeight = " + textCellHeight);
			}
			float imgCellHeight = cellHeight - textCellHeight;
			if (DEBUG) {
				LCSLog.debug("imgCellHeight = " + imgCellHeight);
			}
			int cellCols = 2;
			if ("TOP".equals(textLayout) || "BOTTOM".equals(textLayout) || !this.includeAttributes) {
				cellCols = 1;
			}

			PdfPTable cellTable = new PdfPTable(cellCols);
			cellTable.getDefaultCell().setBorderWidth(1);

			PdfPTable iCellTable = new PdfPTable(1);
			// iCellTable.getDefaultCell().setBorderWidth(1);

			if (!this.includeAttributes) {
				// use the full cell because no text will be displayed above or below the image
				imgCellHeight = cellHeight;
			}

			PdfPCell cCell = new PdfPCell(p);
			if ("NO".equals(this.useBorders)) {
				cCell.setBorder(0);
			}
			cCell.setBorder(0);

			if ("RIGHT".equals(textLayout) || "LEFT".equals(textLayout)) {
				cCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
			} else {
				cCell.setVerticalAlignment(Element.ALIGN_TOP);
			}
			cCell.setNoWrap(false);
			cCell.setPaddingLeft(hPadding);
			cCell.setPaddingRight(hPadding);

			// Let height be dynamic based on content
			cCell.setMinimumHeight(20f); // Optional: prevent collapsing if very short
			// Do NOT set fixedHeight or maxHeight
			
			Image img = null;
			String imageNotAvailable = FileLocation.imageNotAvailable;
			if (filename.endsWith("ImageNotAvailable_2.png")) {
				filename = imageNotAvailable;
			} else {
				if (FormatHelper.hasContent(filename)) {

					// *** CustomReport check ***
					if (FormatHelper.hasContent(this.reportType) && "custom".equalsIgnoreCase(this.reportType)) {
						filename = fetchColorwayImagePageURL(filename);
						if (DEBUG) {
							LCSLog.debug("After fetching custom filename=" + filename);
						}
						try {
							img = Image.getInstance(getAliasFileName(filename, imageNotAvailable));
						} catch (FileNotFoundException e) {
							LCSLog.debug("File Not Found Exception");
							e.printStackTrace();
						}
					}

					else {
						if (DEBUG) {
							LCSLog.debug("filename=" + filename);
						}
						filename = filename.trim();
						// The IMAGE_URL could change over releases, filename should always be trailing
						// last forward slash in URL stored in DB
						filename = FileLocation.imageLocation + FileLocation.fileSeperator
								+ filename.substring((filename.lastIndexOf("/") + 1));
						if (DEBUG) {
							LCSLog.debug("filename=" + filename);
						}
						// filename = fetchColorwayImagePageURL(filename);
						img = Image.getInstance(getAliasFileName(filename, imageNotAvailable));
					}
				} else {
					filename = imageNotAvailable;
					img = Image.getInstance(filename);
				}
				/*
				 * File file = new File(filename); if(file.exists()) { file.delete(); }
				 */

			}
			if (DEBUG) {
				LCSLog.debug("filename=" + filename);
			}

			PdfPCell iCell = new PdfPCell(new Paragraph());

			iCell.setCellEvent(new com.lcs.wc.document.ImageCellEvent(img, hPadding, vPadding));

			iCell.setMinimumHeight(cellHeight);  // ✅ Optional: avoid collapsing cells
			/*
			if ("LEFT".equals(textLayout) || "RIGHT".equals(textLayout)) {
				if (colorChipCell != null) {
					iCell.setFixedHeight(cellHeight * 0.65f);
					colorChipCell.setFixedHeight(cellHeight * 0.35f);
				} else {
					iCell.setFixedHeight(cellHeight);
				}
				cCell.setFixedHeight(cellHeight);
			}
			*/
			iCell.setUseBorderPadding(true);
			iCell.setPaddingBottom(vPadding);
			iCell.setPaddingTop(vPadding);
			iCell.setPaddingLeft(hPadding);
			iCell.setPaddingRight(hPadding);
			iCell.setHorizontalAlignment(Element.ALIGN_CENTER);
			if ("NO".equals(this.useBorders)) {
				iCell.setBorder(0);
			}
			iCell.setBorder(0);
			if (colorChipCell != null) {
				colorChipCell.setUseBorderPadding(true);
				colorChipCell.setPaddingLeft(hPadding);
				colorChipCell.setPaddingRight(hPadding);
				colorChipCell.setHorizontalAlignment(Element.ALIGN_CENTER);
				if ("NO".equals(this.useBorders)) {
					colorChipCell.setBorder(0);
				}
			}

			if ("TOP".equals(textLayout) || "BOTTOM".equals(textLayout)) {
			//	cCell.setFixedHeight(textCellHeight);
				if (colorChipCell != null) {
					iCell.setFixedHeight(imgCellHeight);
					colorChipCell.setFixedHeight(imgCellHeight * 0.3f);
				} else {
					iCell.setFixedHeight(imgCellHeight);
				}
			}

			if (!createEmptyCell) {
				if ("TOP".equals(textLayout) || "LEFT".equals(textLayout)) {
					if (this.includeAttributes) {
						cellTable.addCell(cCell);
					}
					iCellTable.addCell(iCell);
					if (colorChipCell != null) {
						iCellTable.addCell(colorChipCell);
						colorChipCell.setBorder(0);
					}
					PdfPCell tcCell = new PdfPCell(iCellTable);
					tcCell.setBorder(0);
					cellTable.addCell(tcCell);
				} else {
					iCellTable.addCell(iCell);
					if (colorChipCell != null) {
						iCellTable.addCell(colorChipCell);
						colorChipCell.setBorder(0);
					}
					PdfPCell tcCell = new PdfPCell(iCellTable);
					tcCell.setBorder(0);
					tcCell.setFixedHeight(imgCellHeight);

					cellTable.addCell(tcCell);
					if (this.includeAttributes) {
						cellTable.addCell(cCell);

					}
				}
			}

			PdfPCell cell = new PdfPCell(cellTable);
			//cell.setFixedHeight(cellHeight);
			cell.setMinimumHeight(cellHeight);  // ✅ Optional: avoid collapsing cells

			cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
			if ("NO".equals(this.useBorders)) {
				cell.setBorder(0);
			}
			// cell.setBorder(1);

			return cell;
		} catch (Exception e) {
			e.printStackTrace();
			throw new WTException(e);
		}
	}

	/**
	 * Create a PdfPTable object which represents the PDF content for the Image
	 * Page.
	 *
	 * NOTE: This will not include any Header
	 * 
	 * @throws WTException
	 * @return
	 */
	@SuppressWarnings("unchecked")
	public PdfPTable createPDFTable(PdfWriter pw) throws WTException {
		try {
			PdfPCell colorChipCell = null;

			// alFileList = new ArrayList<String>();
			String level = (String) this.group.getValue("level");
			boolean skus = "colorway".equals(level) ? true : false;
			boolean customReport = "custom".equalsIgnoreCase(this.reportType) ? true : false;

			String fontSize = "8";
			if (cols > 6) {
				fontSize = "6";
			} else if (cols > 4) {
				fontSize = "8";
			} else if (cols > 2) {
				fontSize = "7";
			} else if (cols > 0) {
				fontSize = "12";
			}

			PdfPTable table = new PdfPTable(cols);
			table.setWidthPercentage(95.0f);

			float percentage = table.getWidthPercentage() * .01f;
			tableWidth = docWidth * percentage;

			if ("RIGHT".equals(textLayout) || "LEFT".equals(textLayout)) {
				// Cell width is different because the columns are narrower
				float padding = hPadding * 4;
				cellWidth = tableWidth / (cols * 2);
				cellWidth = cellWidth - padding;
			} else {
				float padding = hPadding * 2;
				cellWidth = tableWidth / (cols);
				cellWidth = cellWidth - padding;
			}

			// Workout cell height
			cellHeight = pageHeight / rows;

			// Get list of attributes to be displayed in each cell
			Collection<?> attributeKeys = new ArrayList<Object>();
			if (this.cl != null) {
				if (this.cl.getAttributes() != null) {
					attributeKeys.addAll(this.cl.getAttributes());
				}
			}

			// Contents will contain an ordered list of product branchids
			Collection<String> orderedProducts = getContents();

			// LCSLog.debug("orderedProducts = "+orderedProducts);

			Map<?, ?> dataMap = TableDataUtil.hashCollection(data, "LCSPRODUCT.BRANCHIDITERATIONINFO");

			if (skus) {
				dataMap = TableDataUtil.hashCollection(data, "LCSSKU.BRANCHIDITERATIONINFO");
				// *** Custom code for CR08 ****
				if (customReport) {
					orderedProducts = getCustomContents(dataMap, orderedProducts);
					dataMap = TableDataUtil.groupIntoCollections(data, "LCSPRODUCT.BRANCHIDITERATIONINFO");
					if (DEBUG) {
						LCSLog.debug("After regrouping = " + dataMap);
					}
				}

				// ***************************************
			}

			PdfPCell cell = null;
			// Iterator<String> it = orderedProducts.iterator();
			int x = 0;
			int rowCount = 0;
			for (String bid : orderedProducts) {
				if (x == cols) {
					x = 0;
					rowCount = rowCount + 1;
				}

				boolean createEmptyCell = false;
				String filename = "";
				Paragraph p = new Paragraph("");
				if ("empty".equals(bid)) {
					createEmptyCell = true;
				} else {

					// continue with next product/colorway if the object was removed from the
					// seasonal linesheet
					if (dataMap.get(bid) == null) {
						continue;
					}
					FlexObject productData = null;
					if (customReport) {
						if (dataMap.get(bid) instanceof ArrayList)
							productData = (FlexObject) ((ArrayList<Object>) dataMap.get(bid)).get(0);
						else if (dataMap.get(bid) instanceof FlexObject)
							productData = (FlexObject) dataMap.get(bid);
						LCSLog.debug("Custom report prod info " + productData);
					} else {
						productData = (FlexObject) dataMap.get(bid);
					}

					String oid = (String) productData.get("PRODUCT_LCSSEASONPRODUCTLINK.IDA2A2");

					if (FormatHelper.hasContent(oid)) {
						LCSSeasonProductLink spl = (LCSSeasonProductLink) LCSQuery
								.findObjectById("OR:com.lcs.wc.season.LCSSeasonProductLink:" + oid);

						LCSProduct lcsproduct = (LCSProduct) SeasonProductLocator.getProductSeasonRev(spl);
						LCSSeason lcsseason = (LCSSeason) VersionHelper.latestIterationOf((WTPartMaster) spl.getSeasonMaster());
						String pFilename = (String) spl.getValue("cvColorwayImgPgURL");
						if (FormatHelper.hasContent(pFilename)) {
							filename = pFilename;
						}
						if (skus) {
							String sFilename = pFilename;
							if (FormatHelper.hasContent(sFilename)) {
								filename = sFilename;
							}
						}
					}

					if (this.cl != null) {

						int i = 0;
						Iterator<?> attIter = attributeKeys.iterator();
						String temp;

						// Build colorChipCell for this product
						if (DISPLAY_COLORCHIPS) {
							colorChipCell = null;
							for (Iterator<?> aIter = attributeKeys.iterator(); aIter.hasNext();) {
								temp = (String) aIter.next();
								TableColumn tableCol = (TableColumn) this.columnMap.get(temp);
								if (tableCol == null) {
									continue;
								}
								// get the colorchiptablecoloumn definition if it exists in the view, could be
								// null
								if (tableCol instanceof ColorChipTableColumn) {
									colorChipCell = tableCol.getPDFCell(productData, "", "");
									break;
								}
							}
						}

						// Use FontSelector to ensure unicode fonts display properly
						FontSelector sel = null;

						while (attIter.hasNext()) {
							Phrase phrase = new Phrase("");
							temp = (String) attIter.next();
							// LCSLog.debug("temp = "+temp);
							if ("actions".equals(temp) || "removeRowLink".equals(temp) || "expandRow".equals(temp)) {
								continue;
							}

							TableColumn tableCol = (TableColumn) this.columnMap.get(temp);
							if (tableCol == null) {
								continue;
							}

							// Ignore colorway chips in view definition for now, need to rework some things
							// to support them
							if (tableCol instanceof ColorChipTableColumn) {
								continue;
							}

							String label = tableCol.getHeaderLabel();
							LCSLog.debug("label = " + label);
							// Skip any attributes (MOA) that don't have a PDF representation in Lineboard
							// due to size constraints
							if (tableCol instanceof MultiObjectTableColumn) {
								continue;
							}
							// Ignore all Placeholder attributes defined in the view for the moment
							if (FormatHelper.hasContent(tableCol.getTableIndex())) {
								if (tableCol.getTableIndex().toUpperCase().startsWith("PLACEHOLDER.")) {
									continue;
								}
							}

							String value = tableCol.getPDFDisplayValue(productData);

							if (!FormatHelper.hasContent(value) && !"Colorway Image Page URL".equals(label)) {
								if (DEBUG) {
									LCSLog.debug("continuing " + label);
								}
								continue;
							}
							if ("Colorway Image Page URL".equals(label)) {
								if (customReport) { // *** Replace the image page filename with the Colorway Image Page
													// URL **

									// NEW CHANGE
									String seasonProductLinkOID = (String) productData
											.get("LCSSEASONPRODUCTLINK.IDA2A2");
									LCSSeasonProductLink spl = (LCSSeasonProductLink) LCSQuery.findObjectById(
											"OR:com.lcs.wc.season.LCSSeasonProductLink:" + seasonProductLinkOID);
									lcsproduct = (LCSProduct) SeasonProductLocator.getProductSeasonRev(spl);
									lcsseason = (LCSSeason) VersionHelper
											.latestIterationOf((WTPartMaster) spl.getSeasonMaster());
									//System.out.println("LCS SEASON " + FormatHelper.getObjectId(lcsseason));
									//System.out.println("LCS PRODUCT " + FormatHelper.getObjectId(lcsproduct));

									ProductHeaderQuery phq = new ProductHeaderQuery();
									List specList = (List) phq.findSpecifications(lcsproduct, null, lcsseason);
									Iterator specIterator = specList.iterator();
									value = null;
									
									//------H E R E
									styleHash = lcsproduct.getValue("cvStyleNumber");
									
									if (styleHash != null) {
										styleNumber = (int) Double.parseDouble(styleHash.toString());
									    //System.out.println("styleHash --> " + styleHash);
									} else {
									    System.out.println("styleHash is null");
									}
									
									
									styleName = (String) lcsproduct.getValue("cvStyleName");

									/*
									if (styleName != null) {
									    System.out.println("styleName --> " + styleName);
									} else {
									    System.out.println("styleName is null");
									}
									*/
									
									while (specIterator.hasNext()) {
										FlexSpecification specObj = (FlexSpecification) specIterator.next();
										String specId = FormatHelper.getObjectId((WTPartMaster) specObj.getMaster());

										specObj = (FlexSpecification) VersionHelper
												.latestIterationOf((WTPartMaster) specObj.getMaster());

										Collection specComponents = FlexSpecQuery.getSpecComponents(specObj);
										Iterator itrComp = specComponents.iterator();
										while (itrComp.hasNext()) {
											Object objtemp = itrComp.next();
											if (objtemp instanceof LCSDocument) {
												LCSDocument imgObj1 = (LCSDocument) objtemp;
												if (imgObj1.getFlexType().getFullName().indexOf("Images Page") != -1) {
													imgObj1 = (LCSDocument) VersionHelper
															.latestIterationOf(imgObj1.getMaster());
													String imagePgType1 = (String) imgObj1.getValue("pageType");
													if (IMAGE_TYPE.equalsIgnoreCase(imagePgType1)) {

														String seasonYear = (String) lcsseason.getValue("year");
														String seasonMonth = (String) lcsseason.getValue("month");
														seasonMonth = seasonMonth.replace("|~*~|", "").trim();

														String imageYear = (String) imgObj1.getValue("cvYear");
														String imageMonth = (String) imgObj1.getValue("cvMonth");

														if (seasonYear.trim().equals(imageYear.trim())
																&& seasonMonth.trim().equals(imageMonth.trim())) {
															value = imgObj1.toString();
														}
													}

												}
											}

										}
									}
									//------

									if (value != null) {
										value = value.trim();
										LCSDocument document = (LCSDocument) LCSQuery.findObjectById("OR:" + value);
										List<String> url = crysPDFGenerator
												.getUrlsForPrimaryAndSecondaryContent(document);
										Iterator<String> itr = url.iterator();
										while (itr.hasNext()) {
											String tempImageFileName = (String) itr.next();
											if (crysPDFGenerator.checkForSupportedFileExtension(tempImageFileName)) {
												/*
												 * StringBuffer sb = new StringBuffer();
												 * sb.append(WTProperties.getLocalProperties().getProperty("wt.home")).
												 * append("/");
												 * sb.append(CrystalLCSImagePlugin.PDF_TEMP_LOCATION).append("/");
												 * sb.append(tempImageFileName);
												 */
												if (DEBUG) {
													LCSLog.debug("IMAGE URL =======  " + tempImageFileName);
												}
												filename = document.toString();
												CrystalPDFLineBoardGenerator.alFileList.add(tempImageFileName);
											}
										}
									}

									/*
									 * StringBuffer sb = new StringBuffer();
									 * sb.append(WTProperties.getLocalProperties().getProperty("wt.home")).append(
									 * "/"); sb.append(value); if (DEBUG){ LCSLog.debug("IMAGE URL =======  " +
									 * sb.toString());} filename = sb.toString();
									 */
								}
								continue;
							}
							if (DEBUG)
								LCSLog.debug("value = " + value);
							
							//Below code was tried with the pdf table creation but this was not working with the small pdf table creation
							//So this code is done without making pdsf table of row, column and cells and 
							//ONLY USED CHUNK BY CHUNK and it did worked to add the things in the main pdf
							// -colorways qr

							if ("Colorways".equalsIgnoreCase(label)) {
							    int colorCode;

							    // ********** SIMPLIFIED BLOCK FOR COLORWAYS WITH QR GENERATION AND ADD TO PARAGRAPH **********
							    MethodContext context = MethodContext.getContext();
							    String withQRValue = (String) context.get("WithQR");

							    if (withQRValue.equalsIgnoreCase("true")) {

							        if (!newlineAddedAtEndOfP) {
							            p.add(new Phrase("\n"));
							            newlineAddedAtEndOfP = true;
							        }

							        String[] colorways = value.split(",");
							        if (colorways.length > 0) {
							            GenerateColorwayQR qrGenerator = new GenerateColorwayQR(); // Assuming you have this class

							            int count = 0;
							            Phrase qrLinePhrase = new Phrase(); // To accumulate QR codes in one line (3 items)
							            Phrase colorCodeLinePhrase = new Phrase(); // To accumulate color codes in one line (3 items)

							            // Iterate through colorways and generate QR and color codes
							            for (String colorway : colorways) {
							                String skuColorCode = colorway.trim();

							                try {
							                    String qrContent = styleName+ "_" + skuColorCode;
							                    String qrPath = qrGenerator.generateQRCode(qrContent, skuColorCode);

							                    if (qrPath != null && new File(qrPath).exists()) {
							                        // Create a phrase for the QR code image
							                        Phrase qrCodeEntry = new Phrase();
							                        
							                        // Generate QR image
							                        Image qrImage = Image.getInstance(qrPath);
							                        qrImage.scaleAbsolute(40, 40); // Adjust size of the QR
							                        Chunk imgChunk = new Chunk(qrImage, 0, 0, true);
							                        qrCodeEntry.add(imgChunk); // Add the image to the phrase
							                        
							                        // Add small space between QR codes
							                        qrCodeEntry.add(new Chunk("   "));
							                        qrLinePhrase.add(qrCodeEntry); // Add QR entry to the line
							                        count++;

							                     // 3. Add corresponding color code below the image
							                        Phrase colorCodeEntry = new Phrase();
							                        Font font = FontFactory.getFont(FontFactory.HELVETICA, 7);
							                        
							                     // Add leading spaces before first colorway in a row
							                        if (count == 1) { // Only for first in row of 3
							                            colorCodeEntry.add(new Chunk("      ", font)); // Add space before first digit
							                        }

							                        // Colorway code chunk
							                        Chunk colorCodeChunk = new Chunk(skuColorCode, font);
							                        colorCodeEntry.add(colorCodeChunk);

							                        // Adjust the space after the colorway code to align under QR
							                        int numDigits = skuColorCode.length();
							                        int spaceToAdd = 4 - numDigits;

							                        String spacing = new String(new char[17]).replace('\0', ' '); // base space between codes
							                        if (spaceToAdd > 0) {
							                            // Add extra spaces if less than 4 digits
							                            for (int j = 0; j < spaceToAdd; j++) {
							                                spacing += "   ";
							                            }
							                        } else if (spaceToAdd < 0) {
							                            // Remove spaces if more than 4 digits
							                            int trimCount = Math.min(spacing.length(), Math.abs(spaceToAdd));
							                            spacing = spacing.substring(0, spacing.length() - trimCount);
							                        }

							                        // Add spacing after color code
							                        colorCodeEntry.add(new Chunk(spacing, font));

							                        // Add the full entry to the line
							                        colorCodeLinePhrase.add(colorCodeEntry);

							                        
							                        // After every 3 QR codes, add them to the paragraph and start a new line
							                        if (count == 5) {
							                            p.add(qrLinePhrase); // Add accumulated QR codes
							                            p.add(new Phrase("\n")); // Add newline after QR codes
							                            p.add(colorCodeLinePhrase); // Add accumulated color codes
							                            p.add(new Phrase("\n")); // New line after color codes

							                            // Reset for the next set of 3 QR codes
							                            qrLinePhrase = new Phrase();
							                            colorCodeLinePhrase = new Phrase();
							                            count = 0;
							                        }
							                    } else {
							                        System.out.println("Failed to generate QR code for colorway: " + skuColorCode);
							                    }
							                } catch (Exception e) {
							                    System.out.println("Exception while generating QR for colorway: " + skuColorCode);
							                    e.printStackTrace();
							                }
							            }

							            // Add remaining QR and color code entries (less than 3) if any
							            if (count > 0) {
							                p.add(qrLinePhrase);
							                p.add(new Phrase("\n"));
							                p.add(colorCodeLinePhrase);
							                p.add(new Phrase("\n"));
							            }

							            newlineAddedAtEndOfP = false;
							        }
							        //System.out.println("p with colorway qr is -> " + p);
							        continue; // Skip normal flow for Colorways processing
							    }
							}							



							// colorways qr
							if (!customReport) {
								// filename = FileLocation.imageLocation + FileLocation.fileSeperator +
								// filename.substring((filename.lastIndexOf("/") + 1));
								StringBuffer sb = new StringBuffer();
								sb.append(WTProperties.getLocalProperties().getProperty("wt.home")).append("/");
								sb.append(IMAGE_URL).append("/");
								sb.append(value.substring((value.lastIndexOf("/") + 1)));
								filename = sb.toString();
							}
							if (i == 0) {
								sel = pgh.getFontSelector(pgh.getCellFont("FORMLABEL", null, fontSize));
								sel = pgh.getFontSelector(pgh.getCellFont("DISPLAYTEXT", null, fontSize));
								phrase.add(sel.process(value));
								p.add(phrase);
								i++;
							} else {
								sel = pgh.getFontSelector(pgh.getCellFont("FORMLABEL", null, fontSize));
								sel = pgh.getFontSelector(pgh.getCellFont("DISPLAYTEXT", null, fontSize));
								phrase.add(sel.process("\n" + value));
								p.add(phrase);
							}
							phrase = null;
						}
					}
				}

				cell = createPDFCell(p, filename, colorChipCell, createEmptyCell, pw);
				table.addCell(cell);
				x = x + 1;
			} // end of ordering loop

			// Make sure we fill the row with empty cells up to cols count or the row will
			// not render
			for (int z = x; z < cols; z++) {
				PdfPCell aCell = new PdfPCell(new Phrase(" "));
				if ("NO".equals(this.useBorders)) {
					aCell.setBorder(0);
				}

				table.addCell(aCell);
			}
			rowCount = rowCount + 1;

			// Make sure we fill the page with empty cells for a uniform look
			for (int r = rowCount; r < rows; r++) {

				for (int z = 0; z < cols; z++) {
					PdfPCell aCell = new PdfPCell(new Phrase(" "));
					//aCell.setFixedHeight(cellHeight);
					cell.setMinimumHeight(cellHeight);  // ✅ Optional: avoid collapsing cells
					aCell.setVerticalAlignment(Element.ALIGN_MIDDLE);
					if ("NO".equals(this.useBorders)) {
						aCell.setBorder(0);
					}
					table.addCell(aCell);
				}
			}

			return table;
		} catch (Exception e) {
			e.printStackTrace();
			throw new WTException(e);
		}
	}

	/**
	 * getUrlsForPrimaryAndSecondaryContent() is used to download the excel from
	 * document
	 * 
	 * @param document
	 * @return
	 * @throws Exception
	 */

	public List<String> getUrlsForPrimaryAndSecondaryContent(LCSDocument document) throws Exception {
		List<String> urls = new ArrayList<String>();
		// System.out.println("ALL FILE LIST : " +
		// LCSDocumentHelper.service.downloadContent(document));
		// document = (LCSDocument)
		// VersionHelper.latestIterationOf(document.getMaster());
		try {
			document = (LCSDocument) ContentHelper.service.getContents(document);
			ContentItem contentItem = null;
			String aUrl = null;
			// Primary document
			contentItem = ContentHelper.getPrimary(document);
			if (contentItem != null) {

				ApplicationData appdata = (ApplicationData) contentItem;
				if (checkForSupportedFileExtension(appdata.getFileName())) {
					aUrl = LCSDocumentHelper.service.downloadContent(appdata);
					urls.add(aUrl);
				}
			}
			// Secondary document
			@SuppressWarnings("unchecked")
			Collection<ContentItem> contents = ContentHelper.getContentList(document);
			Iterator<ContentItem> iter = contents.iterator();
			do {
				if (!iter.hasNext()) {
					break;
				}
				contentItem = (ContentItem) iter.next();
				if (contentItem != null) {
					ApplicationData appdata = (ApplicationData) contentItem;
					if (checkForSupportedFileExtension(appdata.getFileName())) {
						aUrl = LCSDocumentHelper.service.downloadContent(appdata);
						urls.add(aUrl);
					}
				}

			} while (true);

		} catch (PropertyVetoException pvException) {
			LCSLog.error("Error on " + pvException.getMessage());
		} catch (WTException wtException) {
			LCSLog.error("Error on " + wtException.getMessage());
		}

		return urls;
	}

	/**
	 * Fulfills the requirement of the PDFContent interface
	 *
	 * provides Interface access to the createPDFTable call
	 * 
	 * @param params   The parameters required to look up the correct information
	 *                 for generation
	 * @param document a PDF Document which the content will be added to
	 * @throws WTException
	 * @return a PdfPTable with the Image Page content
	 */
	public Element getPDFContent(Map<Object, Object> params, Document document, PdfWriter pw) throws WTException {
		try {
			pageHeight = document.top() - document.bottom();
			docWidth = document.getPageSize().getWidth();

			if (FormatHelper.hasContent((String) params.get(LINEBOARD_ID))) {
				SeasonGroup group = (SeasonGroup) SeasonGroupQuery.findObjectById((String) params.get(LINEBOARD_ID));

				Collection<String> lineBoardIds = new ArrayList<String>();
				// Changed from getObjectId to getVersionId 1/4/08 - LineSheet Query is
				// expecting Version ID
				lineBoardIds.add(FormatHelper.getVersionId(group));
				CrystalLineBoardPDFGenerator pdfgen = new CrystalLineBoardPDFGenerator(group, this.data, columnMap,
						attList);
				if (params.get("HEADER_HEIGHT") != null) {

					Object hh = params.get("HEADER_HEIGHT");

					if (hh instanceof Float) {
						pageHeight = pageHeight - ((Float) hh).floatValue();
					}
					if (hh instanceof String) {
						pageHeight = pageHeight - (new Float((String) hh)).floatValue();
					}
				}
				pdfgen.setDocWidth(docWidth);
				pdfgen.setPageHeight(pageHeight);
				// pdfgen.setIncludeComment(this.includeAttributes);
				Element table = pdfgen.createPDFTable(pw);
				this.pageTitle = pdfgen.getPageTitle();

				return table;
			}
		} catch (Exception e) {
			throw new WTException(e);
		}

		return null;
	}

	/**
	 * Creates a PDF document with the contents of the Image Page passed in
	 *
	 * NOTE: It is created in the folder as specified in LCSProperties:
	 * "com.lcs.wc.client.web.PDFGenerator.exportLocation"
	 * 
	 * @throws WTException
	 */
	public void createPDF() throws WTException {
		try {
			String filename = this.group.getValue("name") + ".pdf";

			File outFile = new File(FileLocation.PDFDownloadLocationFiles, filename);

			outFile = FileRenamer.rename(outFile);

			Document pdfDoc = new Document();
			pdfDoc.setPageSize(PageSize.LETTER);

			pageHeight = pdfDoc.top() - pdfDoc.bottom();

			if (DEBUG)
				LCSLog.debug("pageHeight: " + pageHeight);

			pdfDoc.open();

			docWidth = pdfDoc.getPageSize().getWidth();
			if (DEBUG)
				LCSLog.debug("docWidth: " + docWidth);

			pdfDoc.add(createPDFTable());
			pdfDoc.close();

		} catch (Exception e) {
			throw new WTException(e);
		}
	}

	/**
	 * gets the Width of the PDF document
	 * 
	 * @return gets the Width of the PDF document
	 */
	public float getDocWidth() {
		return docWidth;
	}

	void setDocWidth(float docWidth) {
		this.docWidth = docWidth;
	}

	/**
	 * Gets the vertical padding setting for the table containing the pdf Content
	 * 
	 * @return Gets the vertical padding setting for the table containing the pdf
	 *         Content
	 */
	public float getVPadding() {
		return vPadding;
	}

	void setVPadding(float vPadding) {
		this.vPadding = vPadding;
	}

	/**
	 * Gets the horizontal padding setting for the table containing the pdf Content
	 * 
	 * @return Gets the horizontal padding setting for the table containing the pdf
	 *         Content
	 */
	public float getHPadding() {
		return hPadding;
	}

	void setHPadding(float hPadding) {
		this.hPadding = hPadding;
	}

	/**
	 * Gets the padding setting for the table containing the pdf Content
	 * 
	 * @return Gets the padding setting for the table containing the pdf Content
	 */
	public float getCellPadding() {
		return cellPadding;
	}

	void setCellPadding(float cellPadding) {
		this.cellPadding = cellPadding;
	}

	/**
	 * gets the height of the PDF document
	 * 
	 * @return gets the height of the PDF document
	 */
	public float getPageHeight() {
		return pageHeight;
	}

	void setPageHeight(float pageHeight) {
		this.pageHeight = pageHeight;
	}

	public Collection<TableData> getData() {
		return data;
	}

	@SuppressWarnings("unchecked")
	void setData(Collection data) {
		this.data = data;
	}

	public Map<Object, Object> getColumnMap() {
		return columnMap;
	}

	@SuppressWarnings("unchecked")
	void setColumnMap(Map columnMap) {
		this.columnMap = columnMap;
	}

	public Vector<Object> getAttList() {
		return attList;
	}

	@SuppressWarnings("unchecked")
	void setAttList(Vector attList) {
		this.attList = attList;
	}

	/**
	 * sets whether or not the Image Page should have the comments included in the
	 * pdf content
	 * 
	 * @param includeAttributes sets whether or not the Image Page should have the
	 *                          comments included in the pdf content
	 */
	public void setIncludeAttributes(boolean includeAttributes) {
		this.includeAttributes = includeAttributes;
	}

	/**
	 * returns whether or not the Image Page will have the comments included in the
	 * pdf content
	 * 
	 * @return returns whether or not the Image Page will have the comments included
	 *         in the pdf content
	 */
	public boolean isIncludeAttributes() {
		return this.includeAttributes;
	}

	/**
	 * Gets the title for the page, if the content is included in a more inclusive
	 * document (such as a Product Specification)
	 * 
	 * @return Gets the title for the page
	 */
	public String getPageTitle() {
		return this.pageTitle;
	}

	private boolean checkForSupportedFileExtension(String tempImageFileName) {
		String temp[] = PDF_SUPPORTED_FILE_EXTENSION_CONSTANT.split(",");
		for (int i = 0; i < temp.length; i++) {
			LCSLog.debug("Format to check is " + temp[i]);
			if (tempImageFileName.endsWith(temp[i])) {
				return true;
			}
		}
		return false;
	}

	public static String fetchColorwayImagePageURL(String imgDocOID) throws PropertyVetoException, WTException {

		LCSLog.debug("START:Inside fetchColorwayImagePageURL");

		String imageNotAvailable = FileLocation.imageNotAvailable;
		String imageFileName = imageNotAvailable;
		Object obj = null;
		// Check if the Image Page ID on the Product is a valid document
		// If it is valid document then fetch the Application Data
		// From Primary App Data fetch the actual file URL
		// Download the actual file to a temp folder
		// And return the downloaded local file URL

		// If the Img object id is invalid then
		// set the ImageNotAvailable on the imageFileName
		if (imgDocOID.contains(":")) {
			try {
				obj = LCSQuery.findObjectById(imgDocOID);
			} catch (wt.util.WTRuntimeException exp) {

				LCSLog.debug("Document Object NOT FOUND! Hence IMAGE FILE NOT AVAILABLE");

			}
		}
		if (obj != null && obj instanceof LCSDocument) {
			LCSDocument imgObj = (LCSDocument) obj;
			String imagePgType = (String) imgObj.getValue("pageType");
			String updateColorwayPgURLBool = (String) imgObj.getValue("cvUpdateColorwayPageURL");
			// if (DEBUG) {
			LCSLog.debug("update image page url = " + updateColorwayPgURLBool);
			LCSLog.debug("Image Type from Properties = " + IMAGE_TYPE);
			LCSLog.debug("Image Type = " + imagePgType);
			LCSLog.debug("update imageRef1 page url = " + imgObj.getValue("cvImageFileName"));
			// }

			if (FormatHelper.hasContent(IMAGE_TYPE) && IMAGE_TYPE.equalsIgnoreCase(imagePgType)) {
				// if ("true".equalsIgnoreCase(updateColorwayPgURLBool))
				// {
				LCSDocument document = (LCSDocument) VersionHelper.latestIterationOf(imgObj.getMaster());

				document = (LCSDocument) wt.content.ContentHelper.service.getContents(document);

				// Fetch primary content from the document
				List<?> ads = wt.content.ContentHelper.getApplicationData(document);
				Iterator<?> itr = ads.iterator();

				// for a Primary content file download the URL

				while (itr.hasNext()) {
					wt.content.ApplicationData appData = (wt.content.ApplicationData) itr.next();
					try {
						imageFileName = LCSDocumentHelper.service.downloadContent(appData);
						if (imageFileName != null) {
							CrystalPDFLineBoardGenerator.alFileList.add(imageFileName);
						} else {
							System.out.println("imageFileName is not found!");
						}
					} catch (FvFileDoesNotExist e) {
						System.out.println("Vault file does not exist for application data: "
								+ appData.getPersistInfo().getObjectIdentifier().toString());
					} catch (Exception e) {
						System.out.println("Unexpected error: " + e.getMessage());
					}
				}

				// }
			}
		} else {
			LCSLog.debug("Document Object NOT FOUND! Hence IMAGE FILE NOT AVAILABLE");
		}

		LCSLog.debug("Inside fetchColorwayImagePageURL END");
		return imageFileName;

	}

	public String getAliasFileName(String filename, String defaultname) {
		String newfilename = "";
		File file = new File(filename);
		String fname = file.getName();
		String fpath = file.getAbsolutePath();
		boolean correctextfileexists = false;
		if (fname.lastIndexOf(".") > 0) {
			String ext = fname.substring(fname.lastIndexOf(".") + 1, fname.length()).toLowerCase();
			String fnamewithoutext = fname.substring(0, fname.lastIndexOf("."));
			String[] cexts = PDF_SUPPORTED_FILE_EXTENSION_CONSTANT.split(",");
			if (PDF_SUPPORTED_FILE_EXTENSION_CONSTANT.contains(ext))
				return filename;

			for (int i = 0; i < cexts.length; i++) {
				// if("svg".equals(cexts[i].toLowerCase())) continue;
				// if(cexts[i].toLowerCase().equals(ext.toLowerCase())) {
				File curfile = new File(
						fpath.substring(0, fpath.lastIndexOf(file.getName())) + fnamewithoutext + "." + cexts[i]);
				if (curfile.exists()) {
					correctextfileexists = true;
					newfilename = curfile.getAbsolutePath();
					break;
				}
				// }
			}
		}
		if (!correctextfileexists) {
			newfilename = defaultname;
		}

		return newfilename;
	}

}
