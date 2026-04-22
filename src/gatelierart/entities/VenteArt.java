package gatelierart.entities;

import java.util.Date;

public class VenteArt {
    private int id;
    private Oeuvre oeuvre;
    private Client client;
    private Date dateVente;

    public VenteArt(int id, Oeuvre oeuvre, Client client, Date dateVente) {
        this.id = id; this.oeuvre = oeuvre; this.client = client; this.dateVente = dateVente;
    }
    public VenteArt(Oeuvre oeuvre, Client client, Date dateVente) { this(0, oeuvre, client, dateVente); }

    public int getId() { return id; }
    public Oeuvre getOeuvre() { return oeuvre; }
    public Client getClient() { return client; }
    public Date getDateVente() { return dateVente; }

    @Override
    public String toString() {
        return "VenteArt [id=" + id + ", oeuvre=" + oeuvre + ", client=" + client + ", dateVente=" + dateVente + "]";
    }

    public void setOeuvreId(int id) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public void setDateVente(java.sql.Date date) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public Object getOeuvreTitre() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public Object getClientNom() {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public void setId(int id) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
}