/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package univresidadgui;

/**
 *
 * @author pat_b
 */
public class Muestreo extends javax.swing.JFrame {

    
    
    
    public Muestreo() {
        initComponents();
    }
    
   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        Muestreo = new javax.swing.JPanel();
        jbAc = new javax.swing.JToggleButton();
        jbEdit = new javax.swing.JToggleButton();
        jbDelet = new javax.swing.JToggleButton();
        jScrollPane1 = new javax.swing.JScrollPane();
        jtPantalla = new javax.swing.JTable();

        Muestreo.setBackground(new java.awt.Color(255, 255, 255));

        jbAc.setFont(new java.awt.Font("Times New Roman", 0, 11)); // NOI18N
        jbAc.setForeground(new java.awt.Color(0, 0, 102));
        jbAc.setText("Aceptar ");
        jbAc.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbAcActionPerformed(evt);
            }
        });

        jbEdit.setFont(new java.awt.Font("Times New Roman", 0, 11)); // NOI18N
        jbEdit.setForeground(new java.awt.Color(0, 0, 102));
        jbEdit.setText("Editar ");
        jbEdit.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbEditActionPerformed(evt);
            }
        });

        jbDelet.setFont(new java.awt.Font("Times New Roman", 0, 11)); // NOI18N
        jbDelet.setForeground(new java.awt.Color(0, 0, 102));
        jbDelet.setText("Borrar ");
        jbDelet.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jbDeletActionPerformed(evt);
            }
        });

        jScrollPane1.setFont(new java.awt.Font("Times New Roman", 0, 11)); // NOI18N

        jtPantalla.setFont(new java.awt.Font("Times New Roman", 0, 11)); // NOI18N
        jtPantalla.setForeground(new java.awt.Color(0, 0, 102));
        jtPantalla.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null},
                {null, null, null, null, null, null, null, null}
            },
            new String [] {
                "Nombre ", "Apellido M.", "Apellido P.", "Ocupación", "Sueldo ", "Fecha de nacimiento", "Código ", "Prom. Hrs. Semanales"
            }
        ) {
            Class[] types = new Class [] {
                java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.String.class, java.lang.Float.class, java.lang.String.class, java.lang.Long.class, java.lang.Double.class
            };

            public Class getColumnClass(int columnIndex) {
                return types [columnIndex];
            }
        });
        jtPantalla.setColumnSelectionAllowed(true);
        jtPantalla.setSelectionBackground(new java.awt.Color(72, 237, 43));
        jScrollPane1.setViewportView(jtPantalla);
        jtPantalla.getColumnModel().getSelectionModel().setSelectionMode(javax.swing.ListSelectionModel.SINGLE_SELECTION);

        javax.swing.GroupLayout MuestreoLayout = new javax.swing.GroupLayout(Muestreo);
        Muestreo.setLayout(MuestreoLayout);
        MuestreoLayout.setHorizontalGroup(
            MuestreoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(MuestreoLayout.createSequentialGroup()
                .addComponent(jbEdit)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(jbDelet)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addComponent(jbAc))
            .addGroup(MuestreoLayout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 871, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );
        MuestreoLayout.setVerticalGroup(
            MuestreoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(MuestreoLayout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 248, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(MuestreoLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jbEdit)
                    .addComponent(jbDelet)
                    .addComponent(jbAc))
                .addContainerGap(26, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(Muestreo, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(Muestreo, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 0, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents
    
    
    private void jbEditActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbEditActionPerformed
        if (jbEdit.isSelected()==true) {
            
            
        }
    }//GEN-LAST:event_jbEditActionPerformed

    
    private void jbDeletActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbDeletActionPerformed
       
    }//GEN-LAST:event_jbDeletActionPerformed

    private void jbAcActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jbAcActionPerformed
        if(jbAc.isSelected()==true){
            System.exit(0); 
           
        }
    }//GEN-LAST:event_jbAcActionPerformed

    /**
     * @param args the command line arguments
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
            java.util.logging.Logger.getLogger(Muestreo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Muestreo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Muestreo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Muestreo.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Muestreo().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JPanel Muestreo;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JToggleButton jbAc;
    private javax.swing.JToggleButton jbDelet;
    private javax.swing.JToggleButton jbEdit;
    private javax.swing.JTable jtPantalla;
    // End of variables declaration//GEN-END:variables
}
