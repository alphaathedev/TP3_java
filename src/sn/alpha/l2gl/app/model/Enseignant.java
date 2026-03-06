package sn.alpha.l2gl.app.model;


public class Enseignant extends Personne {

    private final String numeroSomme;

    public Enseignant(String nom, String email, String numeroSomme) {
        super(nom, email);
        if (numeroSomme == null || numeroSomme.trim().isEmpty()) {
            throw new IllegalArgumentException("Le numéro SOMME ne peut pas être null ou vide.");
        }
        this.numeroSomme = numeroSomme.trim();
    }

    public String getNumeroSomme() {
        return numeroSomme;
    }

    @Override
    public String role() {
        return "Enseignant";
    }

    @Override
    public String identite() {
        return getNom() + " <" + getEmail() + "> [SOMME:" + numeroSomme + "]";
    }

    @Override
    public String toString() {
        return "Enseignant{numeroSomme='" + numeroSomme + "', nom='" + getNom() + "'}";
    }
}
