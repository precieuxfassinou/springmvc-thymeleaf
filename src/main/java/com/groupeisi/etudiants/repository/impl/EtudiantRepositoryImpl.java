package com.groupeisi.etudiants.repository.impl;

import com.groupeisi.etudiants.entity.Etudiant;
import com.groupeisi.etudiants.repository.EtudiantRepository;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

/**
 * Implémentation JPA/Hibernate de la couche DAO.
 * Utilise un {@link EntityManager} pour persister réellement en base PostgreSQL.
 */
@Repository
@Transactional
public class EtudiantRepositoryImpl implements EtudiantRepository {

    @PersistenceContext
    private EntityManager em;

    @Override
    public Etudiant save(Etudiant etudiant) {
        em.persist(etudiant);
        return etudiant;
    }

    @Override
    public Etudiant update(Etudiant etudiant) {
        return em.merge(etudiant);
    }

    @Override
    @Transactional(readOnly = true)
    public Etudiant findById(Long id) {
        return em.find(Etudiant.class, id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<Etudiant> findAll() {
        return em.createQuery("SELECT e FROM Etudiant e ORDER BY e.id", Etudiant.class).getResultList();
    }

    @Override
    public void deleteById(Long id) {
        Etudiant e = em.find(Etudiant.class, id);
        if (e != null) em.remove(e);
    }
}
