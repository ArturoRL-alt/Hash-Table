package com.views.components;

import javax.swing.*;
import java.awt.*;

public class Header extends JPanel {
    public Header(String user) {
        initComponents(user);
    }
    
    private void initComponents(String user) {
        setLayout(new BorderLayout());
        setBackground(new Color(30, 144, 255));
        setPreferredSize(new Dimension(getWidth(), 60));
        setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JLabel lblTittle = new JLabel("Proyecto Hashing");
        lblTittle.setFont(new Font("Arial", Font.BOLD, 18));
        lblTittle.setForeground(Color.WHITE);
        
        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        rightPanel.setBackground(new Color(30, 144, 255));
        
        JLabel lblUser = new JLabel("Usuario: " + user);
        lblUser.setForeground(Color.WHITE);
        
        JLabel lblSubject = new JLabel("Estructuras de Datos");
        lblSubject.setForeground(Color.WHITE);
        lblSubject.setHorizontalAlignment(SwingConstants.RIGHT);
        
        rightPanel.add(lblUser);
        rightPanel.add(Box.createHorizontalStrut(20));
        rightPanel.add(lblSubject);
        
        add(lblTittle, BorderLayout.WEST);
        add(rightPanel, BorderLayout.EAST);
    }
}