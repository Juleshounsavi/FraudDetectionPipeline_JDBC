package com.frauddetection.model;

public class SavingsAccount extends Account{
    private double tauxInteret;
    private double limiteRetrait;

    public SavingsAccount(){}

    public SavingsAccount(int clientId, double solde, String devise , double tauxInteret, double limiteRetrait) {
        super(clientId, solde, devise);
        this.tauxInteret = tauxInteret;
        this.limiteRetrait = limiteRetrait;
    }

    public SavingsAccount(int id, int clientId, double solde, String devise , double tauxInteret, double limiteRetrait) {
        super(id, clientId, solde, devise);
        this.tauxInteret = tauxInteret;
        this.limiteRetrait = limiteRetrait;
    }

    public void setTauxInteret(double tauxInteret){this.tauxInteret = tauxInteret;}
    public void setLimiteRetrait(double limiteRetrait){this.limiteRetrait = limiteRetrait;}

    public double getTauxInteret(){return tauxInteret;}
    public double getLimiteRetrait(){return limiteRetrait;}



}
