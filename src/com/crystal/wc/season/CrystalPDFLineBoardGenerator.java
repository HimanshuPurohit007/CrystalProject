package com.crystal.wc.season;
import java.util.*;
import java.io.*;

import com.lcs.wc.util.*;
import com.lcs.wc.document.*;
import com.lcs.wc.client.web.*;
import com.lcs.wc.client.*;
import com.lcs.wc.client.web.pdf.*;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;

import wt.util.*;

import com.lcs.wc.season.PDFLineBoardGenerator;
import com.lcs.wc.season.PDFLineBoardPageHeaderGenerator;
import com.lcs.wc.season.SeasonGroup;

public class CrystalPDFLineBoardGenerator extends PDFLineBoardGenerator {
	public static final String defaultCharsetEncoding = LCSProperties.get("com.lcs.wc.util.CharsetFilter.Charset","UTF-8");
	public static String LINEBOARD_ID = "LINEBOARD_ID";
	public static String DATA = "DATA";
	public static String HEADER_HEIGHT = "HEADER_HEIGHT";
	public static ArrayList<String> alFileList = new ArrayList<String>();
	//private static Map classMap = null;
	private SeasonGroup group = null;
	private Map<Object, Object> columnMap = null;
	private Vector<Object> attList = new Vector<Object>();
    private String groupName = "";
    private String userName = ClientContext.getContext().getUser().getName();
    private String fileOutName = "";
    private String outputFile = "";
	private Collection<Object> data;
    private Map<Object, Object> params = new HashMap<Object, Object>();
    public static String baseUrl = "";
    public static String returnURL = "";
    String techPackStatus = "";
    public Rectangle ps = PageSize.LETTER;
    public boolean landscape = false;
    private PDFHeader pdfHeader = null;
    private PdfWriter pw = null;
    public static ClassLoadUtil clu = null;
    public float cellHeight = 15.0f;
    float hhFudge = 20.0f + cellHeight;
    public String fontClass = "TABLESECTIONHEADER";
    public String outputLocation = "";
    CrystalPDFLineBoardHeader pdfhead = new CrystalPDFLineBoardHeader();
    PDFGeneratorHelper pgh = new PDFGeneratorHelper();
    public static boolean DEBUG = LCSProperties.getBoolean("com.lcs.wc.product.PDFLineBoardGenerator");
    String propertyFile = null;
    PDFLineBoardPageHeaderGenerator plbphg = new PDFLineBoardPageHeaderGenerator();
	static{
		try{
            WTProperties.getServerProperties().getProperty("wt.codebase.location");
            WTProperties.getServerProperties().getProperty("wt.home");
            baseUrl = LCSProperties.get("com.lcs.wc.client.web.PDFGenerator.webFolder");
        }catch(Exception e){
        	if(DEBUG) { 
        		LCSLog.debug("Error initializing cache for CrystalPDFLineBoardGenerator");}
	            e.printStackTrace();
	        }
	    }

	    /** Creates a new instance of PDFProductSpecificationGenerator
	     * @param config The specificaiton for which to generate a PDF Specification
	     * @throws WTException
	     */
	    public CrystalPDFLineBoardGenerator(SeasonGroup group, Map<Object, Object> columnMap, Vector<Object> attList, Collection<Object> data) throws WTException{
	    	super( group,  columnMap,  attList,  data);
	    	this.group = group;
	        if (((String)this.group.getValue("pageOrientation")).toLowerCase().equals("landscape")) {
	            this.landscape = true;
	        }
	        if (((String)this.group.getValue("paperSize")).toLowerCase().equals("letter")) {
	            this.ps = PageSize.LETTER;
	        } else if (((String)this.group.getValue("paperSize")).toLowerCase().equals("legal")) {
	            this.ps = PageSize.LEGAL;
	        } else if (((String)this.group.getValue("paperSize")).toLowerCase().equals("11x17")) {
	            this.ps = PageSize._11X17;
	        } else if (((String)this.group.getValue("paperSize")).toLowerCase().equals("a0")) {
	            this.ps = PageSize.A0;
	        } else if (((String)this.group.getValue("paperSize")).toLowerCase().equals("a1")) {
	            this.ps = PageSize.A1;
	        } else if (((String)this.group.getValue("paperSize")).toLowerCase().equals("a2")) {
	            this.ps = PageSize.A2;
	        } else if (((String)this.group.getValue("paperSize")).toLowerCase().equals("a3")) {
	            this.ps = PageSize.A3;
	        } else if (((String)this.group.getValue("paperSize")).toLowerCase().equals("a4")) {
	            this.ps = PageSize.A4;
	        } else if (((String)this.group.getValue("paperSize")).toLowerCase().equals("a5")) {
	            this.ps = PageSize.A5;
	        } else if (((String)this.group.getValue("paperSize")).toLowerCase().equals("b0")) {
	            this.ps = PageSize.B0;
	        } else if (((String)this.group.getValue("paperSize")).toLowerCase().equals("b1")) {
	            this.ps = PageSize.B1;
	        } else if (((String)this.group.getValue("paperSize")).toLowerCase().equals("b2")) {
	            this.ps = PageSize.B2;
	        } else if (((String)this.group.getValue("paperSize")).toLowerCase().equals("b3")) {
	            this.ps = PageSize.B3;
	        } else if (((String)this.group.getValue("paperSize")).toLowerCase().equals("b4")) {
	            this.ps = PageSize.B4;
	        } else if (((String)this.group.getValue("paperSize")).toLowerCase().equals("b5")) {
	            this.ps = PageSize.B5;
	        }
	        this.columnMap = columnMap;
	        this.attList = attList;
	        this.data = data;
	        this.groupName = (String)this.group.getValue("name");
	        this.groupName = FormatHelper.replaceCharacter(this.groupName, ":", "_");
	        init();
	    }

