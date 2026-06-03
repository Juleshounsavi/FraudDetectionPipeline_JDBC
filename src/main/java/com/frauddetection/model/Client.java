package com.frauddetection.model;
import java.time.LocalDateTime ;

public class Client {

    private int id;
    private String nom;
    private String pays;
    private LocalDateTime  dateInscription;

    public Client(){}
    public Client(int id, String nom, String pays, LocalDateTime  dateInscription){
        this.id = id;
        this.nom = nom;
        this.pays = pays;
        this.dateInscription = dateInscription;
    }


    public void setId(int id){this.id = id;}
    public void setNom(String nom){this.nom = nom;}
    public void setPays(String pays){this.pays = pays;}
    public void setDateInscription(LocalDateTime  dateInscription){this.dateInscription = dateInscription;}


    public int getId(){return id;}
    public String getNom(){return nom;}
    public String getPays(){return pays;}
    public LocalDateTime  getDateInscription(){return dateInscription;}


    @Override
    public String toString() {
        return "Client{" +
                "id=" + id +
                ", nom='" + nom + '\'' +
                ", pays='" + pays + '\'' +
                ", dateInscription=" + dateInscription +
                '}';
    }
}
