package com.project.product.controller;

import com.project.product.constants.ProductConstants;
import com.project.product.dto.FullProductDto;
import com.project.product.dto.ProductDto;
import com.project.product.dto.ResponseDto;
import com.project.product.service.IProductService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@AllArgsConstructor
@RequestMapping(path = "/products", produces = {MediaType.APPLICATION_JSON_VALUE})
@Validated
@CrossOrigin(origins = "http://localhost:3000")
public class ProductController {
    private IProductService productService;

    @PutMapping("/update")
    ResponseEntity<ResponseDto> updateDto(@RequestBody ProductDto productDto){
        boolean isUpdated = productService.updateProduct(productDto);
        if(isUpdated){
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseDto(ProductConstants.STATUS_200, ProductConstants.MESSAGE_200));
        }
        else{
            return ResponseEntity.status(HttpStatus.EXPECTATION_FAILED)
                    .body(new ResponseDto(ProductConstants.STATUS_417, ProductConstants.MESSAGE_417_UPDATE));
        }
    }

    @DeleteMapping("/delete/{id}")
    ResponseEntity<ResponseDto> deleteDto( @PathVariable long id){
        boolean isDeleted = productService.deleteProduct(id);
        if(isDeleted){
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseDto(ProductConstants.STATUS_200, ProductConstants.MESSAGE_200));
        }
        else{
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ResponseDto(ProductConstants.STATUS_417, ProductConstants.MESSAGE_417_DELETE));
        }
    }

    @GetMapping("/fetchAll")
    public ResponseEntity<List<FullProductDto>> fetchAllProducts() {

        List<FullProductDto> products = productService.fetchAllProducts();

        return ResponseEntity.status(HttpStatus.OK)
                .body(products);
    }
}
