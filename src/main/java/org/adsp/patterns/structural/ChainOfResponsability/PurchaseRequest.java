package org.adsp.patterns.structural.ChainOfResponsability;

public class PurchaseRequest {
    private final int ID;
    private final String description;
    private final double amount;

    public PurchaseRequest(int id, String desc, double amt) {
        ID = id;
        description = desc;
        amount = amt;
    }

    public double getAmount() {
        return amount;
    }

    public String toString() {
        return ID + ":" + description;
    }
}
