package main;


public class Sor {
    private double alkoholFok;// A sör alkoholfoka és százalékban
    private double mennyiseg;// A sör mennyisége literben
    private String fajtak;// A sör típusa: "világos" vagy "barna"
    
    
    public Sor(double alkoholFok, double mennyiseg,String fajtak){
        this.alkoholFok=alkoholFok;
        this.fajtak=fajtak;
        this.mennyiseg=mennyiseg;
    }
    
    // A sör adatait szöveges formában adja vissza
    @Override
    public String toString(){
        return alkoholFok + "%" + mennyiseg + "l" + fajtak;
    }
}
