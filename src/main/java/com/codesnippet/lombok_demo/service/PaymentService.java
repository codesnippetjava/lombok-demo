package com.codesnippet.lombok_demo.service;

import lombok.extern.slf4j.Slf4j;

import org.springframework.stereotype.Service;

@Service
@Slf4j
public class PaymentService {

    public void processPayment() {
        log.info("Payment processing started");
        log.debug("Calling payment gateway");
    }
}
