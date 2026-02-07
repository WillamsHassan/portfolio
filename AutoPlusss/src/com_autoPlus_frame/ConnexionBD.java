/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com_autoPlus_frame;
import java.sql.Connection;
import java.sql.DriverManager;
/**
 *
 * @author WILLIAMS HASSAN
 */
public class ConnexionBD {
    Connection conn =null;
    public static Connection Connexion(){
        try{
            //chargement du pilote jdbc pour mysql et creation de la connexion
            Class.forName("com.mysql.jdbc.Driver");
            Connection conn = DriverManager.getConnection("jdbc:mysql://localhost/auto_plus","root","");
            if((conn!=null))
                System.out.println("Connexion a la base de donnée a été établir avec succès!");
            else
                System.out.println("Problème de connexion a la base de donnée");
            return conn;
            
        }catch(Exception e){
            System.out.println("--> SQLException: " + e);
        return null;
        }
    }
    
}
