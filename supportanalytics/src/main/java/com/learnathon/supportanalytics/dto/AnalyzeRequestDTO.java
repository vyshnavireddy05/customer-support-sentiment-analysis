package com.learnathon.supportanalytics.dto;

public class AnalyzeRequestDTO {

    private String customerName;
    private String message;

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}