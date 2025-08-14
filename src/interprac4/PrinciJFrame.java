
package interprac4;

import Acesso.DAO.Conexion;
import Acesso.DTO.DatosDTO;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;
import javax.swing.table.DefaultTableModel;

public class PrinciJFrame extends javax.swing.JFrame {
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(PrinciJFrame.class.getName());
    
    List<DatosDTO> ListaDatos = new ArrayList();
    DatosDTO datosDTO;

    DefaultTableModel tablamodelo = new DefaultTableModel();

    public PrinciJFrame() {
        initComponents();
        cargartitulos();
        Conexion conexion = new Conexion();
        conexion.abrirconexion();
        if (conexion.LeerDatos()){
            ListaDatos = conexion.Listado();
            cargarcontenido();
        }
        conexion.cerrarconexion();
    }

   
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jScrollPane1 = new javax.swing.JScrollPane();
        TablaDat = new javax.swing.JTable();
        jButton1 = new javax.swing.JButton();
        btnlista = new javax.swing.JButton();
        btnactualiza = new javax.swing.JButton();
        btnborrar = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        TablaDat.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null},
                {null, null, null, null}
            },
            new String [] {
                "ID", "Nombre", "Edad", "Correo"
            }
        ));
        jScrollPane1.setViewportView(TablaDat);

        jButton1.setBackground(new java.awt.Color(0, 0, 0));
        jButton1.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        jButton1.setForeground(new java.awt.Color(255, 255, 255));
        jButton1.setText("jButton1");
        jButton1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton1ActionPerformed(evt);
            }
        });

        btnlista.setBackground(new java.awt.Color(0, 0, 0));
        btnlista.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        btnlista.setForeground(new java.awt.Color(255, 255, 255));
        btnlista.setText("Lista");
        btnlista.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnlistaActionPerformed(evt);
            }
        });

        btnactualiza.setBackground(new java.awt.Color(0, 0, 0));
        btnactualiza.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        btnactualiza.setForeground(new java.awt.Color(255, 255, 255));
        btnactualiza.setText("Actualiza");
        btnactualiza.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnactualizaActionPerformed(evt);
            }
        });

        btnborrar.setBackground(new java.awt.Color(0, 0, 0));
        btnborrar.setFont(new java.awt.Font("Segoe UI", 2, 14)); // NOI18N
        btnborrar.setForeground(new java.awt.Color(255, 255, 255));
        btnborrar.setText("Borrar");
        btnborrar.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnborrarActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 569, Short.MAX_VALUE)
            .addGroup(layout.createSequentialGroup()
                .addGap(138, 138, 138)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jButton1, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnlista, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(btnactualiza, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                    .addComponent(btnborrar, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))
                .addGap(111, 111, 111))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 209, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jButton1)
                    .addComponent(btnactualiza))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnborrar)
                    .addComponent(btnlista))
                .addGap(0, 30, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jButton1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton1ActionPerformed
        // TODO add your handling code here:
        CapJFrame captura = new CapJFrame ();
        captura.setVisible(true);
    }//GEN-LAST:event_jButton1ActionPerformed

    private void TablaDatMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_TablaDatMouseClicked
        // TODO add your handling code here:
        int nfilas=0;
        int fila=0;
        int vid=0,edad=0;
        String nombre="",Correo="";
        
        nfilas = TablaDat.getSelectedRowCount();
        if (nfilas == 1){
            fila = TablaDat.getSelectedRow();
            vid = (int)TablaDat.getValueAt(fila, 0);
            nombre= (String)TablaDat.getValueAt(fila, 1);
            edad = (int) TablaDat.getValueAt(fila,2);
            Correo= (String)TablaDat.getValueAt(fila, 3);
            datosDTO = new DatosDTO(vid, nombre, edad, Correo);
        }
    }
   
    private void btnlistaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnlistaActionPerformed
        // TODO add your handling code here:
        TablaDat.removeAll();
        tablamodelo = new DefaultTableModel();
        Conexion conexion = new Conexion();
        conexion.abrirconexion();
        if (conexion.LeerDatos()){
            ListaDatos.clear();
            ListaDatos = conexion.Listado();
            cargartitulos();
            cargarcontenido();
        }
    }//GEN-LAST:event_btnlistaActionPerformed

    private void btnactualizaActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnactualizaActionPerformed
        // TODO add your handling code here:
        ActualJFrame actualizaJFrame = new ActualJFrame(datosDTO);
        actualizaJFrame.setVisible(true);
        
        actualizaJFrame.addWindowListener(new WindowAdapter(){
            @Override
            public void windowClosed(WindowEvent e){
                TablaDat.removeAll();
                tablamodelo = new DefaultTableModel();
                Conexion conexion = new Conexion();
                conexion.abrirconexion();
                if (conexion.LeerDatos()){
                ListaDatos.clear();
                ListaDatos = conexion.Listado();
                cargartitulos();
                cargarcontenido();
                }
            }
        });
    }//GEN-LAST:event_btnactualizaActionPerformed

    private void btnborrarActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnborrarActionPerformed
        // TODO add your handling code here:
        Conexion conexion = new Conexion();
        int res = JOptionPane.showConfirmDialog(this, "Esta seguro de borrar el dato");
        if(res == JOptionPane.OK_OPTION){
        conexion.abrirconexion();
        if (conexion.borrarDato(datosDTO.getId())){
            JOptionPane.showMessageDialog(this, "Eliminado correctamente");
                TablaDat.removeAll();
                tablamodelo = new DefaultTableModel();
                ListaDatos.clear();
                ListaDatos = conexion.Listado();
                cargartitulos();
                cargarcontenido(); 
        } 
    }//GEN-LAST:event_btnborrarActionPerformed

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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(() -> new PrinciJFrame().setVisible(true));
          public void run() {
                new PrinciJFrame().setVisible(true);
            }
        });
    }

private void cargartitulos(){
        tablamodelo.addColumn("ID");
        tablamodelo.addColumn("Nombre");
        tablamodelo.addColumn("Edad");
        tablamodelo.addColumn("Correo");
        TablaDat.setModel(tablamodelo);

    }

 private void cargarcontenido() {
    tablamodelo.setRowCount(0); // Limpiar tabla
    for (DatosDTO dato : ListaDatos) {
        Object[] fila = new Object[] {
            dato.getId(),
            dato.getNombre(),
            dato.getEdad(),
            dato.getCorreo(),
        };
        tablamodelo.addRow(fila);
    }
}

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JTable TablaDat;
    private javax.swing.JButton btnactualiza;
    private javax.swing.JButton btnborrar;
    private javax.swing.JButton btnlista;
    private javax.swing.JButton jButton1;
    private javax.swing.JScrollPane jScrollPane1;
    // End of variables declaration//GEN-END:variables
}
