package com.infernalwhaler.springbootsearchrestapi.service.impl;

import com.infernalwhaler.springbootsearchrestapi.dto.OrderRequest;
import com.infernalwhaler.springbootsearchrestapi.dto.OrderResponse;
import com.infernalwhaler.springbootsearchrestapi.exception.PaymentException;
import com.infernalwhaler.springbootsearchrestapi.model.Order;
import com.infernalwhaler.springbootsearchrestapi.model.Payment;
import com.infernalwhaler.springbootsearchrestapi.repository.OrderRepository;
import com.infernalwhaler.springbootsearchrestapi.repository.PaymentRepository;
import com.infernalwhaler.springbootsearchrestapi.service.OrderService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

/**
 * @author Sdeseure
 * @project springboot-search-rest-api
 * @date 1/09/2025
 */

@Service
public class OrderServiceImpl implements OrderService {

    private final OrderRepository orderRepository;
    private final PaymentRepository paymentRepository;

    public OrderServiceImpl(OrderRepository orderRepository, PaymentRepository paymentRepository) {
        this.orderRepository = orderRepository;
        this.paymentRepository = paymentRepository;
    }

    @Override
    @Transactional(rollbackFor = PaymentException.class)
    public OrderResponse placeOrder(final OrderRequest orderRequest) {
        final Order order = orderRequest.order();
        order.setStatus("In PROGRESS");
        order.setOrderTrackingNumber(UUID.randomUUID().toString());
        orderRepository.save(order);

        final Payment payment = orderRequest.payment();
        if (!payment.getType().equalsIgnoreCase("DEBIT")) {
            throw new PaymentException("Payment type not supported");
        }
        payment.setOrderId(order.getId());
        paymentRepository.save(payment);

        return new OrderResponse(order.getOrderTrackingNumber(), order.getStatus(), "SUCCESS");
    }
}
