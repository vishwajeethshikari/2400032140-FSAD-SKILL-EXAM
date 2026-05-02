package com.klef.fsad.exam.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.klef.fsad.exam.model.Model;
import com.klef.fsad.exam.repoistory.Paymentrepository;

@Service
public class PaymentService {

    @Autowired
    private Paymentrepository paymentrepository;

    // Add Payment
    public Model addPayment(Model payment) {
        if (payment.getPaymentId() == null) {
            throw new RuntimeException("Payment ID must not be null");
        }
        return paymentrepository.save(payment);
    }

    // Get All Payments
    public List<Model> getAllPayments() {
        return paymentrepository.findAll();
    }
}