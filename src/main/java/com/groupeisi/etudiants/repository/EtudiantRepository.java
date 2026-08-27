package com.groupeisi.etudiants.repository;

import com.groupeisi.etudiants.entity.Etudiant;

import java.util.List;

public interface EtudiantRepository {
    Etudiant save(Etudiant etudiant);
    Etudiant update(Etudiant etudiant);
    Etudiant findById(Long id);
    List<Etudiant> findAll();
    void deleteById(Long id);
}
