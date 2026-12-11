package ma.est.dons.model;

public enum GroupeSanguin {
    A_POS("A+"), A_NEG("A-"), B_POS("B+"), B_NEG("B-"),
    AB_POS("AB+"), AB_NEG("AB-"), O_POS("O+"), O_NEG("O-");

    private final String libelle;

    GroupeSanguin(String libelle) { this.libelle = libelle; }

    public String getLibelle() { return libelle; }

    public static GroupeSanguin depuis(String libelle) {
        for (GroupeSanguin g : values()) {
            if (g.libelle.equals(libelle)) return g;
        }
        throw new IllegalArgumentException("Groupe inconnu");
    }
}
