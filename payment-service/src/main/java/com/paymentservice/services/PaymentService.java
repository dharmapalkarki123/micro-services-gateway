package com.paymentservice.services;

import com.paymentservice.model.Payment;
import com.paymentservice.repository.PaymentRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import tools.jackson.databind.ObjectMapper;

import java.util.Random;
import java.util.UUID;

@Service

public class PaymentService {

    private PaymentRepository paymentRepository;

    private Logger log= LoggerFactory.getLogger(PaymentService.class);

     public PaymentService(PaymentRepository paymentRepository){
         this.paymentRepository = paymentRepository;
     }


     public Payment savePayment(Payment payment){


         payment.setPaymentStatus(paymentProcessing());
         payment.setTransactionId(UUID.randomUUID().toString());

         log.info("Payment-Service response {}",new ObjectMapper().writeValueAsString(payment));

         return paymentRepository.save(payment);
     }


     public String paymentProcessing(){
        return new Random().nextBoolean()?"success":"false";
     }

     public Payment getOrderId(Integer orderId){
         return paymentRepository.findByOrderId(orderId);
     }

     public Payment findPaymentHistoryByOrderId(Integer orderId){
         Payment payment=paymentRepository.findByOrderId(orderId);
         log.info("Payment-Service find payment by payment history {}",new ObjectMapper().writeValueAsString(payment));
         return payment;
     }

}
