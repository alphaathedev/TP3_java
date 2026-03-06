package sn.alpha.l2gl.app.model;

import java.util.Objects;


public final class Etudiant extends Personne implements Affichable, Identifiable {

    private final String matricule;

    public Etudiant(String nom, String email, String matricule) {
        super(nom, email);
        if (matricule == null || matricule.trim().isEmpty()) {
            throw new IllegalArgumentException("Le matricule ne peut pas être null ou vide.");
        }

        this.matricule = matricule.trim();
    }

    public String getMatricule() {
        return matricule;
    }

    @Override
    public String role() {
        return "Étudiant";
    }


    @Override
    public String identite() {
        return getNom() + " <" + getEmail() + "> [" + matricule + "]";
    }


    public String identite(String prefixe) {
        return prefixe + " | " + identite();
    }

    @Override
    public String afficher() {
        return "Étudiant : " + matricule + " - " + getNom();
    }


    @Override
    public String identifiant() {
        return matricule;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Etudiant)) return false;
        Etudiant autre = (Etudiant) obj;
        return Objects.equals(matricule, autre.matricule);
    }

    @Override
    public int hashCode() {
        return Objects.hash(matricule);
    }

    @Override
    public String toString() {
        return "Etudiant{matricule='" + matricule + "', nom='" + getNom() + "'}";
    }
}
