package com.appsdeveleoperblog.ws.products.service;

import com.appsdeveleoperblog.ws.products.model.CreateProductRestModel;

public interface ProductService {

    String createProduct(CreateProductRestModel productModel) throws Exception;
}
