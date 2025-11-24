package com.views.panels.home;

import javax.swing.*;
import java.awt.*;

public class HomePanel extends JPanel {
    private final String user;
    
    public HomePanel(String user) {
        this.user = user;
        initComponents();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());
        setBackground(Color.WHITE);
        
        JPanel welcomePanel = new JPanel(new GridBagLayout());
        welcomePanel.setBackground(Color.WHITE);
        
        JLabel lblWelcome = new JLabel(
            "<html><center>"
            + "<h1 style='color: #1E90FF; margin-bottom: 20px;'>Bienvenido, " + user + "!</h1>"
            + "<h3 style='color: #666; margin-bottom: 30px;'>Sistema de Gestión de Tablas Hash</h3>"
            + "<p style='color: #888; max-width: 600px;'>"
            + "De lo que va aqui yo me ocupo, "
            + "no te preocupes."
            + "</p>"
            + "</center></html>"
        );
        
        welcomePanel.add(lblWelcome);
        add(welcomePanel, BorderLayout.CENTER);
    }
}