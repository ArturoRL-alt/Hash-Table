package com.views.panels.inventory;

import com.controllers.InventoryController;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class InventoryIndexPanel extends JPanel {
    private JTable table;
    private JButton btnAdd, btnEdit, btnDelete, btnSearch;
    
    public InventoryIndexPanel(ActionListener actionHandler) {
        initComponents(actionHandler);
    }
    
    private void initComponents(ActionListener actionHandler) {
        setLayout(new BorderLayout());

        InventoryController controller = new InventoryController();
        String[] headers = controller.getInventoryHeaders();
        Object[][] data = convertListToArray(controller.getInventoryData());

        table = new JTable(data, headers);
        JScrollPane scrollPane = new JScrollPane(table);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnAdd = new JButton("Añadir");
        btnEdit = new JButton("Editar");
        btnDelete = new JButton("Eliminar");
        btnSearch = new JButton("Buscar");

        btnAdd.setActionCommand("INVENTORY_ADD");
        btnEdit.setActionCommand("INVENTORY_EDIT");
        btnDelete.setActionCommand("INVENTORY_DELETE");
        btnSearch.setActionCommand("INVENTORY_SEARCH");

        btnAdd.addActionListener(actionHandler);
        btnEdit.addActionListener(actionHandler);
        btnDelete.addActionListener(actionHandler);
        btnSearch.addActionListener(actionHandler);

        buttonPanel.add(btnAdd);
        buttonPanel.add(btnEdit);
        buttonPanel.add(btnDelete);
        buttonPanel.add(btnSearch);

        add(buttonPanel, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);
    }
    
    private Object[][] convertListToArray(java.util.List<Object[]> list) {
        Object[][] array = new Object[list.size()][];
        for (int i = 0; i < list.size(); i++) {
            array[i] = list.get(i);
        }
        return array;
    }
}