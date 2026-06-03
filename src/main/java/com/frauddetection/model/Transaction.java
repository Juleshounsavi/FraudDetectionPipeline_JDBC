package com.frauddetection.model;
import java.time.LocalDateTime;
public class Transaction {
    private int id;
    private int accountId;
    private double montant;
    private String type;
    private LocalDateTime timestamp;
    private String paysOrigine;

    public Transaction(){}

    public Transaction(int id, int accountId, double montant, String type, LocalDateTime timestamp, String paysOrigine) {
        this.id = id;
        this.accountId = accountId;
        this.montant = montant;
        this.type = type;
        this.timestamp = timestamp;
        this.paysOrigine = paysOrigine;
    }

    public int getId(){return id;}
    public void setId(int id){this.id = id;}
    public int getAccountId(){return accountId;}
    public void setAccountId(int accountId){this.accountId = accountId;}
    public double getMontant(){return montant;}
    public void setMontant(double montant){this.montant = montant;}
    public String getType(){return type;}
    public void setType(String type){this.type = type;}
    public LocalDateTime getTimestamp(){return timestamp;}
    public void setTimestamp(LocalDateTime timestamp){this.timestamp = timestamp;}
    public String getPaysOrigine(){return paysOrigine;}
    public void setPaysOrigine(String paysOrigine){this.paysOrigine = paysOrigine;}

    @Override
    public String toString() {
        return "Transaction{" +
                "id=" + id +
                ", accountId=" + accountId +
                ", montant=" + montant +
                ", type='" + type + '\'' +
                ", timestamp=" + timestamp +
                ", paysOrigine='" + paysOrigine + '\'' +
                '}';
    }
}
