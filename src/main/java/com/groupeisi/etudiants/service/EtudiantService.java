package com.groupeisi.etudiants.service;

import com.groupeisi.etudiants.entity.Etudiant;

import java.util.List;

public interface EtudiantService {
    Etudiant save(Etudiant etudiant);
    Etudiant update(Etudiant etudiant);
    Etudiant findById(Long id);
    List<Etudiant> findAll();
    void deleteById(Long id);
}
