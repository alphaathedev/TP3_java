package sn.alpha.l2gl.app.model;

import java.util.Objects;

public final class Module implements Affichable, Identifiable {

    private final String code;
    private final String libelle;

    public Module(String code, String libelle) {
        if (code == null || code.trim().isEmpty()) {
            throw new IllegalArgumentException("Le code du module ne peut pas être null ou vide.");
        }
        if (libelle == null || libelle.trim().isEmpty()) {
            throw new IllegalArgumentException("Le libellé du module ne peut pas être null ou vide.");
        }
        this.code = code.trim();
        this.libelle = libelle.trim();
    }

    public String getCode() {
        return code;
    }

    public String getLibelle() {
        return libelle;
    }

    @Override
    public String afficher() {
        return "Module : " + code + " - " + libelle;
    }

    /** Identifiant unique = code */
    @Override
    public String identifiant() {
        return code;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Module)) return false;
        Module autre = (Module) obj;
        return Objects.equals(code, autre.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(code);
    }

    @Override
    public String toString() {
        return "Module{code='" + code + "', libelle='" + libelle + "'}";
    }
}
