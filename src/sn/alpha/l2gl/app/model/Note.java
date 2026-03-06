package sn.alpha.l2gl.app.model;

import java.util.Objects;

public class Note {

    private final Etudiant etudiant;
    private final Module module;
    private double valeur;

    public Note(Etudiant etudiant, Module module, double valeur) {
        if (etudiant == null) {
            throw new IllegalArgumentException("L'étudiant ne peut pas être null.");
        }
        if (module == null) {
            throw new IllegalArgumentException("Le module ne peut pas être null.");
        }
        this.etudiant = etudiant;
        this.module = module;
        setValeur(valeur);
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }

    public Module getModule() {
        return module;
    }

    public double getValeur() {
        return valeur;
    }

    public void setValeur(double valeur) {
        if (valeur < 0.0 || valeur > 20.0) {
            throw new IllegalArgumentException(
                "La valeur de la note doit être entre 0 et 20, reçu : " + valeur);
        }
        this.valeur = valeur;
    }

    public boolean estValidee() {
        return valeur >= 10.0;
    }

    public String mention() {
        if (valeur < 10.0) return "Ajourné";
        if (valeur < 12.0) return "Passable";
        if (valeur < 14.0) return "Assez bien";
        if (valeur < 16.0) return "Bien";
        return "Très bien";
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Note)) return false;
        Note autre = (Note) obj;
        return Objects.equals(etudiant.getMatricule(), autre.etudiant.getMatricule())
            && Objects.equals(module.getCode(), autre.module.getCode());
    }

    /**
     * hashCode cohérent avec equals :
     * si deux objets sont equals → ils DOIVENT avoir le même hashCode.
     * Sans cette cohérence, les structures basées sur le hash (HashMap, HashSet)
     * ne fonctionneraient pas correctement (collision silencieuse / objet non retrouvé).
     */
    @Override
    public int hashCode() {
        return Objects.hash(etudiant.getMatricule(), module.getCode());
    }

    @Override
    public String toString() {
        return "Note{" + etudiant.getMatricule() + ", " + module.getCode()
             + ", valeur=" + valeur + ", mention=" + mention() + "}";
    }
}
