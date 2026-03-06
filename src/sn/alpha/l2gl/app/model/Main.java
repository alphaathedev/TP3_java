package sn.alpha.l2gl.app;

import sn.alpha.l2gl.app.model.*;

/**
 * Classe principale — tous les tests de démonstration du TD.
 */
public class Main {

    public static void main(String[] args) {

        sep("Q1 — Hiérarchie Personne abstraite + validations");
        testQ1();

        sep("Q2 — Surcharge vs Redéfinition (overload vs override)");
        testQ2();

        sep("Q3 — Interface Affichable + polymorphisme par contrat");
        testQ3();

        sep("Q4 — Note : invariants + validations métier");
        testQ4();

        sep("Q5 — Identité métier : champs finaux, pas de setters d'identité");
        testQ5();

        sep("Q6 — equals / hashCode");
        testQ6();

        sep("Q7 — Méthode template carte() + final");
        testQ7();

        sep("Q8 — Duo<A,B> générique");
        testQ8();

        sep("Q9 — TableauxUtils.indexOf générique");
        testQ9();

        sep("Q10 — Registre<T extends Identifiable>");
        testQ10();
    }

    // =========================================================
    // Q1
    // =========================================================
    static void testQ1() {
        // Cas valides
        Etudiant e1 = new Etudiant("Fatou Diallo", "fatou@ugb.sn", "2023-001");
        Enseignant ens1 = new Enseignant("Moussa Ndiaye", "moussa@ugb.sn", "SOM-042");
        System.out.println("Etudiant créé : " + e1);
        System.out.println("Enseignant créé : " + ens1);

        // Cas invalides — on attrape les exceptions attendues
        try {
            new Etudiant(null, "x@x.com", "2023-001");
        } catch (IllegalArgumentException ex) {
            System.out.println("Exception attendue (nom null) : " + ex.getMessage());
        }
        try {
            new Etudiant("Fatou", "emailSansArobase", "2023-001");
        } catch (IllegalArgumentException ex) {
            System.out.println("Exception attendue (email sans @) : " + ex.getMessage());
        }
        try {
            new Etudiant("Fatou", "fatou@ugb.sn", "badformat");
        } catch (IllegalArgumentException ex) {
            System.out.println("Exception attendue (matricule format) : " + ex.getMessage());
        }

        /*
         * MINI-CONCLUSION Q1 :
         * Personne est abstract car elle ne représente pas un concept instanciable seul :
         * dans ce système, toute personne est soit un Etudiant soit un Enseignant.
         * Cela empêche concrètement d'écrire "new Personne(...)", ce qui forcerait
         * chaque sous-classe à fournir un rôle (role() abstraite).
         */
    }

    // =========================================================
    // Q2
    // =========================================================
    static void testQ2() {
        Etudiant e = new Etudiant("Awa Sow", "awa@ugb.sn", "2022-099");

        // Variable de type Personne → appel polymorphe à RUNTIME (redéfinition)
        Personne p = e;
        System.out.println("p.identite() via Personne ref → " + p.identite());
        // => appelle Etudiant.identite() grâce à la liaison dynamique (override)

        // Appel direct sur variable Etudiant → surcharge accessible
        System.out.println("e.identite(\"ETU\") via Etudiant ref → " + e.identite("ETU"));

        // p.identite("X") ne compile PAS car Personne ne déclare pas identite(String).
        // Le COMPILATEUR choisit la surcharge en fonction du TYPE DÉCLARÉ de la variable.
        // => On ne peut pas appeler p.identite("X") si p est de type Personne.
        // (Décommenter la ligne ci-dessous pour voir l'erreur de compilation)
        // System.out.println(p.identite("X")); // ERREUR DE COMPILATION

        /*
         * MINI-CONCLUSION Q2 :
         * La SURCHARGE (overload) est résolue par le COMPILATEUR selon le type déclaré
         * de la variable et les types des arguments → choix statique.
         * La REDÉFINITION (override) est résolue à l'EXÉCUTION selon le type réel
         * de l'objet (liaison dynamique) → choix runtime.
         * Ici, p.identite() appelle Etudiant.identite() même si p est déclaré Personne.
         */
    }

    // =========================================================
    // Q3
    // =========================================================
    static void testQ3() {
        Etudiant e = new Etudiant("Ibou Fall", "ibou@ugb.sn", "2024-011");
        Module m = new Module("L2-ALGO", "Algorithmique avancée");

        // Polymorphisme par contrat : Etudiant ET Module passent par Affichable
        Affichable[] elements = { e, m };
        for (Affichable a : elements) {
            System.out.println(a.afficher());
        }

        /*
         * MINI-CONCLUSION Q3 :
         * "est un" (héritage) exprime une relation de nature : Etudiant EST UNE Personne.
         * "sait faire" (interface) exprime une capacité : Etudiant et Module SAVENT afficher.
         * L'interface Affichable permet de traiter des types sans lien de parenté
         * via une API commune, sans imposer une hiérarchie artificielle.
         */
    }

