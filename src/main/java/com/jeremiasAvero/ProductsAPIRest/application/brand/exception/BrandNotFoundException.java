package com.jeremiasAvero.ProductsAPIRest.application.brand.exception;

public class BrandNotFoundException extends RuntimeException {
    public BrandNotFoundException(Long id) {
        super("Brand not found: " + id);
    }
}
