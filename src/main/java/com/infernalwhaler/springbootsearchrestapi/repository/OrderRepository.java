package com.infernalwhaler.springbootsearchrestapi.repository;

import com.infernalwhaler.springbootsearchrestapi.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author Sdeseure
 * @project springboot-search-rest-api
 * @date 1/09/2025
 */

public interface OrderRepository extends JpaRepository<Order, Long> {
}