	    public CrystalPDFLineBoardGenerator(SeasonGroup group, Map<Object, Object> columnMap, Vector<Object> attList, Collection<Object> data, String propertyFile) throws WTException{
	    	
	    	super(group,columnMap,attList,data,propertyFile);
	    	this.group = group;
	        if (((String)this.group.getValue("pageOrientation")).toLowerCase().equals("landscape")) {
	            this.landscape = true;
	        }
	        this.columnMap = columnMap;
	        this.attList = attList;
	        this.data = data;
	        this.groupName = (String)this.group.getValue("name");
	        this.groupName = FormatHelper.replaceCharacter(this.groupName, ":", "_");
	        this.propertyFile = propertyFile;
	        init();
	    }

	    private void init() throws WTException{
	    	LCSLog.debug("-----init--");
	        try{
	            if(FormatHelper.hasContent(this.propertyFile)){
	                clu = new ClassLoadUtil(this.propertyFile);
	                if(DEBUG) { LCSLog.debug("------------this.propertyFile----------"+this.propertyFile);}
	            }
	            else{
	                clu = new ClassLoadUtil(FileLocation.lineBoardProperties);
	                if(DEBUG) { LCSLog.debug("------------FileLocation.lineBoardProperties--VVVVVVV--------"+FileLocation.lineBoardProperties);}
	            }

	            String lineBoardId = FormatHelper.getObjectId(this.group);

	            fileOutName = "LineBoard_" + groupName + "_" + userName + ".pdf";
	            fileOutName = FormatHelper.formatRemoveProblemFileNameChars(fileOutName);

	            params.put(LINEBOARD_ID, lineBoardId);

	            plbphg.headerTextLeft= "Line Board";
	            plbphg.headerTextCenter= (String)this.group.getValue("name") + " - " + new Date();

	            boolean useHeader = false;
	            if(clu.getClass("HEADER") != null){
	                useHeader = true;
	            }
	            Object header = clu.getClass("HEADER");
	            if(useHeader && header != null){
	                pdfHeader = (PDFHeader)((PDFHeader)header).getPDFHeader(params);
	            }
	            if(useHeader && pdfHeader != null){
	                float h = pdfHeader.getHeight() + hhFudge;
	                if(DEBUG) { LCSLog.debug("header height ==== "+h);}
	                if(DEBUG) { LCSLog.debug("hhFudge == "+hhFudge);}
	                Float hheight = new Float(h);
	                params.put(HEADER_HEIGHT, hheight);
	            }
	            else{
	                params.put(HEADER_HEIGHT, new Float(0));
	            }
	        }
	        catch(Exception e){
	            e.printStackTrace();
	            throw new WTException(e);
	        }
	    }

