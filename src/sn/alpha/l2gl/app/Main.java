package sn.alpha.l2gl.app;

import sn.alpha.l2gl.app.model.Etudiant;
import sn.alpha.l2gl.app.model.Enseignant;
import sn.alpha.l2gl.app.model.Personne;

public class Main {

    public static void main(String[] args) {

        System.out.println("=== Création des objets ===");

        // Test Etudiant
        try {
            Etudiant etu1 = new Etudiant("Alice", "alice@mail.com", "2026-001");
            System.out.println("Etudiant créé : " + etu1.getNom() + ", " + etu1.getEmail() + ", " + etu1.getMatricule());
            System.out.println("Role : " + etu1.role());
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur création Etudiant : " + e.getMessage());
        }

        // Test Enseignant
        try {
            Enseignant ens1 = new Enseignant("Bob", "bob@mail.com", "SOMME-12345");
            System.out.println("Enseignant créé : " + ens1.getNom() + ", " + ens1.getEmail() + ", " + ens1.getNumeroSomme());
            System.out.println("Role : " + ens1.role());
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur création Enseignant : " + e.getMessage());
        }

        // Test validations
        try {
            Etudiant etu2 = new Etudiant("", "noemail", "");
        } catch (IllegalArgumentException e) {
            System.out.println("Validation attrapée : " + e.getMessage());
        }

        System.out.println("\n=== Test Override vs Overload ===");

        // On déclare une variable de type Personne
        Personne p = new Etudiant("Charlie", "charlie@mail.com", "2026-002");

        //  Override : runtime choisit la version Etudiant
        System.out.println("p.identite() -> " + p.identite());

        //  Overload : ça ne compile pas !
        // System.out.println(p.identite("Préfixe")); // <- ne compile pas

        // Pour accéder à la surcharge, il faut utiliser Etudiant
        Etudiant e = (Etudiant) p;
        System.out.println("e.identite(\"Préfixe\") -> " + e.identite("Préfixe"));
    }
}