    // =========================================================
    // Q4
    // =========================================================
    static void testQ4() {
        Etudiant e = new Etudiant("Mariama Ba", "mariama@ugb.sn", "2023-007");
        Module m = new Module("L2-POO", "Programmation Orientée Objet");

        Note n1 = new Note(e, m, 15.0);
        Note n2 = new Note(e, m, 8.5);
        Note n3 = new Note(e, m, 10.0);

        for (Note n : new Note[]{n1, n2, n3}) {
            System.out.println(n + " | validée=" + n.estValidee() + " | " + n.mention());
        }

        // Test setValeur : correction autorisée
        n2.setValeur(11.0);
        System.out.println("Après correction : " + n2);

        // Test invariant : valeur invalide rejetée
        try {
            n1.setValeur(21.0);
        } catch (IllegalArgumentException ex) {
            System.out.println("Exception attendue (valeur > 20) : " + ex.getMessage());
        }

        /*
         * MINI-CONCLUSION Q4 :
         * Invariants garantis : (1) etudiant et module ne sont jamais null (final + constructeur).
         * (2) valeur ∈ [0.0 ; 20.0] toujours (vérifiée au constructeur ET dans setValeur).
         */
    }

    // =========================================================
    // Q5
    // =========================================================
    static void testQ5() {
        // Les champs d'identité sont final → pas de setter
        Etudiant e = new Etudiant("Cheikh Ly", "cheikh@ugb.sn", "2021-050");
        System.out.println("Matricule (identité, non modifiable) : " + e.getMatricule());
        // e.setMatricule(...) → méthode inexistante, impossible de changer l'identité

        /*
         * MINI-CONCLUSION Q5 :
         * Une identité qui change "casse" l'égalité logique car equals/hashCode
         * se basent sur ces champs. Si le matricule changeait, un objet déjà stocké
         * dans une structure ne serait plus retrouvable → incohérence totale.
         */
    }

    // =========================================================
    // Q6
    // =========================================================
    static void testQ6() {
        Etudiant e1 = new Etudiant("Fatou Diallo", "fatou@ugb.sn", "2023-001");
        Etudiant e2 = new Etudiant("Autre Nom", "autre@ugb.sn", "2023-001"); // même matricule

        System.out.println("e1 == e2 : " + (e1 == e2));            // false (objets distincts)
        System.out.println("e1.equals(e2) : " + e1.equals(e2));    // true (même matricule)

        Module m1 = new Module("L2-POO", "POO");
        Module m2 = new Module("L2-POO", "Version différente");
        System.out.println("m1.equals(m2) : " + m1.equals(m2));    // true (même code)

        // Note : même identité mais valeur différente → equals true
        Note n1 = new Note(e1, m1, 14.0);
        Note n2 = new Note(e2, m2, 7.0); // même matricule, même code module
        System.out.println("n1.equals(n2) : " + n1.equals(n2));    // true (identité composée = même)
        System.out.println("n1.hashCode() == n2.hashCode() : " + (n1.hashCode() == n2.hashCode())); // true

        /*
         * MINI-CONCLUSION Q6 :
         * hashCode doit être cohérent avec equals : si a.equals(b) est true,
         * alors a.hashCode() == b.hashCode() DOIT être true.
         * Sans cela, les structures basées sur le hash (HashMap, HashSet) ne retrouveraient
         * pas les objets (ils calculent le "seau" via hashCode avant de comparer par equals).
         */
    }

    // =========================================================
    // Q7
    // =========================================================
    static void testQ7() {
        Etudiant e = new Etudiant("Aissatou Sy", "aissatou@ugb.sn", "2020-003");
        Enseignant ens = new Enseignant("Ibrahima Kane", "ibk@ugb.sn", "SOM-007");

        System.out.println("=== Carte Etudiant ===");
        System.out.println(e.carte());

        System.out.println("=== Carte Enseignant ===");
        System.out.println(ens.carte());

        /*
         * MINI-CONCLUSION Q7 :
         * carte() est final → aucune sous-classe ne peut modifier le format officiel.
         * Elle appelle role() et identite() qui sont redéfinissables.
         * Image : "vous pouvez décorer (personnaliser role/identite),
         * mais pas toucher aux fondations (la structure de la carte)."
         */
    }

