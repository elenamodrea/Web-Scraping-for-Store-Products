package com.project.product.service.impl;

import com.project.product.constants.PdfExtractorConstants;
import com.project.product.exception.PdfEncryptedException;
import com.project.product.exception.PdfParsingException;
import com.project.product.service.IPdfExtractorService;
import org.springframework.stereotype.Service;
import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;
import org.springframework.web.multipart.MultipartFile;

import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

@Service
public class PdfExtractorServiceImpl implements IPdfExtractorService {

    @Override
    public byte[] processPdfToCsv(MultipartFile file) throws Exception {
        String text;
        text = parsePdf(file);
        List<ProductRow> items = extractItems(text);
        return generateCsv(items);
    }

    private String parsePdf(MultipartFile file) throws Exception {

        PDDocument document = Loader.loadPDF(file.getInputStream().readAllBytes());

        if (document.isEncrypted()) {
            throw new PdfEncryptedException(PdfExtractorConstants.PDF_ENCRYPTED);
        }

        PDFTextStripper stripper = new PDFTextStripper();
        String text = stripper.getText(document);

        document.close();
        return text;
    }

    private List<ProductRow> extractItems(String text) {

        List<ProductRow> items = new ArrayList<>();

        String[] lines = text.split("\n");

        for (String line : lines) {

            if (line.trim().isEmpty()) continue;
            if (!line.contains("H87")) continue;

            try {
                Matcher priceMatcher = Pattern.compile("([\\d]+\\.[\\d]+)\\s*(RON|EUR|USD)").matcher(line);

                double price = 0;
                String currency = "";

                if (priceMatcher.find()) {
                    price = Double.parseDouble(priceMatcher.group(1));
                    currency = priceMatcher.group(2);
                }

                Matcher qtyMatcher = Pattern.compile("-?\\d+\\s+(-?\\d+)\\s+H87").matcher(line);


                int quantity = Integer.MIN_VALUE;

                if (qtyMatcher.find()) {
                    quantity = Integer.parseInt(qtyMatcher.group(1));

                }

                Matcher codeMatcher = Pattern.compile("(\\d{5,}[A-Z])").matcher(line);

                String code = "";

                if (codeMatcher.find()) {
                    code = codeMatcher.group(1);
                }

                String name = "";

                if (!code.isEmpty() && line.contains(code)) {
                    String afterCode = line.substring(line.indexOf(code) + code.length());

                    name = afterCode.replaceAll("-?\\d+(\\.\\d+)?\\s*$", "").trim();
                }

                items.add(new ProductRow(code, name, price, quantity, currency));

            } catch (Exception e) {
                System.out.println("There is a problem in parsing this line: " + line + ": " + e);
            }
            if (items.isEmpty()) {
                throw new PdfParsingException(PdfExtractorConstants.PDF_PARSING_ERROR);
            }
        }

        return items;
    }

    private byte[] generateCsv(List<ProductRow> items) {

        StringBuilder sb = new StringBuilder();

        sb.append("Cod Produs,Denumire produs,Pret Unitar,Moneda,Cantitate\n");

        for (ProductRow item : items) {

            sb.append(item.code()).append(",")
                    .append(item.name()).append(",")
                    .append(item.price()).append(",")
                    .append(item.currency()).append(",")
                    .append(item.quantity()).append("\n");
        }

        return sb.toString().getBytes(StandardCharsets.UTF_8);
    }

    private record ProductRow(String code, String name, double price, int quantity, String currency) {
    }
}
