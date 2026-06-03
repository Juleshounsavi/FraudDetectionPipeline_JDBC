package com.frauddetection.model;

public class CurrentAccount extends Account{
    private double decouvert;

    public CurrentAccount(){}

    public CurrentAccount(int clientId, double solde, String devise ,double decouvert) {
        super(clientId, solde, devise);
        this.decouvert = decouvert;
    }

    public CurrentAccount(int id, int clientId, double solde, String devise ,double decouvert) {
        super(id, clientId, solde, devise);
        this.decouvert = decouvert;
    }

    public double getDecouvert(){return decouvert;}
    public void setDecouvert(double decouvert){this.decouvert = decouvert;}
}
