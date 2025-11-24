package com.views.panels.hash;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class HashDeletePanel extends JPanel {
    private JTextField txtKey;
    private JButton btnDelete, btnCancel;
    
    public HashDeletePanel(ActionListener actionHandler) {
        initComponents(actionHandler);
    }
    
    private void initComponents(ActionListener actionHandler) {
        setLayout(new GridLayout(2, 2, 10, 10));
        
        add(new JLabel("Clave a eliminar:"));
        txtKey = new JTextField();
        add(txtKey);
        
        btnDelete = new JButton("Eliminar");
        btnCancel = new JButton("Cancelar");
        
        btnDelete.setActionCommand("CONFIRM_DELETE");
        btnCancel.setActionCommand("CANCEL_DELETE");
        
        btnDelete.addActionListener(actionHandler);
        btnCancel.addActionListener(actionHandler);
        
        add(btnDelete);
        add(btnCancel);
    }
}