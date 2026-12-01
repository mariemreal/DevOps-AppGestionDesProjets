package tn.esprit.backend;

public class BugVolontaire {

    public int calculerLongueur() {
        String nom = null;
        return nom.length(); // NullPointerException volontaire
    }
}
