package com.views.panels.inventory;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class InventorySearchPanel extends JPanel {
    private JTextField txtName;
    private JButton btnSearch, btnCancel;
    
    public InventorySearchPanel(ActionListener actionHandler) {
        initComponents(actionHandler);
    }
    
    private void initComponents(ActionListener actionHandler) {
        setLayout(new GridLayout(2, 2, 10, 10));
        
        add(new JLabel("Inserte el nombre del producto a buscar:"));
        txtName = new JTextField();
        add(txtName);
        
        btnSearch = new JButton("Buscar");
        btnCancel = new JButton("Cancelar");
        
        btnSearch.setActionCommand("INVENTORY_SEARCH");
        btnCancel.setActionCommand("CANCEL_INVENTORY_SEARCH");
        
        btnSearch.addActionListener(actionHandler);
        btnCancel.addActionListener(actionHandler);
        
        add(btnSearch);
        add(btnCancel);
    }
}