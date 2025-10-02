package com.example.testcryptoexchange.model;

public class BuyCryptoRequest {
    private double amount;    // how much fiat money
    private String currency;  // e.g. PHP, USD
    private String crypto;    // e.g. BTC, ETH

    // getters and setters
    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getCurrency() { return currency; }
    public void setCurrency(String currency) { this.currency = currency; }

    public String getCrypto() { return crypto; }
    public void setCrypto(String crypto) { this.crypto = crypto; }
}
