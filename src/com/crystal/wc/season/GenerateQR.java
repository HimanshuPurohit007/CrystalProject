package com.crystal.wc.season;

import java.io.File;


import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;


public class GenerateQR {
	
	private static final String STORAGE_PATH = "E:\\ptc\\Windchill_10.1\\Windchill\\codebase\\rfa\\temp\\pdfexport\\images\\";  // Change this path based on your OS
	
	public String QRCodeMethod(String seasonName) {
		System.out.println("<<-------------------Handling Event with Plugin--------------->>");
		
		

        // Ensure storage directory exists
        File storageDir = new File(STORAGE_PATH);
        if (!storageDir.exists()) {
            storageDir.mkdirs();
        }

        // Generate and save QR code
        String qrFilePath = generateQRCode(seasonName);

        // Retrieve existing QR code path
        String qrPath = getQRCodePath(seasonName);
        if (qrPath != null) {
            System.out.println("QR Code found at: " + qrPath);
        }
		return qrPath;
		
	}
	
    public static String generateQRCode(String seasonName) {
        try {
            // Data to encode in QR Code
            String qrData = seasonName;
            String fileName = " " + seasonName + ".png";
            //Path filePath = Paths.get(STORAGE_PATH + fileName); //java>1.7
            File filePath = new File(STORAGE_PATH + fileName);

            // Generate QR Code
            BitMatrix matrix = new MultiFormatWriter().encode(qrData, BarcodeFormat.QR_CODE, 200, 200);
           // MatrixToImageWriter.writeToPath(matrix, "PNG", filePath);
            
         // Write QR code to file
            File file = new File(filePath.toString());  // Convert Path to File
            MatrixToImageWriter.writeToFile(matrix, "PNG", file);

            System.out.println("QR Code saved at: " + filePath);
            return filePath.toString();
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    public static String getQRCodePath(String seasonName) {
        String fileName = " " + seasonName + ".png";
        //Path filePath = Paths.get(STORAGE_PATH + fileName);
        File filePath = new File(STORAGE_PATH + fileName);
        
        if (filePath.exists()) {
            return filePath.toString();
        } else {
            System.out.println("QR Code not found for: " + seasonName);
            return null;
        }
    }

}
