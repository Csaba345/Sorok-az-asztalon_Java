package main;

import java.util.Random;

public class Asztal {
    /*      Tisztelt Tanár úr!
      Saját magamnak írdam oda a kommentett 
      hogy mit csinál a kód részlet.
    */
    private Sor[] helyek = new Sor[4]; // 4 hely van az asztalon

    // Ha elveszünk az asztalról  0–4 sörrel
    public void randomTolt() {
        Random r = new Random();
        int db = r.nextInt(5); //hány sör kerüljön az asztalra

        // Ha nincs 4 sör az asztalon -> akkor üres asztal
        if (db == 4) {
            System.out.println("Ha nincs 4 sör az asztalon akkor üres asztal!");
            return;
        }

        // Egyébként db darab sör kerül rá az asztalra
        for (int i = 0; i < db; i++) {
            helyek[i] = randomSor();
        }
    }

    // Random sör generálása
    private Sor randomSor() {
        Random r = new Random();
        double alkohol = 4 + r.nextDouble() * 4; // 4–8% között van alkohol szint a sörben
        alkohol = Math.round(alkohol * 100) / 100.0; // két tizedesre kerekítés

        double menny = r.nextBoolean() ? 0.5 : 0.33;//mennyiség: 0.5l vagy 0.33l
        String tipus = r.nextBoolean() ? "világos" : "barna";//típus: világos vagy barna

        return new Sor(alkohol, menny, tipus);

    }

    // Sörök kiírása
    public void kiirSorok() {
        int db = getDb();
        if (db == 0) {
            System.out.println("Az asztalon nincs sör.");
            return;
        }

        for (int i = 0; i < db; i++) {
            System.out.println((i + 1) + ". sör: " + helyek[i]);
        }
    }

    private int getDb() {
        // Megszámolja, hány sör van ténylegesen az asztalon
        int cella = 0;
        // Végigmegyünk a 4 helyen, és minden nem-null érték egy sör
        for (Sor sor : helyek) if (sor != null) cella++;
        return cella;
    }

    // 2×2-es asztal
    public void asztal() {
        int db = getDb();

        if (db == 4) {
            System.out.println("|    |");
            System.out.println("|    |");
            return;
        }

        char[] cellak = new char[4];
        for (int i = 0; i < 4; i++) {
            cellak[i] = (i < db) ? 'o' : ' ';
        }

        System.out.println("|" + cellak[0] + " " + cellak[1] + "|");
        System.out.println("|" + cellak[2] + " " + cellak[3] + "|");
    }
}

