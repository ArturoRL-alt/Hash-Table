package com.views.panels.inventory;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class InventoryAddPanel extends JPanel {
    private JTextField txtName, txtType, txtQuantity;
    private JButton btnSave, btnCancel;
    
    public InventoryAddPanel(ActionListener actionHandler) {
        initComponents(actionHandler);
    }
    
    private void initComponents(ActionListener actionHandler) {
        setLayout(new GridLayout(4, 2, 10, 10));
        
        add(new JLabel("Nombre:"));
        txtName = new JTextField();
        add(txtName);
        
        add(new JLabel("Tipo:"));
        txtType = new JTextField();
        add(txtType);
        
        add(new JLabel("Cantidad:"));
        txtQuantity = new JTextField();
        add(txtQuantity);
        
        btnSave = new JButton("Guardar");
        btnCancel = new JButton("Cancelar");
        
        btnSave.setActionCommand("SAVE_INVENTORY_ADD");
        btnCancel.setActionCommand("CANCEL_INVENTORY_ADD");
        
        btnSave.addActionListener(actionHandler);
        btnCancel.addActionListener(actionHandler);
        
        add(btnSave);
        add(btnCancel);
    }
}