	    /** Generates the PDF document for the Spec
	     *
	     * @throws WTException
	     * @return the url to the generated document
	     */
	    @SuppressWarnings("unchecked")
		public String generateLineBoard() throws WTException{
	        try{
	        	System.out.println("------------------------Hellllllllllllllllllllllllllllllll");
	        	alFileList.clear();
	            plbphg.fontClass = this.fontClass;
	            Document doc = prepareDocument();
	            doc.open();
	            Collection<Object> keys = clu.getKeyList();
	            if(DEBUG) { LCSLog.debug("keys ="+keys);}
	            if(keys.contains("HEADER")){
	                keys.remove("HEADER");
	            }

	            Map<Object, Object> tParams = null;
	            Iterator<Object> i = keys.iterator();
	            int x = 0;
	            while(i.hasNext()){
	                String key = (String)i.next();
	                Object obj = clu.getClass(key);

	                tParams = new HashMap<Object, Object>();
	                tParams.putAll(params);
	                if(clu.getParams(key) != null){
	                    tParams.putAll(clu.getParams(key));
	                }

	                if(obj instanceof PDFContent){
	                    PDFContent content = (PDFContent)obj;
	                    if (content instanceof CrystalLineBoardPDFGenerator) {
	                    	System.out.println("-------------helloo---333333");
	                        ((CrystalLineBoardPDFGenerator)content).setColumnMap(this.columnMap);
	                        ((CrystalLineBoardPDFGenerator)content).setAttList(this.attList);
	                        ((CrystalLineBoardPDFGenerator)content).setData(this.data);
	                        if(DEBUG) { LCSLog.debug("------------------$$$$$$$$$$$$$$$$$$$------------222----content-----"+content);}
	                    }
	                    if(DEBUG) { LCSLog.debug("-----content---"+content);}
	                    Element e =((CrystalLineBoardPDFGenerator)content).getPDFContent(tParams, doc, pw);

	                    x++;
	                    if(pdfHeader != null){
	                        doc.add(pdfHeader);
	                        doc.add(new Paragraph(" "));
	                    }
	                    doc.add(e);

	                }
	                if(i.hasNext()){
	                    doc.newPage();
	                }
	            }
	            if(x < 1){
	                doc.add(pgh.multiFontPara(WTMessage.getLocalizedMessage ( RB.PRODUCT, "noPagesGeneratedForSpec_MSG", RB.objA ) ));
	            }
	            doc.close();

	            System.out.println("File List: " + alFileList);
                if(alFileList!=null) {
                	Iterator<String> itr = alFileList.iterator();
                	while(itr.hasNext()) {
                		String fname = itr.next();
                		System.out.println("FILE NAME BEFORE DELETION : " + fname);
                		File file = new File(fname);
                		if(file.exists())
                			file.delete();
                	}
                }
	            
	            return returnURL;
	        }
	        catch(Exception e){
	            e.printStackTrace();
	            throw new WTException(e);
	        }
	    }

	    private Document prepareDocument() throws WTException{
	        try{
	            String outDirStr = "";

	            if(FormatHelper.hasContent(this.outputLocation)){
	                outDirStr = this.outputLocation;
	            }
	            else{
	                outDirStr = FileLocation.PDFDownloadLocationFiles;
	            }

	            File outFile = new File(outDirStr, fileOutName);

	            outFile = FileRenamer.rename(outFile);
	            fileOutName = outFile.getName();
	            outputFile = outFile.getAbsolutePath();

	            FileOutputStream outStream = new FileOutputStream(outFile);

	            Document pdfDoc = new Document();
	            pdfDoc.setMargins(5.0f,5.0f, cellHeight,8.0f);

	            pw = PdfWriter.getInstance(pdfDoc, outStream);
	            pw.setPageEvent(plbphg);

	            if(this.landscape){
	                pdfDoc.setPageSize(this.ps.rotate());
	            }
	            else{
	                pdfDoc.setPageSize(this.ps);
	            }

	            fileOutName = java.net.URLEncoder.encode(fileOutName, defaultCharsetEncoding);

	            // has trailing file.separator
	            String filepath = FormatHelper.formatOSFolderLocation(FileLocation.PDFDownloadLocationFiles);

				// Set the URL for this generated temp file
	            returnURL = filepath + fileOutName;

	            return pdfDoc;
	        }
	        catch(Exception e){
	            e.printStackTrace();
	            throw new WTException(e);
	        }
	    }
	    /** sets the page size for teh generated document
	     *
	     * NOTE: Use com.lcs.wc.client.web.pdf.PDFPageSize to get the correct
	     * page sizes
	     * @param pageSize
	     */
	    public void setPageSize(Rectangle pageSize){
	        this.ps = pageSize;
	    }
	    /** sets whether or not the generated document should use landscape orientation
	     * @param landscape
	     */
	    public void setLandscape(boolean landscape){
	        this.landscape = landscape;
	    }
	    /** Gets the path to the PDF file once it is generated
	     * @return the path to the PDF file
	     */
	    public String getFilePath(){
	        return this.outputFile;
	    }
	    /** Gets the collection of data to be rendered
		 * @return the collection of data to be rendered
		 */
	    public Collection<Object> getData(){
	        return this.data;
	    }
	    /** sets the collection of data to be rendered
	     * @param data
	     */
	    @SuppressWarnings({ "rawtypes", "unchecked" })
		public void setData(Collection data) {
	        this.data = data;
	    }

	    public static void debug(String msg){
        if(DEBUG){
            if(DEBUG) { LCSLog.debug(msg);}
        }
    }
}