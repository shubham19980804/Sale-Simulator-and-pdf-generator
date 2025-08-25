package com.lib.controller;

import java.util.List;

import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.lib.model.Sale;
import com.lib.service.PdfGeneratorService;
import com.lib.service.Service1Client;

@RestController
@RequestMapping("/pdf-service")
public class PdfController {
    private final Service1Client service1Client;
    private final PdfGeneratorService pdfGeneratorService;

    public PdfController(Service1Client service1Client, PdfGeneratorService pdfGeneratorService) {
        this.service1Client = service1Client;
        this.pdfGeneratorService = pdfGeneratorService;
    }

    @GetMapping("/generate")
    public ResponseEntity<byte[]> generatePdfReport() {
        try {
            List<Sale> sales = service1Client.fetchSalesDetails();
            byte[] pdf = pdfGeneratorService.generatePdf(sales);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDisposition(ContentDisposition.attachment().filename("sales_report.pdf").build());
            return new ResponseEntity<>(pdf, headers, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}


//////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////




  /*  @GetMapping("/updateDate")
    public ResponseEntity<byte[]> updateDate(@RequestParam String oldDate, @RequestParam String newDate) {
        try {
            byte[] updatedPdf = pdfGeneratorService.replaceDateInPdf(oldDate, newDate);

            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDisposition(ContentDisposition.attachment().filename("updated_sales_report.pdf").build());

            return new ResponseEntity<>(updatedPdf, headers, HttpStatus.OK);
        } catch (Exception e) {
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

}*/