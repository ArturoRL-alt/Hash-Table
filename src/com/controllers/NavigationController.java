package com.controllers;

import com.views.panels.hash.HashIndexPanel;
import com.views.panels.hash.HashDeletePanel;
import com.views.panels.hash.HashSearchPanel;
import com.views.panels.inventory.InventoryIndexPanel;
import com.views.panels.inventory.InventoryAddPanel;
import com.views.panels.inventory.InventoryEditPanel;
import com.views.panels.inventory.InventoryDeletePanel;
import com.views.panels.inventory.InventorySearchPanel;
import com.views.panels.home.HomePanel;
import java.util.function.Consumer;

public class NavigationController {
    private HomePanel homePanel;
    private InventoryIndexPanel inventoryPanel;
    private HashIndexPanel hashPanel;
    private HashDeletePanel hashDeletePanel;
    private HashSearchPanel hashSearchPanel;
    private InventoryAddPanel inventoryAddPanel;
    private InventoryEditPanel inventoryEditPanel;
    private InventoryDeletePanel inventoryDeletePanel;
    private InventorySearchPanel inventorySearchPanel;
    private Consumer<String> panelSwitcher;
    
    public NavigationController(String usuario, Consumer<String> panelSwitcher) {
        this.panelSwitcher = panelSwitcher;
        this.homePanel = new HomePanel(usuario);
        this.inventoryPanel = new InventoryIndexPanel(this::handleInventoryAction);
        this.hashPanel = new HashIndexPanel(this::handleHashAction);
        this.hashDeletePanel = new HashDeletePanel(this::handleHashFormAction);
        this.hashSearchPanel = new HashSearchPanel(this::handleHashFormAction);
        this.inventoryAddPanel = new InventoryAddPanel(this::handleInventoryFormAction);
        this.inventoryEditPanel = new InventoryEditPanel(this::handleInventoryFormAction);
        this.inventoryDeletePanel = new InventoryDeletePanel(this::handleInventoryFormAction);
        this.inventorySearchPanel = new InventorySearchPanel(this::handleInventoryFormAction);
    }
    
    public HomePanel getHomePanel() { 
        return homePanel; 
    }
    
    public InventoryIndexPanel getInventoryPanel() { 
        return inventoryPanel; 
    }
    
    public HashIndexPanel getHashPanel() { 
        return hashPanel; 
    }
    
    public HashDeletePanel getHashDeletePanel() { 
        return hashDeletePanel; 
    }
    
    public HashSearchPanel getHashSearchPanel() { 
        return hashSearchPanel; 
    }
    
    public InventoryAddPanel getInventoryAddPanel() { 
        return inventoryAddPanel; 
    }
    
    public InventoryEditPanel getInventoryEditPanel() { 
        return inventoryEditPanel; 
    }
    
    public InventoryDeletePanel getInventoryDeletePanel() { 
        return inventoryDeletePanel; 
    }
    
    public InventorySearchPanel getInventorySearchPanel() { 
        return inventorySearchPanel; 
    }
    
    private void handleHashAction(java.awt.event.ActionEvent e) {
        String command = e.getActionCommand();
        
        switch (command) {
            case "HASH_DELETE":
                panelSwitcher.accept("HASH_DELETE");
                break;
            case "HASH_SEARCH":
                panelSwitcher.accept("HASH_SEARCH");
                break;
        }
    }
    
    private void handleInventoryAction(java.awt.event.ActionEvent e) {
        String command = e.getActionCommand();
        
        switch (command) {
            case "INVENTORY_ADD":
                panelSwitcher.accept("INVENTORY_ADD");
                break;
            case "INVENTORY_EDIT":
                panelSwitcher.accept("INVENTORY_EDIT");
                break;
            case "INVENTORY_DELETE":
                panelSwitcher.accept("INVENTORY_DELETE");
                break;
            case "INVENTORY_SEARCH":
                panelSwitcher.accept("INVENTORY_SEARCH");
                break;
        }
    }
    
    private void handleHashFormAction(java.awt.event.ActionEvent e) {
        String command = e.getActionCommand();
        
        switch (command) {
            case "CANCEL_DELETE":
            case "CANCEL_SEARCH":
            case "CONFIRM_DELETE":
                panelSwitcher.accept("HASH");
                break;
            case "SEARCH":
                // muestra resultados, ya te di una idea
                break;
        }
    }
    
    private void handleInventoryFormAction(java.awt.event.ActionEvent e) {
        String command = e.getActionCommand();
        
        switch (command) {
            case "SAVE_INVENTORY_ADD":
            case "CANCEL_INVENTORY_ADD":
            case "CANCEL_INVENTORY_EDIT":
            case "CANCEL_INVENTORY_DELETE":
            case "CANCEL_INVENTORY_SEARCH":
            case "SAVE_INVENTORY_EDIT":
            case "CONFIRM_INVENTORY_DELETE":
                panelSwitcher.accept("INVENTORY");
                break;
            case "INVENTORY_SEARCH":
                // muestra resultados
                break;
        }
    }
}