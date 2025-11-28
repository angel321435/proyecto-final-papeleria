package papeleria;

import javax.swing.*;

public class interfaz extends javax.swing.JFrame {

    private static final java.util.logging.Logger logger =
            java.util.logging.Logger.getLogger(interfaz.class.getName());

    // COMPONENTES DE LOGIN
    private JLabel lblUsuario;
    private JTextField txtUsuario;
    private JLabel lblPass;
    private JPasswordField txtPass;
    private JButton btnEntrar;
    private JLabel lblMensaje;

    public interfaz() {
        initComponents();   // Se deja
        construirUI();      // Aquí creamos nuestra interfaz real
        setLocationRelativeTo(null);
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

        setTitle("Login Papelería");
        setLayout(null);
        setSize(350, 250);

        lblUsuario = new JLabel("Usuario:");
        lblUsuario.setBounds(30, 30, 100, 25);
        add(lblUsuario);

        txtUsuario = new JTextField();
        txtUsuario.setBounds(120, 30, 150, 25);
        add(txtUsuario);

        lblPass = new JLabel("Contraseña:");
        lblPass.setBounds(30, 70, 100, 25);
        add(lblPass);

        txtPass = new JPasswordField();
        txtPass.setBounds(120, 70, 150, 25);
        add(txtPass);

        btnEntrar = new JButton("Entrar");
        btnEntrar.setBounds(120, 110, 120, 30);
        btnEntrar.addActionListener(e -> validarLogin());
        add(btnEntrar);

        lblMensaje = new JLabel("");
        lblMensaje.setBounds(30, 160, 300, 25);
        add(lblMensaje);
    }

    // --------------------------------------------
    //            VALIDACIÓN LOGIN
    // --------------------------------------------
    private void validarLogin() {

        String user = txtUsuario.getText();
        String pass = String.valueOf(txtPass.getPassword());

        if (user.equals("angel") && pass.equals("1234")) {
            lblMensaje.setText("Acceso correcto.");
            abrirVentanaBD();
        } else {
            lblMensaje.setText("Usuario o contraseña incorrectos.");
        }
    }

    // --------------------------------------------
    //            VENTANA 2: CONEXIÓN BD
    // --------------------------------------------
private void abrirVentanaBD() {

    JFrame ventanaBD = new JFrame("Base de Datos");
    ventanaBD.setLayout(null);
    ventanaBD.setSize(350, 250);
    ventanaBD.setLocationRelativeTo(null);

    JLabel lbl = new JLabel("Conectar con la base de datos");
    lbl.setBounds(80, 40, 250, 30);
    ventanaBD.add(lbl);

    JButton btnConectar = new JButton("Conectar");
    btnConectar.setBounds(110, 100, 120, 30);
    ventanaBD.add(btnConectar);

    JLabel lblEstado = new JLabel("");
    lblEstado.setBounds(100, 150, 200, 30);
    ventanaBD.add(lblEstado);

    // --------------------------------------
    //     AQUÍ VA EL CÓDIGO DE CONEXIÓN
    // --------------------------------------
    btnConectar.addActionListener(e -> {

        java.sql.Connection con = conexión.conectar();

        if (con != null) {
            lblEstado.setText("Conexión exitosa a MySQL.");
        } else {
            lblEstado.setText("Error al conectar con la BD.");
        }

    });

    ventanaBD.setVisible(true);
    this.dispose(); 
}



    // --------------------------------------------
    // MAIN
    // --------------------------------------------
    public static void main(String args[]) {

        /* Look & Feel se queda igual */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (Exception ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }

        java.awt.EventQueue.invokeLater(() -> new interfaz().setVisible(true));
    }

    
    

    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
