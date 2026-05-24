package com.project.product.controller;

import com.project.product.service.IPdfExtractorService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@AllArgsConstructor
@RequestMapping(path = "/pdf", produces = {MediaType.APPLICATION_JSON_VALUE})
@Validated
@CrossOrigin(origins = "http://localhost:3000")
public class PdfExtractorController {
    private final IPdfExtractorService pdfExtractorService;

    @PostMapping("/upload")
    public ResponseEntity<byte[]> uploadPdf(@RequestParam("file") MultipartFile file) {

        try {
            byte[] csvData = pdfExtractorService.processPdfToCsv(file);

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=file.csv")
                    .contentType(MediaType.parseMediaType("text/csv"))
                    .body(csvData);

        } catch (Exception e) {
            return  ResponseEntity.internalServerError()
                    .body(("Error processing PDF: " + e.getMessage()).getBytes());
        }
    }
}
