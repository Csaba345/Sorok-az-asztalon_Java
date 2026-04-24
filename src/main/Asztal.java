package main;

import java.util.Random;

public class Asztal {

    private Sor[] helyek = new Sor[4]; // 4 hely

    // Random feltöltés 0–4 sörrel
    public void randomTolt() {
        Random r = new Random();
        int db = r.nextInt(5); // 0–4

        // Ha 4 sör -> asztal üres
        if (db == 4) {
            System.out.println("4 sör → asztal üres!");
            return;
        }

        // Egyébként db darab sör kerül rá
        for (int i = 0; i < db; i++) {
            helyek[i] = randomSor();
        }
    }

    // Random sör generálása
    private Sor randomSor() {
        Random r = new Random();
        double alkohol = 4 + r.nextDouble() * 4; // 4–8% között
        alkohol = Math.round(alkohol * 100) / 100.0; // két tizedesre kerekítés

        double menny = r.nextBoolean() ? 0.5 : 0.33;
        String tipus = r.nextBoolean() ? "világos" : "barna";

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
        int c = 0;
        for (Sor s : helyek) if (s != null) c++;
        return c;
    }

    // 2×2-es vizuális asztal
    public void rajzol() {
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

