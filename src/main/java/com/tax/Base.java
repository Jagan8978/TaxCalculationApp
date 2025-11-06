package com.tax;

public abstract class Base {
    protected double taxAmount;

    public abstract double calculateTax();
    public abstract void displayDetails();

    public double getTaxAmount() {
        return taxAmount;
    }

    public void setTaxAmount(double taxAmount) {
        this.taxAmount = taxAmount;
    }
}
