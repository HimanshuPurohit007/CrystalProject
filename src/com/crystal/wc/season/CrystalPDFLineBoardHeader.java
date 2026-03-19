package com.crystal.wc.season;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

import com.lcs.wc.client.web.PDFGeneratorHelper;
import com.lcs.wc.client.web.pdf.PDFHeader;
import com.lcs.wc.report.ColumnList;
import com.lcs.wc.season.LCSSeason;
import com.lcs.wc.season.PDFLineBoardHeader;
import com.lcs.wc.season.SeasonGroup;
import com.lcs.wc.season.SeasonGroupQuery;
import com.lcs.wc.util.FormatHelper;
import com.lcs.wc.util.LCSProperties;
import com.lcs.wc.util.RB;
import com.lowagie.text.Element;
import com.lowagie.text.Font;
import com.lowagie.text.Image;
import com.lowagie.text.Paragraph;
import com.lowagie.text.pdf.PdfPCell;
import com.lowagie.text.pdf.PdfPTable;

import wt.util.WTException;
import wt.util.WTMessage;
import wt.util.WTProperties;

import wt.method.MethodContext;

/**
 * CrystalPDFLineBoardHeader Overriden OOTB PDFLineBoardHeader
 */
public class CrystalPDFLineBoardHeader extends PDFLineBoardHeader implements PDFHeader {

	public static String LINEBOARD_ID = "LINEBOARD_ID";
	/** The Constant BRAND_NAMES. */
	public static final String BRAND_NAMES = LCSProperties
			.get("com.crystal.wc.season.CrystalPDFLineBoardHeader.headerImage.brands");

	public static final String webHomeLocation = LCSProperties.get("flexPLM.webHome.location");
	static String wthome = "";
	static String codebase = "";
	static String imageFile = "";

	static PDFGeneratorHelper pgh = new PDFGeneratorHelper();

	static float fixedHeight = 55.0f;
	float vPadding = 5.f;//
	float hPadding = 5.0f;

	float cellPadding = 5.0f;

	static {
		try {
			imageFile = LCSProperties.get("com.crystal.wc.season.CrystalPDFLineBoardHeader.headerImage",
					FormatHelper.formatOSFolderLocation(webHomeLocation) + "/images/flexplm_small.png");
			wthome = WTProperties.getServerProperties().getProperty("wt.home");

			imageFile = wthome + File.separator + imageFile;
			System.out.println("imageFile------->" + imageFile);
		} catch (Exception e) {
			System.out.println("Error initializing PDFLineBoardHeader");
			e.printStackTrace();
		}
	}

	/**
	 * public class constructor.
	 */

	public CrystalPDFLineBoardHeader() {
	}

	/**
	 * public class constructor.
	 * 
	 * @param cols - number of columns that will be in the header
	 */

	public CrystalPDFLineBoardHeader(int cols) {
		super(cols);
	}

	/**
	 * returns another instance of PDFLineBoardHeader with the table filled, which
	 * can be added to a Document
	 * 
	 * @param params
	 * @throws WTException
	 * @return
	 */
	public Element getPDFHeader(Map params) throws WTException {
		try {
			
            // ✅ Check if MethodContext contains "WithQR"
            MethodContext context = MethodContext.getContext();
            String withQRValue = (String) context.get("WithQR");
            System.out.println("keyValue---> " + withQRValue);
            int numColumns = "true".equals(withQRValue) ? 4 : 3; // Decide number of columns based on MethodContext

            // Log the number of columns based on "WithQR" flag
            System.out.println("Number of columns based on MethodContext: " + numColumns);
            
            // Create PDFLineBoardHeader with the appropriate number of columns
            PDFLineBoardHeader plbh = new PDFLineBoardHeader(numColumns);
            plbh.setWidthPercentage(95.0f);
            
            // Adjust column widths based on the number of columns
            float[] widths;
            if (numColumns == 4) {
                widths = new float[]{ 20.0f, 60.0f, 10.0f, 20.0f };  // For 4 columns, use this width distribution
            } else {
                widths = new float[]{ 20.0f, 60.0f, 20.0f };  // For 3 columns, adjust widths accordingly
            }
            plbh.setWidths(widths);            
            
			System.out.println("param attribute ------>" + params);
            // Create the standard cells (image, table data, and brand logo)
            PdfPCell imageCell = createImageCell();
            PdfPCell tableData = createDataCell(params);
            PdfPCell brandLogoCell = createLogoCell(params);

            // Add the first two cells (image, table data)
            plbh.addCell(imageCell);
            plbh.addCell(tableData);

            // If "WithQR" is set in MethodContext, create and add the QR cell before brandLogoCell
            if ("true".equals(withQRValue)) {
                PdfPCell qrImageCell = getImageCell(params);  // Add QR code image cell
                plbh.addCell(qrImageCell);  // Add QR cell as the third column (before brandLogoCell)
                
                //System.out.println("Task Complete  - Reset the MethodContext - i.e. WithQR to false!!");
            	//MethodContext.getContext().put("WithQR", "false");
            }
            
            
            // Add brand logo cell as the last column (third if WithQR is not set, fourth if WithQR is set)
            plbh.addCell(brandLogoCell);
			return plbh;
		} catch (Exception e) {
			throw new WTException(e);
		}
	}

