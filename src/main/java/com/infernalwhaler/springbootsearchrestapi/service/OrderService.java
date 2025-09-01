package com.infernalwhaler.springbootsearchrestapi.service;

import com.infernalwhaler.springbootsearchrestapi.dto.OrderRequest;
import com.infernalwhaler.springbootsearchrestapi.dto.OrderResponse;

/**
 * @author Sdeseure
 * @project springboot-search-rest-api
 * @date 1/09/2025
 */

public interface OrderService {

    OrderResponse placeOrder(OrderRequest orderRequest);
}
