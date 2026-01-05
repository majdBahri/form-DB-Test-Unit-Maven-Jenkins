package org.onsa.view;

import org.onsa.etudiantDAO.EtudiantDAO;
import org.onsa.model.Etudiant;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainFrame extends JFrame {

    JTextField txtNom, txtPrenom, txtEmail;
    JTable table;
    DefaultTableModel model;
    EtudiantDAO dao = new EtudiantDAO();

    public MainFrame() {
        setTitle("Gestion Étudiants");
        setSize(600, 400);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel form = new JPanel(new GridLayout(4, 2));
        txtNom = new JTextField();
        txtPrenom = new JTextField();
        txtEmail = new JTextField();

        form.add(new JLabel("Nom"));
        form.add(txtNom);
        form.add(new JLabel("Prénom"));
        form.add(txtPrenom);
        form.add(new JLabel("Email"));
        form.add(txtEmail);

        JButton btnAjouter = new JButton("Ajouter");
        form.add(btnAjouter);

        add(form, BorderLayout.NORTH);

        model = new DefaultTableModel(new String[]{"ID", "Nom", "Prénom", "Email"}, 0);
        table = new JTable(model);
        add(new JScrollPane(table), BorderLayout.CENTER);

        btnAjouter.addActionListener(e -> {
            dao.ajouter(new Etudiant(
                    txtNom.getText(),
                    txtPrenom.getText(),
                    txtEmail.getText()
            ));
            chargerTable();
        });

        chargerTable();
    }

    private void chargerTable() {
        model.setRowCount(0);
        dao.lister().forEach(e ->
                model.addRow(new Object[]{
                        e.getId(), e.getNom(), e.getPrenom(), e.getEmail()
                })
        );
    }
}
