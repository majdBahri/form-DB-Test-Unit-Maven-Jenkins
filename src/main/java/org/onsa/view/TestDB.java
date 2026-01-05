package org.onsa.view;
import org.onsa.util.DBConnection;

import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class TestDB {
    public static void main(String[] args) {
        Connection c = DBConnection.getConnection();
        if (c != null) {
            System.out.println("Connexion OK !");
            //String sql = "INSERT INTO etudiant('bb', 'bbb', 'b@bb.com')";
            try {
                Statement t=c.createStatement();
                t.executeUpdate("INSERT INTO etudiant(nom, prenom, email) VALUES('bb', 'bbb', 'b@bb.com')");

                //t.executeUpdate(sql);
            } catch (SQLException e) {
                throw new RuntimeException(e);
            }

        } else {
            System.out.println("Connexion échouée !");
        }
    }
}

