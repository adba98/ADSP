package org.adsp;

import org.adsp.patterns.structural.ChainOfResponsability.*;

public class Main {

    public static void main(String[] args) {
        PRManager manager = new PRManager();
        manager.createAuthorizationFlow();
        // First purchase request
        PurchaseRequest request = new PurchaseRequest(1, "Office Supplies", 10000);
        manager.branchManager.authorize(request);
        // Second purchase request
        request = new PurchaseRequest(2, "HardWare Procurement", 750000);
        manager.branchManager.authorize(request);
        //Third purchase request
        request = new PurchaseRequest(3, "Aggressive AD Campaign ", 8000000);
        manager.branchManager.authorize(request);
        //Fourth purchase request
        request = new PurchaseRequest(4, "Data server and Web server", 1800000);
        manager.branchManager.authorize(request);
        //Fifth purchase request
        request = new PurchaseRequest(5, "Common AD Campaign ", 3800000);
        manager.branchManager.authorize(request);
    }
}
