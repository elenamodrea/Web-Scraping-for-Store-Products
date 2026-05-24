package com.project.product.service;

import org.springframework.web.multipart.MultipartFile;

public interface IPdfExtractorService {
    byte[] processPdfToCsv(MultipartFile file) throws Exception;

}
