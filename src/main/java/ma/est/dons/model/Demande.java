package ma.est.dons.model;

import java.time.LocalDate;

public class Demande {
    private int id;
    private String nomDemandeur;
    private String telephone;
    private GroupeSanguin groupe;
    private Ville ville;
    private LocalDate dateDemande;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getNomDemandeur() { return nomDemandeur; }
    public void setNomDemandeur(String nomDemandeur) { this.nomDemandeur = nomDemandeur; }
    public String getTelephone() { return telephone; }
    public void setTelephone(String telephone) { this.telephone = telephone; }
    public GroupeSanguin getGroupe() { return groupe; }
    public void setGroupe(GroupeSanguin groupe) { this.groupe = groupe; }
    public Ville getVille() { return ville; }
    public void setVille(Ville ville) { this.ville = ville; }
    public LocalDate getDateDemande() { return dateDemande; }
    public void setDateDemande(LocalDate dateDemande) { this.dateDemande = dateDemande; }
}
