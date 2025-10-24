package com.jeremiasAvero.ProductsAPIRest.application.brand.exception;

public class BrandNotFoundException extends RuntimeException {
    public BrandNotFoundException(Long id, String name) {

        super("Brand not found with " + id == null ?"name:" + name : "id: " + Long.toString(id));
    }
}
