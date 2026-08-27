package com.groupeisi.etudiants.service.impl;

import com.groupeisi.etudiants.entity.Etudiant;
import com.groupeisi.etudiants.repository.EtudiantRepository;
import com.groupeisi.etudiants.service.EtudiantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Implémentation de la couche métier. Délègue au DAO et pourrait porter
 * des règles de gestion supplémentaires (validation, calculs...).
 */
@Service
public class EtudiantServiceImpl implements EtudiantService {

    @Autowired
    private EtudiantRepository etudiantRepository;

    @Override
    public Etudiant save(Etudiant etudiant) {
        return etudiantRepository.save(etudiant);
    }

    @Override
    public Etudiant update(Etudiant etudiant) {
        return etudiantRepository.update(etudiant);
    }

    @Override
    public Etudiant findById(Long id) {
        Etudiant e = etudiantRepository.findById(id);
        if (e == null) {
            throw new RuntimeException("Aucun étudiant trouvé pour l'id : " + id);
        }
        return e;
    }

    @Override
    public List<Etudiant> findAll() {
        return etudiantRepository.findAll();
    }

    @Override
    public void deleteById(Long id) {
        etudiantRepository.deleteById(id);
    }
}
