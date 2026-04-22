package gatelierart.service;


import gatelierart.dao.VenteArtDao;
import gatelierart.entities.VenteArt;
import java.util.List;

public class VenteArtService {

    private VenteArtDao dao;

    public VenteArtService() { this.dao = new VenteArtDao(); }

    public List<VenteArt> getAllVentes() { return dao.findAllWithDetails(); }

    // CRUD classique si besoin
    public boolean create(VenteArt v) { return dao.create(v); }
    public boolean update(VenteArt v) { return dao.update(v); }
    public boolean delete(VenteArt v) { return dao.delete(v); }
}