package com.infernalwhaler.springbootsearchrestapi.dto;

import com.infernalwhaler.springbootsearchrestapi.model.Order;
import com.infernalwhaler.springbootsearchrestapi.model.Payment;

/**
 * @author Sdeseure
 * @project springboot-search-rest-api
 * @date 1/09/2025
 */

public record OrderRequest(Order order, Payment payment) {
}
