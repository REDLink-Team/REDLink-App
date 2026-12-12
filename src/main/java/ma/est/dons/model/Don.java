package ma.est.dons.model;

import java.time.LocalDate;

public class Don {
    private int id;
    private int donneurId;
    private LocalDate dateDon;

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public int getDonneurId() { return donneurId; }
    public void setDonneurId(int donneurId) { this.donneurId = donneurId; }
    public LocalDate getDateDon() { return dateDon; }
    public void setDateDon(LocalDate dateDon) { this.dateDon = dateDon; }
}
