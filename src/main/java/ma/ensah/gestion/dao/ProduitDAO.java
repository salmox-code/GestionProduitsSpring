package ma.ensah.gestion.dao;

import ma.ensah.gestion.entity.Produit;
import java.util.List;
import java.util.Optional;

public interface ProduitDAO {
    Produit save(Produit produit);
    Produit update(Produit produit);
    void delete(Long id);
    Optional<Produit> findById(Long id);
    List<Produit> findAll();
    boolean existsById(Long id);
}