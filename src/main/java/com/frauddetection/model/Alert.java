package com.frauddetection.model;
import java.time.LocalDateTime;


public class Alert {
    private int id;
    private int transactionId;
    private String reason;
    private LocalDateTime timestamp = LocalDateTime.now();


    public Alert(){}

    public Alert(int id, int transactionId, String reason){
        this.id = id;
        this.transactionId = transactionId;
        this.reason = reason;
    }


    public int getId(){return id;}
    public void setId(int id){this.id = id;}
    public int getTransactionId(){return transactionId;}
    public void setTransactionId(int transactionId) {this.transactionId = transactionId;}
    public String getReason() {return reason;}
    public void setReason(String reason){this.reason = reason;}
    public LocalDateTime getTimestamp(){return timestamp;}
    public void setTimestamp(LocalDateTime timestamp){this.timestamp = timestamp;}

    @Override
    public String toString() {
        return "Alert{" +
                "id=" + id +
                ", transactionId=" + transactionId +
                ", reason='" + reason + '\'' +
                ", timestamp=" + timestamp +
                '}';
    }
}
