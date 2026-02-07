/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JFrame.java to edit this template
 */
package com_autoPlus_frame;
import com.itextpdf.text.BadElementException;
import static com_autoPlus_frame.Liste_des_Candidats.test;
import javax.swing.JOptionPane;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.MessageFormat;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultComboBoxModel;
import javax.swing.JOptionPane;
import javax.swing.JFrame;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.DocumentException;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.pdf.draw.LineSeparator;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.awt.Desktop;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Statement;
/**
 *
 * @author WILLIAMS HASSAN
 */
public class vehicules extends javax.swing.JFrame {
     Connection conn =null;
     ResultSet rs= null;
     PreparedStatement ps = null;
     static String test;
    /**
     * Creates new form vehicules
     */
     1           
    public vehicules() {
          conn = ConnexionBD.Connexion();
        initComponents();
         try {
             chargeidcontrat();
         } catch (SQLException ex) {
             Logger.getLogger(vehicules.class.getName()).log(Level.SEVERE, null, ex);
         }
        Affichage();
        Deplacer();
    }
    public void PrintNote() throws SQLException, ClassNotFoundException{
        File folder = new File("documents");
        if(!folder.exists()){
            folder.mkdir();
        }try {
        String nom_fichier = "documents/Informations_de_"+matricule+".pdf";
        Font TitleFont = new Font(Font.FontFamily.TIMES_ROMAN,16,Font.BOLD,BaseColor.BLUE);
        Font RedFont = new Font(Font.FontFamily.TIMES_ROMAN,14,Font.BOLD,BaseColor.RED);
        File imageEleve = new File("Users/Fabrice/Documents/NetBeansProjects/ecole/src/img/logo.jpg");
        String chemin = imageEleve.getAbsolutePath();
        LineSeparator ls = new LineSeparator();
        ls.setLineColor(BaseColor.BLUE);
        Image image = null;
        BD bd = new BD();
        Document document = new Document();
        Connection conn = bd.connect();
        String nom = null,prenom = null,date_n = null,lieu_n = null,tel = null,classe = null,mat = null;
        
            Statement stm = conn.createStatement();
            ResultSet rs = stm.executeQuery("SELECT * FROM eleve WHERE matricule = \""+matricule+"\"");
             while (rs.next()) {
          
                nom = rs.getString("nom");prenom = rs.getString("prenom");date_n = rs.getString("date_naissance");
                    lieu_n = rs.getString("lieu_naissance");tel = rs.getString("tel_parent");classe = rs.getString("classe");mat = matricule;
            }
           // rs.first(); 
            String redV = "OUI";
            int red = rs.getInt("redoublant");
            if(red == 1){
                redV = "OUI";
            }else{
                redV = "NON";
            }
            //
            if(imageEleve.exists()){
                image = Image.getInstance(chemin);
            }else{
                image = Image.getInstance("C:\\ecole\\src\\img\\logo.jpg");
            }
            PdfWriter.getInstance(document, new FileOutputStream(nom_fichier));
            document.open();
            document.addTitle("Informations sur l'élève "+nom+" "+prenom);
            document.addAuthor("AU-INFO");
            nom = nom.toUpperCase(); prenom = prenom.toUpperCase();
            Paragraph preface = new Paragraph();
            Paragraph titre = new Paragraph("INFORMATIONS SUR L'ELEVE "+nom+" "+prenom,TitleFont);
            titre.setAlignment(Element.ALIGN_CENTER);
            preface.add(titre);
            //ajout de l'image
            image.scaleAbsolute(120,120);
            document.add(image);
            preface.add(ls);
            //création des chunks
            Chunk c_nom = new Chunk(nom,RedFont);Chunk c_prenom = new Chunk(prenom,RedFont);
            Chunk c_date_n = new Chunk(date_n,RedFont);
            Chunk c_lieu_n = new Chunk(lieu_n,RedFont);
            Chunk c_tel = new Chunk(tel,RedFont);
            Chunk c_classe = new Chunk(classe,RedFont);
            Chunk c_mat = new Chunk(mat,RedFont);
            Chunk c_red = new Chunk(redV,RedFont);
            preface.add(new Paragraph(" "));preface.add(new Paragraph(" "));
            preface.add("MATRICULE DE l'ELEVE : ");preface.add(c_mat);preface.add(new Paragraph(" "));
            preface.add("NOM DE l'ELEVE : ");preface.add(c_nom);preface.add(new Paragraph(" "));
            preface.add("PRENOM DE l'ELEVE : ");preface.add(c_prenom);preface.add(new Paragraph(" "));
            preface.add("DATE DE NAISSANCE : ");preface.add(c_date_n);preface.add(new Paragraph(" "));
            preface.add("LIEU DE NAISSANCE : ");preface.add(c_lieu_n);preface.add(new Paragraph(" "));
            preface.add("TELEPHONE : ");preface.add(c_tel);preface.add(new Paragraph(" "));
            preface.add("CLASSE DE l'ELEVE : ");preface.add(c_classe);preface.add(new Paragraph(" "));
            preface.add("REDOUBLE-T-IL LA CLASSE ? : ");preface.add(c_red);preface.add(new Paragraph(" "));
            document.add(preface);
            document.close();
            UI ui = new UI();
            ui.SetRed();
            int valid = JOptionPane.showOptionDialog(
                  null,
                    new Object[]{
                        "Voulez-vous directement ouvrir le fichier ?",
                        "___________________________________________",
                        "Cliquez sur \"OUI\" pour ouvrir ou sur \"NON\" pour annuler",
                    },
                    "Ouverture du fichier "+nom_fichier,
                    JOptionPane.YES_NO_OPTION,
                    JOptionPane.WARNING_MESSAGE,
                    null,
                    null,
                    "OK"
            );
            if(valid == JOptionPane.OK_OPTION){
                File ouvrir = new File(nom_fichier);
                Desktop desk = Desktop.getDesktop();
                desk.open(ouvrir);
            }
            
        } catch (SQLException ex) {
            Logger.getLogger(Eleve.class.getName()).log(Level.SEVERE, null, ex);
        } catch (BadElementException ex) {
            Logger.getLogger(Eleve.class.getName()).log(Level.SEVERE, null, ex);
        } catch (IOException ex) {
            Logger.getLogger(Eleve.class.getName()).log(Level.SEVERE, null, ex);
        } catch (DocumentException ex) {
            Logger.getLogger(Eleve.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public void Affichage(){
    try{
       String requete = "SELECT matriculation as 'matriculation', type as 'type', marque as 'marque', "
                       + "montant as 'montant', id_cont as 'id_cont' FROM vehicule";
        
        ps = conn.prepareStatement(requete);
        rs = ps.executeQuery();
        
        // Création d'un DefaultTableModel avec les colonnes spécifiées
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("Matricule");
        model.addColumn("Type");
        model.addColumn("Marque");
        model.addColumn("Montant");
        model.addColumn("Id_cont");
       
        
        // Remplir le modèle avec les données du ResultSet
        while (rs.next()) {
            Object[] row = {
                rs.getString("matriculation"),
                rs.getString("type"),
                rs.getString("marque"),
                rs.getInt("montant"),
                rs.getString("id_cont"),
                
            };
            model.addRow(row);
        }
        
        // Affecter le modèle à votre JTable (assumant que Table est un composant JTable)
        Table1.setModel(model);
    }catch(Exception e){
        System.out.println(e);
    }
}
    public void Clear(){
    txtv.setText("");
    txttype.setText("");
    txtmarque.setText("");
    txtmontant.setText("");
    txtper.setSelectedItem("");
    }
    public void Deplacer() {
        
    try {
        int row = Table1.getSelectedRow();
        if (row == -1) {
            // Aucune ligne sélectionnée
            //JOptionPane.showMessageDialog(null, "Veuillez sélectionner une ligne.");
            return;
        }
        
        // Assurez-vous que le modèle de la table a au moins une colonne
        if (Table1.getColumnCount() < 1) {
            JOptionPane.showMessageDialog(null, "Le modèle de la table est vide.");
            return;
        }

        // Récupère la valeur de la cellule sélectionnée
        test = Table1.getModel().getValueAt(row, 0).toString();
        
        // Prépare la requête SQL avec un paramètre
        String requet = "SELECT * FROM vehicule WHERE matriculation= ?";
        ps = conn.prepareStatement(requet);
        ps.setString(1, test);
        
        // Exécute la requête
        rs = ps.executeQuery();
        
        if (rs.next()) {
            txtv.setText(rs.getString("matriculation"));
            txttype.setText(rs.getString("type"));
            txtmarque.setText(rs.getString("marque"));
            txtmontant.setText(rs.getString("montant"));

            // Mise à jour du JComboBox avec l'ID du contrat sélectionné
            String idCont = rs.getString("id_cont");

            // Assurez-vous que le JComboBox contient l'élément
            if (idCont != null && !idCont.isEmpty()) {
                DefaultComboBoxModel<String> model = (DefaultComboBoxModel<String>) txtper.getModel();
                // Définir l'élément sélectionné
                txtper.setSelectedItem(idCont);
            }
        } else {
            // Aucun résultat trouvé
            JOptionPane.showMessageDialog(null, "Aucun résultat trouvé pour la valeur sélectionnée.");
        }
    } catch (SQLException e) {
        JOptionPane.showMessageDialog(null, "Erreur lors de la récupération des données: " + e.getMessage());
    } finally {
        // Nettoyage des ressources
        try {
            if (rs != null) rs.close();
            if (ps != null) ps.close();
        } catch (SQLException e) {
            System.out.println("Erreur lors de la fermeture des ressources: " + e.getMessage());
        }
    }
}

    
public String gettableresult(){
    return test;
}
    
    
    
    public void chargeidcontrat()throws SQLException{
        try{
            String query = "select id_contrat from contrat";
        ps= conn.prepareStatement(query);
        ResultSet res = ps.executeQuery(query);
        while(res.next()){
            txtper.addItem(res.getString("id_contrat"));
        }
        }catch(Exception e){
            System.out.println(e);
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        jLabel1 = new javax.swing.JLabel();
        jLabel2 = new javax.swing.JLabel();
        jLabel3 = new javax.swing.JLabel();
        jLabel4 = new javax.swing.JLabel();
        jLabel5 = new javax.swing.JLabel();
        txtv = new javax.swing.JTextField();
        txtmarque = new javax.swing.JTextField();
        txtmontant = new javax.swing.JTextField();
        txttype = new javax.swing.JTextField();
        jScrollPane1 = new javax.swing.JScrollPane();
        Table1 = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        txtper = new javax.swing.JComboBox<>();
        jButton1 = new javax.swing.JButton();
        jButton2 = new javax.swing.JButton();
        jButton3 = new javax.swing.JButton();
        jButton4 = new javax.swing.JButton();
        jLabel6 = new javax.swing.JLabel();

        setDefaultCloseOperation(javax.swing.WindowConstants.DISPOSE_ON_CLOSE);
        setCursor(new java.awt.Cursor(java.awt.Cursor.DEFAULT_CURSOR));
        setFocusTraversalPolicyProvider(true);

        jLabel1.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel1.setText("Id_Véhicule:");

        jLabel2.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel2.setText("Marque:");

        jLabel3.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel3.setText("Type :");

        jLabel4.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel4.setText("id_contrat");

        jLabel5.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel5.setText("Monatnt:");

        txttype.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txttypeActionPerformed(evt);
            }
        });

        Table1.setAutoCreateRowSorter(true);
        Table1.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        Table1.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "Title 1", "Title 2", "Title 3", "Title 4"
            }
        ));
        Table1.setShowGrid(true);
        Table1.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                Table1MouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(Table1);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 439, Short.MAX_VALUE)
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 90, Short.MAX_VALUE)
        );

        txtper.setBackground(new java.awt.Color(204, 204, 204));
        txtper.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtperActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addContainerGap()
                                .addComponent(jLabel1)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                .addComponent(txtv, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel3)
                                    .addComponent(jLabel2))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel2Layout.createSequentialGroup()
                                        .addGap(6, 6, 6)
                                        .addComponent(txtmarque, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(txttype, javax.swing.GroupLayout.PREFERRED_SIZE, 126, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel2Layout.createSequentialGroup()
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jLabel5)
                                    .addComponent(jLabel4))
                                .addGap(1, 1, 1)
                                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addComponent(txtmontant, javax.swing.GroupLayout.DEFAULT_SIZE, 126, Short.MAX_VALUE)
                                    .addComponent(txtper, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
                        .addGap(18, 18, 18)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 452, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addGap(90, 90, 90)
                        .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap()
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel1)
                            .addComponent(txtv, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel3)
                            .addComponent(txttype, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel2)
                            .addComponent(txtmarque, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel5)
                            .addComponent(txtmontant, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel4)
                            .addComponent(txtper, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                    .addGroup(jPanel2Layout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(17, 17, 17)))
                .addComponent(jPanel3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
        );

        jButton1.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton1.setText("MODFIER");
        jButton1.setActionCommand("");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        jButton2.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton2.setText("SUPPRIMER");
        jButton2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton2ActionPerformed(evt);
            }
        });

        jButton3.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton3.setText("AJOUTER");
        jButton3.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton3ActionPerformed(evt);
            }
        });

        jButton4.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jButton4.setText("IMPRIMER");
        jButton4.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton4ActionPerformed(evt);
            }
        });

        jLabel6.setBackground(new java.awt.Color(51, 51, 255));
        jLabel6.setFont(new java.awt.Font("Times New Roman", 1, 14)); // NOI18N
        jLabel6.setHorizontalAlignment(javax.swing.SwingConstants.CENTER);
        jLabel6.setText("GESTION DES VEHICULES");

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel6, javax.swing.GroupLayout.DEFAULT_SIZE, 708, Short.MAX_VALUE)
                .addContainerGap())
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                    .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                        .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGroup(layout.createSequentialGroup()
                            .addGap(127, 127, 127)
                            .addComponent(jButton3)
                            .addGap(18, 18, 18)
                            .addComponent(jButton1)
                            .addGap(18, 18, 18)
                            .addComponent(jButton2)
                            .addGap(17, 17, 17)
                            .addComponent(jButton4)))
                    .addContainerGap()))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jLabel6, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 282, Short.MAX_VALUE))
            .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(layout.createSequentialGroup()
                    .addGap(38, 38, 38)
                    .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, 201, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(35, 35, 35)
                    .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jButton3)
                        .addComponent(jButton1)
                        .addComponent(jButton2)
                        .addComponent(jButton4))
                    .addContainerGap(18, Short.MAX_VALUE)))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txttypeActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txttypeActionPerformed
        
    }//GEN-LAST:event_txttypeActionPerformed

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        String matriculation  = txtv.getText();
        String type = txttype.getText();
        String marque = txtmarque.getText();
        String montant = txtmontant.getText();
        String nom_personnel = txtper.getSelectedItem().toString();

        //String requete = "update cadidat_table set mat='"+t1+"',nom='"+t2+"',prenom='"+t3+"',date_naissance='"+t4+"',age='"+t5+"',sexe='"+t6+"',gsm='"+t7+"',email='"+t8+"' where mat='"+t1+"' ";

        try {

            String requete = "UPDATE vehicule SET type=?, marque=?, montant=?, id_cont=? WHERE matriculation=?";
            System.out.println("Requête SQL : " + requete);
            // Préparation de la requête avec PreparedStatement
            ps = conn.prepareStatement(requete);
            ps.setString(1, type);
            ps.setString(2,marque);
            ps.setInt(3, Integer.parseInt(montant) );
            ps.setString(4, nom_personnel);
            ps.setString(5, matriculation);


            // Exécution de la requête d'UPDATE
            int rowsUpdated = ps.executeUpdate();

            // Vérification si la mise à jour a réussi
            if (rowsUpdated > 0) {
                JOptionPane.showMessageDialog(null, "Modification effectuée avec succès!");
                vehicules inf = new vehicules();
                inf.Clear();
                inf.Affichage();

            } else {
                JOptionPane.showMessageDialog(null, "La modification a échoué.");
            }
        } catch (SQLException ex) {
            System.out.println(ex);
        }
        Affichage();
    }//GEN-LAST:event_jButton1ActionPerformed

    private void jButton2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton2ActionPerformed
        try{
            if(JOptionPane.showConfirmDialog(null,"Attention vous devez supprimer un cadidat,voulez-vous vraiment le supprimer?",
                "Supprimer Candidat",JOptionPane.YES_NO_OPTION)==JOptionPane.OK_OPTION)
        if(txtv.getText().length()!=0){
            String requete = "DELETE FROM vehicule WHERE matriculation=?";
            ps = conn.prepareStatement(requete);
            ps.setString(1,txtv.getText());
            ps.execute();
            System.out.println("Supprimer avec succès");
            JOptionPane.showMessageDialog(null,"Supprimer");
            Affichage();
        }else{JOptionPane.showMessageDialog(null,"Veillez selectionner un candidat");}
        }catch(Exception e){
            System.out.println(e);
        }
        //Supprimerok.setEnabled(false);
        //JModifier.setEnabled(false);
        //Clear();
        //Affichage();
    }//GEN-LAST:event_jButton2ActionPerformed

    private void jButton3ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton3ActionPerformed
        if (txtv.getText().equals("")) {
            // Si le champ est vide
            System.out.println("Le champ matricule est vide.");
        }
        try{
            String requete = "INSERT  vehicule (matriculation,type,marque,montant,id_cont) VALUES(?,?,?,?,?)";
            ps = conn.prepareStatement(requete);
            ps.setString(1, txtv.getText());
            ps.setString(2, txttype.getText());
            ps.setString(3, txtmarque.getText());
            ps.setString(4, txtmontant.getText());
            ps.setString(5, txtper.getSelectedItem().toString());

            ps.execute();

            JOptionPane.showMessageDialog(null,"Enregistré avec succès!");
            Affichage();
            Clear();
        }catch(Exception e){
            System.out.println("--> SQLException : " + e);
        }finally{
            try{
                ps.close();
                rs.close();
            } catch (Exception e) {

            }
        }
    }//GEN-LAST:event_jButton3ActionPerformed

    private void jButton4ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton4ActionPerformed
         MessageFormat header = new MessageFormat("Liste des Véhicules");
         MessageFormat footer = new MessageFormat("Page{0,number}");

         try{
            Table1.print(JTable.PrintMode.NORMAL, header, footer);
             }catch(java.awt.print.PrinterException e){
              System.err.format("Erreur d'impression",e.getMessage());
            }
      
    }//GEN-LAST:event_jButton4ActionPerformed

    private void Table1MouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_Table1MouseClicked
        Deplacer();
    }//GEN-LAST:event_Table1MouseClicked

    private void txtperActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtperActionPerformed
         try {
             chargeidcontrat();
         } catch (SQLException ex) {
             Logger.getLogger(vehicules.class.getName()).log(Level.SEVERE, null, ex);
         }
    }//GEN-LAST:event_txtperActionPerformed

    /**
     * @param args the command         try{
 line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(vehicules.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(vehicules.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(vehicules.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(vehicules.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new vehicules().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable Table1;
    private javax.swing.JButton jButton1;
    private javax.swing.JButton jButton2;
    private javax.swing.JButton jButton3;
    private javax.swing.JButton jButton4;
    private javax.swing.JLabel jLabel1;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3;
    private javax.swing.JLabel jLabel4;
    private javax.swing.JLabel jLabel5;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField txtmarque;
    private javax.swing.JTextField txtmontant;
    private javax.swing.JComboBox<String> txtper;
    private javax.swing.JTextField txttype;
    private javax.swing.JTextField txtv;
    // End of variables declaration//GEN-END:variables
}
