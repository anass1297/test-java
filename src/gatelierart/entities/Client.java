package gatelierart.entities;

public class Client {
    private int id;
    private String nom;
    private String email;

    public Client(int id, String nom, String email) { this.id = id; this.nom = nom; this.email = email; }
    public Client(String nom, String email) { this(0, nom, email); }

    public int getId() { return id; }
    public String getNom() { return nom; }
    public String getEmail() { return email; }

    @Override
    public String toString() {
        return "Client [id=" + id + ", nom=" + nom + ", email=" + email + "]";
    }
}