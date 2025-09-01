package com.infernalwhaler.springbootsearchrestapi.dto;

/**
 * @author Sdeseure
 * @project springboot-search-rest-api
 * @date 1/09/2025
 */

public record OrderResponse(String orderTrackingNumber, String status, String message) {
}
