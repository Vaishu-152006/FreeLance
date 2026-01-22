package com.wipro.fpts.entity;

public class PaymentRecord {
    private String paymentId;
    private String projectId;
    private double amount;
    private String date;

    public PaymentRecord(String paymentId, String projectId,double amount, String date) {
        this.paymentId = paymentId;
        this.projectId = projectId;
        this.amount = amount;
        this.date = date;
    }

    public String getPaymentId() {
        return paymentId;
    }

    public String getProjectId() {
        return projectId;
    }

    public double getAmount() {
        return amount;
    }

    public String getDate() {
        return date;
    }
}
