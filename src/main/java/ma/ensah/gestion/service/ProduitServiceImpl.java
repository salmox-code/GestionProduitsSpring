package ma.ensah.gestion.service;

import ma.ensah.gestion.dao.ProduitDAO;
import ma.ensah.gestion.entity.Produit;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@Transactional
public class ProduitServiceImpl implements ProduitService {
    
    @Autowired
    private ProduitDAO produitDAO;
    
    @Override
    public Produit createProduit(Produit produit) {
        return produitDAO.save(produit);
    }
    
    @Override
    public Produit updateProduit(Produit produit) {
        return produitDAO.update(produit);
    }
    
    @Override
    public void deleteProduit(Long id) {
        produitDAO.delete(id);
    }
    
    @Override
    public Optional<Produit> getProduitById(Long id) {
        return produitDAO.findById(id);
    }
    
    @Override
    public List<Produit> getAllProduits() {
        return produitDAO.findAll();
    }
    
    @Override
    public boolean produitExists(Long id) {
        return produitDAO.existsById(id);
    }
}