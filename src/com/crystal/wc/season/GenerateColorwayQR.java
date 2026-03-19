package com.crystal.wc.season;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;

import javax.imageio.ImageIO;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;

public class GenerateColorwayQR {

    private static final String STORAGE_PATH = "E:\\ptc\\Windchill_10.1\\Windchill\\codebase\\rfa\\temp\\pdfexport\\images\\colorwayQr\\";

    // New method: Generate QR using qrContent (not colorway number!)
    public String generateQRCode(String qrContent, String colorwayForFileName) {
        try {
            System.out.println("<<--- Generating QR Code for Colorway: " + colorwayForFileName + " with Content --->>");
            System.out.println("QR Content: " + qrContent);

            // Make sure directory exists
            File dir = new File(STORAGE_PATH);
            if (!dir.exists()) {
                dir.mkdirs();
            }

            // Clean the colorway string for file name (remove spaces, special characters)
            String safeFileName = colorwayForFileName.replaceAll("[^a-zA-Z0-9_\\-]", "_");

            // Save the QR as PNG
            String fileName = safeFileName + ".png";
            File file = new File(STORAGE_PATH + fileName);

            // Create QR Code
            BitMatrix matrix = new MultiFormatWriter().encode(qrContent, BarcodeFormat.QR_CODE, 200, 200);

            // Save as PNG
            BufferedImage image = MatrixToImageWriter.toBufferedImage(matrix);
            ImageIO.write(image, "PNG", file);

            return file.getAbsolutePath();
        } catch (WriterException e) {
            e.printStackTrace();
            return null;
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
