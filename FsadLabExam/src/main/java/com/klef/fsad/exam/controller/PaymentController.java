package com.klef.fsad.exam.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.klef.fsad.exam.model.Model;
import com.klef.fsad.exam.service.PaymentService;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;

    // POST: Add Payment
    @PostMapping("/add")
    public Model addPayment(@RequestBody Model payment) {
        return paymentService.addPayment(payment);
    }

    // GET: Fetch All Payments
    @GetMapping("/all")
    public List<Model> getAllPayments() {
        return paymentService.getAllPayments();
    }
}