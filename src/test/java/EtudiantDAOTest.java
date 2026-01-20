package org.onsa.etudiantDAO;

import org.junit.jupiter.api.Test;
import org.onsa.model.Etudiant;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class EtudiantDAOTest {

    @Test
    void testAjouterEtLister() throws Exception {
        EtudiantDAO dao = new EtudiantDAO();

        // Ajouter un étudiant test
        Etudiant e = new Etudiant("Test", "JUnit", "test@example.com");
        dao.ajouter(e);

        // Vérifier qu’il est bien dans la liste
        List<Etudiant> etudiants = dao.lister();
        boolean found = etudiants.stream().anyMatch(st -> st.getEmail().equals("test@example.com"));
        assertTrue(found);
    }
}
