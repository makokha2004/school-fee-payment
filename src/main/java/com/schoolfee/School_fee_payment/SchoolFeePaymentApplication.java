package com.schoolfee.School_fee_payment;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.CrossOrigin;

@SpringBootApplication
@CrossOrigin(origins = {
        "http://localhost:3000",
        "http://localhost:3001",
        "http://localhost:3002",
        "http://192.168.1.100:3002"  // ← ADD THIS!
})
public class SchoolFeePaymentApplication {
    public static void main(String[] args) {
        SpringApplication.run(SchoolFeePaymentApplication.class, args);
    }
}
