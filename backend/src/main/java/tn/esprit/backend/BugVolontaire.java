package tn.esprit.backend;

public class BugVolontaire {

    public int calculerLongueur() {
        String nom = null;
        return nom.length();
    }

    public boolean memeNom(String a, String b) {
        return a == b;
    }

    private int compteur;
    public void reinitialiser(int compteur) {
        compteur = compteur;
    }
}
