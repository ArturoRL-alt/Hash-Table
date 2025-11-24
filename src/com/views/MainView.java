package com.views;

import com.views.components.Sidebar;
import com.views.components.Header;
import com.controllers.NavigationController;

import javax.swing.*;
import java.awt.*;
import java.util.function.Consumer;

public class MainView extends JFrame {
    private Sidebar sidebar;
    private Header header;
    private JPanel contentPanel;
    private CardLayout cardLayout;
    private NavigationController navigationController;
    private String usuario;
    
    public MainView(String usuario) {
        this.usuario = usuario;
        this.navigationController = new NavigationController(usuario, this::showPanel);
        initComponents();
        setupFrame();
    }
    
    private void initComponents() {
        setLayout(new BorderLayout());

        sidebar = new Sidebar(this::handleNavigation);
        header = new Header(usuario);
        cardLayout = new CardLayout();
        contentPanel = new JPanel(cardLayout);
   
        setupPanels();
        
        add(header, BorderLayout.NORTH);
        add(sidebar, BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);
        
        cardLayout.show(contentPanel, "HOME");
    }
    
    private void setupPanels() {
        contentPanel.add(navigationController.getHomePanel(), "HOME");
        contentPanel.add(navigationController.getInventoryPanel(), "INVENTORY");
        contentPanel.add(navigationController.getHashPanel(), "HASH");
        contentPanel.add(navigationController.getHashDeletePanel(), "HASH_DELETE");
        contentPanel.add(navigationController.getHashSearchPanel(), "HASH_SEARCH");
        contentPanel.add(navigationController.getInventoryAddPanel(), "INVENTORY_ADD");
        contentPanel.add(navigationController.getInventoryEditPanel(), "INVENTORY_EDIT");
        contentPanel.add(navigationController.getInventoryDeletePanel(), "INVENTORY_DELETE");
        contentPanel.add(navigationController.getInventorySearchPanel(), "INVENTORY_SEARCH");
    }
    
    private void showPanel(String panelName) {
        cardLayout.show(contentPanel, panelName);
    }
    
    private void handleNavigation(java.awt.event.ActionEvent e) {
        String command = e.getActionCommand();
        
        switch (command) {
            case "HOME":
                showPanel("HOME");
                break;
            case "INVENTORY":
                showPanel("INVENTORY");
                break;
            case "HASH":
                showPanel("HASH");
                break;
            case "LOGOUT":
                logout();
                break;
            default:
                System.out.println("Unhandled command: " + command);
        }
        
        sidebar.setActiveButton(command);
    }
    
    private void setupFrame() {
        setTitle("Hash Table System - " + usuario);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1200, 800);
        setLocationRelativeTo(null);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
    }
    
    private void logout() {
        int confirm = JOptionPane.showConfirmDialog(
            this, "¿Está seguro de que desea salir?", 
            "Logout", JOptionPane.YES_NO_OPTION
        );
        
        if (confirm == JOptionPane.YES_OPTION) {
            dispose();
            new Login().setVisible(true);
        }
    }
}