package org.adsp.patterns.structural.ChainOfResponsability;

public class VicePresident extends PRHandler {
    static double LIMIT = 2000000;

    public VicePresident(String name) {
        super(name);
    }

    @Override
    public boolean authorize(PurchaseRequest request) {
        double amount = request.getAmount();

        if (amount <= LIMIT) {
            System.out.println(" Vice president " + getName() + " has authorized the PR - " + request + " with PR price of: $" + request.getAmount());
            return true;
        } else {
            //forward the request to the next handler
            return getNextHandler().authorize(request);
        }
    }
}
