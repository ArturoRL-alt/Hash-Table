package com.views.panels.hash;

import com.controllers.HashController;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionListener;

public class HashIndexPanel extends JPanel {
    private JTable table;
    private JButton btnDelete, btnSearch;
    
    public HashIndexPanel(ActionListener actionHandler) {
        initComponents(actionHandler);
    }
    
    private void initComponents(ActionListener actionHandler) {
        setLayout(new BorderLayout());

        HashController controller = new HashController();
        String[] headers = controller.getHashTableHeaders();
        Object[][] data = convertListToArray(controller.getHashTableData());

        table = new JTable(data, headers);
        JScrollPane scrollPane = new JScrollPane(table);

        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        btnDelete = new JButton("Eliminar");
        btnSearch = new JButton("Buscar");

        btnDelete.setActionCommand("HASH_DELETE");
        btnSearch.setActionCommand("HASH_SEARCH");

        btnDelete.addActionListener(actionHandler);
        btnSearch.addActionListener(actionHandler);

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