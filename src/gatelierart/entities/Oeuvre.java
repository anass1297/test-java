package gatelierart.entities;


public class Oeuvre {
    private int id;
    private String titre;
    private String artiste;
    private String categorie;
    private double prix;

    public Oeuvre(int id, String titre, String artiste, String categorie, double prix) {
        this.id = id; this.titre = titre; this.artiste = artiste;
        this.categorie = categorie; this.prix = prix;
    }

    public Oeuvre(String titre, String artiste, String categorie, double prix) {
        this(0, titre, artiste, categorie, prix);
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public String getTitre() { return titre; }
    public String getArtiste() { return artiste; }
    public String getCategorie() { return categorie; }
    public double getPrix() { return prix; }

    @Override
    public String toString() {
        return "Oeuvre [id=" + id + ", titre=" + titre + ", artiste=" + artiste 
                + ", categorie=" + categorie + ", prix=" + prix + "]";
    }

    public void setTitre(String trim) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public void setArtiste(String trim) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public void setCategorie(String trim) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }

    public void setPrix(double prix) {
        throw new UnsupportedOperationException("Not supported yet."); //To change body of generated methods, choose Tools | Templates.
    }
    
}
