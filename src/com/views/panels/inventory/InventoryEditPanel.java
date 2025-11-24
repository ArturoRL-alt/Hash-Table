package com.views.panels.inventory;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class InventoryEditPanel extends JPanel {
    private JTextField txtId, txtName, txtType, txtQuantity;
    private JButton btnUpdate, btnCancel;
    
    public InventoryEditPanel(ActionListener actionHandler) {
        initComponents(actionHandler);
    }
    
    private void initComponents(ActionListener actionHandler) {
        setLayout(new GridLayout(5, 2, 10, 10));
        
        add(new JLabel("ID:"));
        txtId = new JTextField();
        txtId.setEditable(false);
        add(txtId);
        
        add(new JLabel("Producto:"));
        txtName = new JTextField();
        add(txtName);
        
        add(new JLabel("Cantidad:"));
        txtType = new JTextField();
        add(txtType);
        
        add(new JLabel("Precio:"));
        txtQuantity = new JTextField();
        add(txtQuantity);
        
        btnUpdate = new JButton("Actualizar");
        btnCancel = new JButton("Cancelar");
        
        btnUpdate.setActionCommand("SAVE_INVENTORY_EDIT");
        btnCancel.setActionCommand("CANCEL_INVENTORY_EDIT");
        
        btnUpdate.addActionListener(actionHandler);
        btnCancel.addActionListener(actionHandler);
        
        add(btnUpdate);
        add(btnCancel);
    }
}