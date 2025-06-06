package org.adsp.patterns.structural.ChainOfResponsability;

public class PRManager {
    public BranchManager branchManager;

    public void createAuthorizationFlow() {
        branchManager = new BranchManager("Robin");
        RegionalDirector regionalDirector = new RegionalDirector("Oscar");
        VicePresident vicePresident = new VicePresident("Kate");
        President president = new President("Drew");
        branchManager.setNextHandler(regionalDirector);
        regionalDirector.setNextHandler(vicePresident);
        vicePresident.setNextHandler(president);
    }
}
