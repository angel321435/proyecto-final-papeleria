package papeleria;

import static com.mysql.cj.conf.PropertyKey.logger;
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.sql.*;

public class RegistroEmpleado extends JFrame {

    private JTextField txtNombre;
    private JTextField txtApePat;
    private JTextField txtApeMat;
    private JTextField txtFecha; // formato YYYY-MM-DD
    private JButton btnGuardar;
    private JLabel lblEstado;

    public RegistroEmpleado() {
        super("Registro de Empleado");
        construirUI();
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    
  

    private void construirUI() {
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setSize(430, 320);
        setLocationRelativeTo(null);
        setLayout(null); // uso simple de layout absoluto

        JLabel lblTitulo = new JLabel("Registrar Empleado");
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblTitulo.setBounds(120, 10, 200, 25);
        add(lblTitulo);

        JLabel lblNombre = new JLabel("Nombre:");
        lblNombre.setBounds(30, 50, 120, 25);
        add(lblNombre);

        txtNombre = new JTextField();
        txtNombre.setBounds(170, 50, 220, 25);
        add(txtNombre);

        JLabel lblApePat = new JLabel("Apellido Paterno:");
        lblApePat.setBounds(30, 90, 120, 25);
        add(lblApePat);

        txtApePat = new JTextField();
        txtApePat.setBounds(170, 90, 220, 25);
        add(txtApePat);

        JLabel lblApeMat = new JLabel("Apellido Materno:");
        lblApeMat.setBounds(30, 130, 120, 25);
        add(lblApeMat);

        txtApeMat = new JTextField();
        txtApeMat.setBounds(170, 130, 220, 25);
        add(txtApeMat);

        JLabel lblFecha = new JLabel("Fecha Nac (YYYY-MM-DD):");
        lblFecha.setBounds(30, 170, 180, 25);
        add(lblFecha);

        txtFecha = new JTextField();
        txtFecha.setBounds(220, 170, 170, 25);
        add(txtFecha);

        btnGuardar = new JButton("Guardar");
        btnGuardar.setBounds(150, 210, 120, 30);
        add(btnGuardar);

        lblEstado = new JLabel("");
        lblEstado.setBounds(30, 250, 360, 25);
        add(lblEstado);

        // acción del botón
        btnGuardar.addActionListener(e -> guardarEmpleado());

        setVisible(true);
    }

    private void guardarEmpleado() {
        String nombre = txtNombre.getText().trim();
        String apePat = txtApePat.getText().trim();
        String apeMat = txtApeMat.getText().trim();
        String fecha = txtFecha.getText().trim(); // espera YYYY-MM-DD

        if (nombre.isEmpty() || apePat.isEmpty() || apeMat.isEmpty() || fecha.isEmpty()) {
            lblEstado.setText("Faltan datos. Completa todos los campos.");
            return;
        }

        // Validación rápida de formato de fecha (no estricta)
        if (!fecha.matches("\\d{4}-\\d{2}-\\d{2}")) {
            lblEstado.setText("Formato de fecha inválido. Use YYYY-MM-DD.");
            return;
        }

        Connection con = null;
        PreparedStatement ps = null;

        try {
            // Usa tu clase Conexion existente (paquete papeleria.Conexion)
            con = conexión.conectar();
            if (con == null) {
                lblEstado.setText("No hay conexión con la base de datos.");
                return;
            }

            String sql = "INSERT INTO empleado (nombre_empleado, apellido_paterno, apellido_materno, fecha_nacimiento) VALUES (?, ?, ?, ?)";

            ps = con.prepareStatement(sql);
            ps.setString(1, nombre);
            ps.setString(2, apePat);
            ps.setString(3, apeMat);
            ps.setDate(4, java.sql.Date.valueOf(fecha)); // convierte String a Date SQL

            int filas = ps.executeUpdate();
            if (filas > 0) {
                lblEstado.setText("Empleado registrado correctamente.");
                limpiarCampos();
            } else {
                lblEstado.setText("No se pudo registrar el empleado.");
            }
        } catch (SQLException ex) {
            lblEstado.setText("Error SQL: " + ex.getMessage());
            JOptionPane.showMessageDialog(this, "Error SQL:\n" + ex.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        } catch (IllegalArgumentException ex) {
            // puede lanzar Date.valueOf si fecha inválida (p.ej. 2025-02-30)
            lblEstado.setText("Fecha inválida. Verifica el valor.");
        } finally {
            // cierres seguros
            try { if (ps != null) ps.close(); } catch (SQLException ignored) {}
            try { if (con != null) con.close(); } catch (SQLException ignored) {}
        }
    }

    private void limpiarCampos() {
        txtNombre.setText("");
        txtApePat.setText("");
        txtApeMat.setText("");
        txtFecha.setText("");
    }
    
 
public static void main(String args[]) {
    javax.swing.SwingUtilities.invokeLater(() -> {
        new RegistroEmpleado().setVisible(true);
    });
}

// Variables declaration - do not modify                     
// End of variables declaration                   

        //</editor-fold>

        /* Create and display the form */
    
    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}


