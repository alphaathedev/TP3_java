package sn.alpha.l2gl.app.model;

public class Registre<T extends Identifiable> {

    private final T[] elements;
    private int taille;

    @SuppressWarnings("unchecked")
    public Registre(int capacite) {
        if (capacite <= 0) {
            throw new IllegalArgumentException("La capacité doit être > 0, reçu : " + capacite);
        }

        this.elements = (T[]) new Object[capacite];
        this.taille = 0;
    }

    public void ajouter(T e) {
        if (e == null) {
            throw new IllegalArgumentException("Impossible d'ajouter un élément null.");
        }
        if (taille >= elements.length) {
            throw new IllegalStateException("Le registre est plein (capacité : " + elements.length + ").");
        }
        // Vérification des doublons par identité
        for (int i = 0; i < taille; i++) {
            if (elements[i].identifiant().equals(e.identifiant())) {
                throw new IllegalArgumentException(
                    "Doublon détecté : un élément avec l'identifiant '"
                    + e.identifiant() + "' existe déjà dans le registre.");
            }
        }
        elements[taille] = e;
        taille++;
    }

    public T chercherParId(String id) {
        if (id == null) return null;
        for (int i = 0; i < taille; i++) {
            if (elements[i].identifiant().equals(id)) {
                return elements[i];
            }
        }
        return null;
    }

    public int taille() {
        return taille;
    }
}