	private PdfPCell createLogoCell(Map params) throws WTException {
		// TODO Auto-generated method stub

		String[] brandNamesArr = BRAND_NAMES.split(",");

		HashMap brandMap = new HashMap();
		for (String s : brandNamesArr) {
			String prop = "com.crystal.wc.season.CrystalPDFLineBoardHeader.brandLogo." + s;

			String imgLocation = LCSProperties.get(prop);

			brandMap.put(s, imgLocation);

		}
		if (!FormatHelper.hasContent((String) params.get(LINEBOARD_ID))) {
			throw new WTException("Can not create PDFLineBoardHeader without LINEBOARD_ID");
		}

		SeasonGroup group = (SeasonGroup) SeasonGroupQuery.findObjectById((String) params.get(LINEBOARD_ID));

		LCSSeason season = (LCSSeason) com.lcs.wc.util.VersionHelper.latestIterationOf(group.getSeasonMaster());
		String seasonName = (String) season.getValue("seasonName");
		String brandSlkey = (String) season.getValue("brand");
		String brandval = (String) season.getFlexType().getAttribute("brand").getAttValueList().getValue(brandSlkey,
				Locale.ENGLISH);

		brandval = brandval.replace(" ", "");
		try {
			imageFile = (String) brandMap.get(brandval);
			if (!FormatHelper.hasContent(imageFile))
				imageFile = "codebase\\rfa\\images\\blank_black.gif";

			wthome = WTProperties.getServerProperties().getProperty("wt.home");

			imageFile = wthome + File.separator + imageFile;

			Image img = Image.getInstance(imageFile);
			int testInt = img.getAlignment();

			img.setAlignment(ALIGN_LEFT);

			PdfPCell cell = new PdfPCell(new Paragraph());
			cell.setCellEvent(new com.lcs.wc.document.ImageCellEvent(img, 10.01f, 0.00f));

			cell.setPadding(10.0f);

			cell.setBackgroundColor(pgh.getColor("HEX000000"));

			cell.setBorderColor(pgh.getColor("WHITE"));
			cell.setBorderWidthRight(1.0f);
			cell.setBorderColorRight(pgh.getColor("WHITE"));
			cell.setHorizontalAlignment(Element.ALIGN_CENTER);
			cell.setFixedHeight(10.0f);

			return cell;
		} catch (Exception e) {
			System.out.println("Error initializing PDFLineBoardHeader");
			e.printStackTrace();
		}

		return null;
	}

	/**
	 * gets the Height for this header
	 * 
	 * @return
	 */
	public float getHeight() {
		return fixedHeight;
	}

	private PdfPCell createImageCell() throws WTException {
		try {

			imageFile = LCSProperties.get("com.crystal.wc.season.CrystalPDFLineBoardHeader.headerImage",
					FormatHelper.formatOSFolderLocation(webHomeLocation) + "/images/flexplm_small.png");
			wthome = WTProperties.getServerProperties().getProperty("wt.home");

			imageFile = wthome + File.separator + imageFile;

			Image img = Image.getInstance(imageFile);
			PdfPCell cell = new PdfPCell(img, true);
			cell.setUseBorderPadding(true);
			cell.setPadding(1.0f);

			cell.setBackgroundColor(pgh.getColor("HEX000000"));

			cell.setBorderColorRight(pgh.getColor("WHITE"));
			cell.setBorderColor(pgh.getColor("WHITE"));
			cell.setBorderWidthRight(1.0f);
			cell.setBorderColorLeft(pgh.getColor("WHITE"));
			cell.setFixedHeight(fixedHeight);
			return cell;
		} catch (Exception e) {
			throw new WTException(e);
		}
	}

	private PdfPCell getImageCell(Map params) {
		try {
			System.out.println("->>>>>!!getimageCell param is - " + params);
			
			if(!params.isEmpty()) {
				System.out.println("qrPathWithName is : "+params.get("qrPathWithName").toString());
			}
			
			String pathOfQRWithQRName = params.get("qrPathWithName").toString();
			System.out.println("qr code is - " + pathOfQRWithQRName);
			
			// If pathOfQR is not provided, throw an exception or handle accordingly
			if (!FormatHelper.hasContent(pathOfQRWithQRName)) {
				throw new WTException("QR Image not provided.");
			}

			// Load the QR code image from the provided path
			Image img = Image.getInstance(pathOfQRWithQRName);

			// Optional max size for QR image inside the cell (in points, 1cm ~ 28.35pt)
			float maxWidth = 50f;
			float maxHeight = 50f;
			img.scaleToFit(maxWidth, maxHeight); // scales proportionally if needed

			// Create a PdfPCell, with small padding and no border
			PdfPCell qrImageCell = new PdfPCell(img, false); 
			qrImageCell.setPadding(4f); // small gap around image
			qrImageCell.setBorder(PdfPCell.NO_BORDER);
			qrImageCell.setHorizontalAlignment(Element.ALIGN_CENTER);
			qrImageCell.setVerticalAlignment(Element.ALIGN_MIDDLE);

			System.out.println("QR inserted in PDF - Success");

			return qrImageCell; // Return the cell containing the QR code image
		} catch (Exception e) {
			e.printStackTrace();
			return null; // Return null if there was an error
		}
	}

