package sn.alpha.l2gl.app.model;


public abstract class Personne {

    private final String nom;
    private final String email;

    public Personne(String nom, String email) {
        if (nom == null || nom.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom ne peut pas être null ou vide.");
        }
        if (email == null || email.trim().isEmpty()) {
            throw new IllegalArgumentException("L'email ne peut pas être null ou vide.");
        }
        if (!email.contains("@")) {
            throw new IllegalArgumentException("L'email doit contenir un '@' : " + email);
        }
        this.nom = nom.trim();
        this.email = email.trim();
    }

    public String getNom() {
        return nom;
    }

    public String getEmail() {
        return email;
    }


    public abstract String role();

    public String identite() {
        return nom + " <" + email + ">";
    }


    public final String carte() {
        return "ROLE: " + role() + "\n"
             + "IDENTITE: " + identite() + "\n"
             + "CONTACT: " + email;
    }
}
