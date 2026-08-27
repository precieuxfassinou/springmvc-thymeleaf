-- PostgreSQL - base gestion_etudiants
-- CREATE DATABASE gestion_etudiants;
CREATE TABLE IF NOT EXISTS etudiants (
    id        BIGSERIAL PRIMARY KEY,
    matricule VARCHAR(30)  NOT NULL UNIQUE,
    nom       VARCHAR(60)  NOT NULL,
    prenom    VARCHAR(60)  NOT NULL,
    email     VARCHAR(120),
    filiere   VARCHAR(60)
);
INSERT INTO etudiants (matricule, nom, prenom, email, filiere) VALUES
 ('ISI-2026-001','Diop','Awa','awa.diop@isi.sn','Génie Logiciel'),
 ('ISI-2026-002','Ndiaye','Moussa','m.ndiaye@isi.sn','Réseaux'),
 ('ISI-2026-003','Fall','Fatou','fatou.fall@isi.sn','Génie Logiciel')
ON CONFLICT (matricule) DO NOTHING;