	private PdfPCell createDataCell(Map params) throws WTException {
		try {
			if (!FormatHelper.hasContent((String) params.get(LINEBOARD_ID))) {
				throw new WTException("Can not create PDFLineBoardHeader without LINEBOARD_ID");
			}

			SeasonGroup group = (SeasonGroup) SeasonGroupQuery.findObjectById((String) params.get(LINEBOARD_ID));

			String gNameAtt = group.getFlexType().getAttribute("name").getAttDisplay() + ":";
			String gName = (String) group.getValue("name");

			LCSSeason season = (LCSSeason) com.lcs.wc.util.VersionHelper.latestIterationOf(group.getSeasonMaster());
			String seasonNameAtt = WTMessage.getLocalizedMessage(RB.SEASON, "season_LBL", RB.objA);
			String seasonName = (String) season.getValue("seasonName");

			GenerateQR generateQR = new GenerateQR();
			String pathOfQR = generateQR.QRCodeMethod(gName);

			System.out.println("pathOfQR------->" + pathOfQR);
			params.put("qrPathWithName", pathOfQR);

			String viewId = "";
			String vName = "";
			if (FormatHelper.hasContent((String) group.getValue("viewId"))) {
				viewId = (String) group.getValue("viewId");
				ColumnList cl = (ColumnList) SeasonGroupQuery.findObjectById(viewId);
				vName = cl.getDisplayName();
			}

			PdfPTable table = new PdfPTable(2);

			ArrayList alLabels = new ArrayList();
			ArrayList alValues = new ArrayList();

			alLabels.add(gNameAtt.toUpperCase());
			alLabels.add(seasonNameAtt.toUpperCase() + ":");
			System.out.println("gNameAtt----->" + gName);
			System.out.println("seasonNameAtt---->" + seasonName);
			System.out.println("vName----->" + vName);

			alValues.add(gName);
			alValues.add(seasonName);

			if (FormatHelper.hasContent(viewId)) {
				alLabels.add("VIEW:");
				alValues.add(vName);
			}

			for (int i = 0; i < alLabels.size(); i++) {

				Font ff = pgh.getCellFont("FORMLABEL", null, "10");
				ff.setColor(255, 255, 255);
				Paragraph ph1 = pgh.multiFontPara((String) alLabels.get(i), ff);
				ph1.getFont().setColor(255, 255, 255);
				PdfPCell cell = new PdfPCell(ph1);

				cell.setBackgroundColor(pgh.getColor("HEX000000"));
				cell.setBorderColor(pgh.getCellBGColor("BORDERED_BLOCK", null));
				cell.setBorderWidth(0.0f);
				cell.setHorizontalAlignment(Element.ALIGN_RIGHT);
				cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
				table.addCell(cell);

				ff = pgh.getCellFont("FORMLABEL", null, "10");
				ff.setColor(255, 255, 255);
				ph1 = pgh.multiFontPara((String) alValues.get(i), ff);
				ph1.getFont().setColor(255, 255, 255);
				cell = new PdfPCell(ph1);

				cell.setBackgroundColor(pgh.getColor("HEX000000"));
				cell.setBorderColor(pgh.getCellBGColor("BORDERED_BLOCK", null));
				cell.setBorderWidth(0.0f);
				cell.setHorizontalAlignment(Element.ALIGN_LEFT);
				cell.setVerticalAlignment(Element.ALIGN_MIDDLE);
				table.addCell(cell);

			}

			PdfPCell tableCell = new PdfPCell(table);
			tableCell.setPadding(4.0f);
			tableCell.setBackgroundColor(pgh.getColor("HEX000000"));
			tableCell.setBorderColor(pgh.getColor("WHITE"));
			tableCell.setBorderWidthLeft(0.0f);
			tableCell.setBorderColorLeft(pgh.getColor("WHITE"));
			tableCell.setHorizontalAlignment(Element.ALIGN_LEFT);
			tableCell.setBorderColorRight(pgh.getColor("WHITE"));
			tableCell.setVerticalAlignment(Element.ALIGN_JUSTIFIED);
			tableCell.setFixedHeight(fixedHeight);

			return tableCell;
		} catch (Exception e) {
			throw new WTException(e);
		}
	}

}
