/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com_autoPlus_frame;

import java.sql.ResultSet;
import javax.swing.table.TableModel;
import javax.swing.table.DefaultTableModel;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Vector;

/**
 *
 * @author WILLIAMS HASSAN
 */
public class abutils {
     public static DefaultTableModel getDataModel() {
        DefaultTableModel tableModel = new DefaultTableModel();

        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;

        try {
            conn = ConnexionBD.Connexion(); // Établir la connexion à la base de données (à adapter selon votre méthode de connexion)
            String requete = "SELECT * FROM cadidat_table order by nom asc";
            ps = conn.prepareStatement(requete);
            rs = ps.executeQuery();

            // Récupérer les métadonnées (noms de colonnes)
            int numCols = rs.getMetaData().getColumnCount();
            Vector<String> columnNames = new Vector<>();
            for (int i = 1; i <= numCols; i++) {
                columnNames.add(rs.getMetaData().getColumnName(i));
            }
            tableModel.setColumnIdentifiers(columnNames);

            // Ajouter les lignes de données au modèle de table
            while (rs.next()) {
                Vector<Object> row = new Vector<>();
                for (int i = 1; i <= numCols; i++) {
                    row.add(rs.getObject(i));
                }
                tableModel.addRow(row);
            }

        } catch (SQLException e) {
            e.printStackTrace(); // Gérer les erreurs de connexion ou d'exécution de requête
        } finally {
            // Fermer les ressources ResultSet, PreparedStatement et la connexion
            try {
                if (rs != null) rs.close();
                if (ps != null) ps.close();
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }

        return tableModel;
    } 

    static TableModel reslSetToTableModel(ResultSet rs) {
        
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    static TableModel resultSetToTableModel(ResultSet rs) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
