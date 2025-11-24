package com.views.panels.inventory;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class InventoryDeletePanel extends JPanel {
    private JTextField txtName;
    private JButton btnDelete, btnCancel;
    
    public InventoryDeletePanel(ActionListener actionHandler) {
        initComponents(actionHandler);
    }
    
    private void initComponents(ActionListener actionHandler) {
        setLayout(new GridLayout(2, 2, 10, 10));
        
        add(new JLabel("Inserte el nombre del producto a eliminar:"));
        txtName = new JTextField();
        add(txtName);
        
        btnDelete = new JButton("Eliminar");
        btnCancel = new JButton("Cancelar");
        
        btnDelete.setActionCommand("CONFIRM_INVENTORY_DELETE");
        btnCancel.setActionCommand("CANCEL_INVENTORY_DELETE");
        
        btnDelete.addActionListener(actionHandler);
        btnCancel.addActionListener(actionHandler);
        
        add(btnDelete);
        add(btnCancel);
    }
}