    // =========================================================
    // Q8
    // =========================================================
    static void testQ8() {
        Module m = new Module("L2-POO", "POO");
        Etudiant e = new Etudiant("Oumar Diouf", "oumar@ugb.sn", "2022-018");

        Duo<Module, Double> moduleNote = new Duo<>(m, 13.5);
        Duo<String, Etudiant> cle = new Duo<>("CLE-1", e);

        System.out.println("Duo module/note : " + moduleNote);
        System.out.println("Duo string/etudiant : " + cle);

        // L'ordre des types compte : Duo<A,B> ≠ Duo<B,A>
        Duo<Etudiant, String> inverse = new Duo<>(e, "CLE-1");
        // cle.equals(inverse) → false car types inversés (A et B différents)
        // (En pratique equals compare les valeurs ; ici les types sont différents donc != via instanceof)
        System.out.println("Duo<String,Etudiant>.equals(Duo<Etudiant,String>) : "
            + cle.equals(inverse)); // false

        // Null rejeté
        try {
            new Duo<>(null, "valeur");
        } catch (IllegalArgumentException ex) {
            System.out.println("Exception attendue (null dans Duo) : " + ex.getMessage());
        }

        /*
         * MINI-CONCLUSION Q8 :
         * Avec Object + cast, les erreurs de type n'apparaissent qu'à l'exécution (ClassCastException).
         * Avec les génériques, le compilateur vérifie les types → sécurité accrue + code plus lisible.
         */
    }

    // =========================================================
    // Q9
    // =========================================================
    static void testQ9() {
        Etudiant[] etudiants = {
            new Etudiant("A", "a@a.sn", "2020-001"),
            new Etudiant("B", "b@b.sn", "2020-002"),
            new Etudiant("C", "c@c.sn", "2020-003")
        };
        Etudiant cible = new Etudiant("B copie", "copie@b.sn", "2020-002"); // même matricule
        System.out.println("indexOf étudiant 2020-002 : " + TableauxUtils.indexOf(etudiants, cible)); // 1

        Module[] modules = {
            new Module("M1", "Algo"),
            new Module("M2", "Réseau")
        };
        System.out.println("indexOf module M3 : " + TableauxUtils.indexOf(modules, new Module("M3", "X"))); // -1

        String[] noms = {"Alice", "Bob", "Charlie"};
        System.out.println("indexOf 'Bob' : " + TableauxUtils.indexOf(noms, "Bob")); // 1
        System.out.println("indexOf null : " + TableauxUtils.indexOf(new String[]{"a", null, "b"}, null)); // 1

        /*
         * MINI-CONCLUSION Q9 :
         * T n'est pas un vrai type : c'est un paramètre de type, résolu à la compilation.
         * À l'exécution, Java efface T (type erasure) → T disparaît.
         * T est une instruction pour le compilateur qui garantit la cohérence des types
         * sans dupliquer le code pour chaque type possible.
         */
    }

    // =========================================================
    // Q10
    // =========================================================
    static void testQ10() {
        Registre<Etudiant> registreEtudiants = new Registre<>(5);
        Etudiant e1 = new Etudiant("Fatou", "fatou@ugb.sn", "2023-001");
        Etudiant e2 = new Etudiant("Ibou", "ibou@ugb.sn", "2023-002");

        registreEtudiants.ajouter(e1);
        registreEtudiants.ajouter(e2);
        System.out.println("Taille registre étudiants : " + registreEtudiants.taille()); // 2

        // Doublon par identité → exception
        try {
            Etudiant doublon = new Etudiant("Autre Fatou", "autre@ugb.sn", "2023-001");
            registreEtudiants.ajouter(doublon);
        } catch (IllegalArgumentException ex) {
            System.out.println("Exception attendue (doublon) : " + ex.getMessage());
        }

        // Recherche
        Etudiant trouve = registreEtudiants.chercherParId("2023-002");
        System.out.println("Trouvé : " + trouve);
        System.out.println("Absent : " + registreEtudiants.chercherParId("9999-999"));

        // Registre de modules
        Registre<Module> registreModules = new Registre<>(3);
        registreModules.ajouter(new Module("L2-POO", "POO"));
        registreModules.ajouter(new Module("L2-ALGO", "Algo"));
        System.out.println("Taille registre modules : " + registreModules.taille());

        /*
         * MINI-CONCLUSION Q10 :
         * (1) T extends Identifiable aide le design : le Registre peut appeler identifiant()
         *     sur n'importe quel T sans connaître son type concret → généricité contrainte.
         * (2) On refuse les doublons "par identité" car l'identité métier définit l'unicité.
         *     Avoir deux objets de même identifiant serait incohérent : même matricule = même étudiant.
         */
    }

    // =========================================================
    // Utilitaire
    // =========================================================
    static void sep(String titre) {
        System.out.println("\n" + "=".repeat(60));
        System.out.println(">>> " + titre);
        System.out.println("=".repeat(60));
    }
}
