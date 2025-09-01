package com.infernalwhaler.springbootsearchrestapi.exception;

/**
 * @author Sdeseure
 * @project springboot-search-rest-api
 * @date 1/09/2025
 */

public class PaymentException extends RuntimeException {

    public PaymentException(final String message) {
        super(message);
    }
}
