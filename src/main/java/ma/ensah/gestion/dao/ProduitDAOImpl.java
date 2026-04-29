package ma.ensah.gestion.dao;

import ma.ensah.gestion.entity.Produit;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import java.util.List;
import java.util.Optional;

@Repository
@Transactional
public class ProduitDAOImpl implements ProduitDAO {
    
    @PersistenceContext
    private EntityManager entityManager;
    
    @Override
    public Produit save(Produit produit) {
        entityManager.persist(produit);
        return produit;
    }
    
    @Override
    public Produit update(Produit produit) {
        return entityManager.merge(produit);
    }
    
    @Override
    public void delete(Long id) {
        Produit produit = findById(id).orElse(null);
        if (produit != null) {
            entityManager.remove(produit);
        }
    }
    
    @Override
    public Optional<Produit> findById(Long id) {
        Produit produit = entityManager.find(Produit.class, id);
        return Optional.ofNullable(produit);
    }
    
    @Override
    public List<Produit> findAll() {
        TypedQuery<Produit> query = entityManager.createQuery(
            "SELECT p FROM Produit p ORDER BY p.id DESC", Produit.class);
        return query.getResultList();
    }
    
    @Override
    public boolean existsById(Long id) {
        TypedQuery<Long> query = entityManager.createQuery(
            "SELECT COUNT(p) FROM Produit p WHERE p.id = :id", Long.class);
        query.setParameter("id", id);
        return query.getSingleResult() > 0;
    }
}