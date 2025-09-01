package com.infernalwhaler.springbootsearchrestapi.repository;

import com.infernalwhaler.springbootsearchrestapi.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * @author Sdeseure
 * @project springboot-search-rest-api
 * @date 1/09/2025
 */

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}
