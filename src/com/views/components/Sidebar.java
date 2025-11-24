package com.views.components;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class Sidebar extends JPanel {
    private JButton activeButton;
    private Map<String, JButton> buttons;
    
    public Sidebar(ActionListener listener) {
        this.buttons = new HashMap<>();
        initComponents(listener);
    }
    
    private void initComponents(ActionListener listener) {
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        setBackground(new Color(50, 50, 50));
        setPreferredSize(new Dimension(200, getHeight()));

        add(Box.createRigidArea(new Dimension(0, 30)));
        
        addButton("🏠 Inicio", "HOME", listener);
        addButton("📦 Inventario", "INVENTORY", listener);
        addButton("🔍 Tabla Hash", "HASH", listener);
        
        add(Box.createVerticalGlue());
        addButton("🚪 Salir", "LOGOUT", listener);
    }
    
    private void addButton(String text, String command, ActionListener listener) {
        JButton button = new JButton(text);
        button.setAlignmentX(Component.CENTER_ALIGNMENT);
        button.setMaximumSize(new Dimension(180, 40));
        button.setBackground(new Color(70, 70, 70));
        button.setForeground(Color.WHITE);
        button.setFocusPainted(false);
        button.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        button.setActionCommand(command);
        button.addActionListener(listener);
        
        buttons.put(command, button);
        
        button.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseEntered(java.awt.event.MouseEvent evt) {
                if (button != activeButton) {
                    button.setBackground(new Color(90, 90, 90));
                }
            }
            public void mouseExited(java.awt.event.MouseEvent evt) {
                if (button != activeButton) {
                    button.setBackground(new Color(70, 70, 70));
                }
            }
        });
        
        add(button);
        add(Box.createRigidArea(new Dimension(0, 10)));
    }
    
    public void setActiveButton(String command) {
        for (JButton button : buttons.values()) {
            button.setBackground(new Color(70, 70, 70));
        }
        
        JButton selectedButton = buttons.get(command);
        if (selectedButton != null) {
            selectedButton.setBackground(new Color(30, 144, 255));
            activeButton = selectedButton;
        }
    }
}