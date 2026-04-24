package main;


public class Sor {
    private double alkoholFok;
    private double mennyiseg;
    private String fajtak;
    
    public Sor(double alkoholFok, double mennyiseg,String fajtak){
        this.alkoholFok=alkoholFok;
        this.fajtak=fajtak;
        this.mennyiseg=mennyiseg;
    }
    @Override
    public String toString(){
        return alkoholFok + "%" + mennyiseg + "l" + fajtak;
    }
}
