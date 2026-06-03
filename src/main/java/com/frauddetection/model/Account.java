package com.frauddetection.model;

public abstract class Account {

    protected int id;
    protected int clientId;
    protected double solde;
    protected String devise;

    public Account(){}

    public Account(int clientId, double solde, String devise) {
        this.clientId = clientId;
        this.solde = solde;
        this.devise = devise;
    }

    public Account(int id, int clientId, double solde, String devise) {
        this.id = id;
        this.clientId = clientId;
        this.solde = solde;
        this.devise = devise;
    }

    public int getId(){return id;}
    public void setId(int id){this.id = id;}
    public int getClientId(){return clientId;}
    public void setClientId(int clientId){this.clientId = clientId;}
    public double getSolde(){return solde;}
    public void setSolde(double solde){this.solde = solde;}
    public String getDevise(){return devise;}
    public void setDevise(String devise){this.devise = devise;}



}
