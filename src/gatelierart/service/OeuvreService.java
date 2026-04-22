package gatelierart.service;

import gatelierart.dao.OeuvreDao;
import gatelierart.entities.Oeuvre;
import java.util.List;

public class OeuvreService {

    private OeuvreDao dao;

    public OeuvreService() { this.dao = new OeuvreDao(); }

    // ✅ CRUD
    public boolean create(Oeuvre o) { return dao.create(o); }
    public boolean update(Oeuvre o) { return dao.update(o); }
    public boolean delete(Oeuvre o) { return dao.delete(o); }
    public List<Oeuvre> findAll() { return dao.findAll(); }
    public Oeuvre findById(int id) { return dao.findById(id); }

    // ✅ Filtrage
    public List<Oeuvre> findByArtiste(String artiste) { return dao.findByArtiste(artiste); }
    public List<Oeuvre> findByCategorie(String categorie) { return dao.findByCategorie(categorie); }

    // ✅ Top artistes
    public List<String> getTopArtistes() { return dao.topArtistes(); }
}