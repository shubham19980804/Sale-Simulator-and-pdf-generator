package com.lib.service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;
import com.lib.model.Sale;

import lombok.*;

@Service
public class PdfGeneratorService {
    public byte[] generatePdf(java.util.List<Sale> sales) throws IOException, Exception {
        Document document = new Document();
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        try {
			PdfWriter.getInstance(document, outputStream);
		} catch (DocumentException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
        document.open();

        document.add(new Paragraph("Sales Report"));
        document.add(new Paragraph(" ")); // Add a blank line

        for (Sale sale : sales) {
            document.add(new Paragraph("Name: " + sale.getName()));
            document.add(new Paragraph("Price: " + sale.getPrice()));
            document.add(new Paragraph("Quantity: " +sale.getQuantity()));
            document.add(new Paragraph(" ")); // Add a blank line
        }

        document.close();
        return outputStream.toByteArray();
    }
}

/////////////////////////////////////Below code is for pdf date edit /////////////////////////////////////////////////////////////////////////////////////

/*
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.List;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.util.List;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.springframework.core.io.ClassPathResource;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;

@Service
public class PdfGeneratorService {

    public byte[] replaceDateInPdf(String oldDate, String newDate) throws IOException {
        // Load the PDF from resources folder
        File pdfFile = new ClassPathResource("Bill.pdf").getFile();
        PDDocument document = PDDocument.load(pdfFile);

        try {
            // Read text from the PDF
            PDFTextStripper textStripper = new PDFTextStripper();
            String pdfContent = textStripper.getText(document);

            if (pdfContent.contains(oldDate)) {
                // Get the page where the date is located (assuming it's on the first page)
                PDPage page = document.getPage(0);

                // Calculate the position to overwrite the old date (this may need adjustments)
                PDRectangle mediaBox = page.getMediaBox();
                float x = 300; // X-coordinate (adjust based on the actual position in your PDF)
                float y = mediaBox.getHeight() - 150; // Y-coordinate (adjust as needed)

                // Overwrite the old date
                try (PDPageContentStream contentStream = new PDPageContentStream(document, page, PDPageContentStream.AppendMode.OVERWRITE, true)) {
                    contentStream.beginText();
                    contentStream.setFont(PDType1Font.HELVETICA_BOLD, 12);
                    contentStream.newLineAtOffset(x, y);
                    contentStream.showText(newDate); // Add the new date
                    contentStream.endText();
                }
            }

            // Save the modified PDF to a byte array
            ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
            document.save(outputStream);
            return outputStream.toByteArray();
        } finally {
            document.close();
        }
    }
}*/
