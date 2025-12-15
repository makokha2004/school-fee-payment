package com.schoolfee.School_fee_payment;

public class PaymentRequest {
    private Double amount;

    public PaymentRequest() {}  // Required for JSON deserialization

    public Double getAmount() {
        return amount;
    }

    public void setAmount(Double amount) {
        this.amount = amount;
    }
}
