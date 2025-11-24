package com.views.panels.hash;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class HashSearchPanel extends JPanel {
    private JTextField txtSearch;
    private JButton btnSearch, btnCancel;
    
    public HashSearchPanel(ActionListener actionHandler) {
        initComponents(actionHandler);
    }
    
    private void initComponents(ActionListener actionHandler) {
        setLayout(new GridLayout(2, 2, 10, 10));
        
        add(new JLabel("Buscar clave:"));
        txtSearch = new JTextField();
        add(txtSearch);
        
        btnSearch = new JButton("Buscar");
        btnCancel = new JButton("Cancelar");
        
        btnSearch.setActionCommand("SEARCH");
        btnCancel.setActionCommand("CANCEL_SEARCH");
        
        btnSearch.addActionListener(actionHandler);
        btnCancel.addActionListener(actionHandler);
        
        add(btnSearch);
        add(btnCancel);
    }
}