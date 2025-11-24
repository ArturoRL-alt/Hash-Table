package com.controllers;

import java.util.ArrayList;
import java.util.List;

public class InventoryController {
    
    public List<Object[]> getInventoryData() {
        List<Object[]> data = new ArrayList<>();
        data.add(new Object[]{"001", "unacocacolabienfria", "refresco", 99});
        return data;
    }
    
    public String[] getInventoryHeaders() {
        return new String[]{"ID", "Nombre", "Tipo", "Cantidad"};
    }
}