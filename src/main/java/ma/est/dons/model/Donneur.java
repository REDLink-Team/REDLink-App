package ma.est.dons.model;

public class Donneur {
    private int id;
    private String nom;
    private String telephone;
    private GroupeSanguin groupe;
    private Ville ville;
    private boolean disponible;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNom() { return nom; }
    public void setNom(String nom) { this.nom = nom; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public GroupeSanguin getGroupe() { return groupe; }
    public void setGroupe(GroupeSanguin groupe) { this.groupe = groupe; }
    public Ville getVille() { return ville; }
    public void setVille(Ville ville) { this.ville = ville; }
    public boolean isDisponible() { return disponible; }
    public void setDisponible(boolean disponible) { this.disponible = disponible; }
}
