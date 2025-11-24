package com.views;

import javax.swing.*;
import java.awt.*;

import com.views.MainView;

public class Login extends JFrame {
    private final JTextField txtUsuario = new JTextField(15);
    private final JPasswordField txtContrasena = new JPasswordField(15);
    
    public Login() {
        setTitle("Login Tablas Hash");
        setLayout(new GridLayout(3, 2, 5, 5));
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        add(new JLabel("Usuario:"));
        add(txtUsuario);
        add(new JLabel("Contraseña:"));
        add(txtContrasena);
        
        JButton btnLogin = new JButton("Entrar");
        add(new JLabel());
        add(btnLogin);
        
        btnLogin.addActionListener(e -> validarLogin());
        
        pack();
        setLocationRelativeTo(null);
        setResizable(false);
    }
    
private void validarLogin() {
    String user = txtUsuario.getText().trim();
    String password = new String(txtContrasena.getPassword());
    
    if ((user.equals("Arturo") && password.equals("1234")) ||
        (user.equals("Daniel") && password.equals("5678"))) {
        
        dispose();
        new MainView(user).setVisible(true);
        
        } else {
            JOptionPane.showMessageDialog(this, "Credenciales incorrectas", "Error", JOptionPane.ERROR_MESSAGE);
            txtContrasena.setText("");
        }
    }
}