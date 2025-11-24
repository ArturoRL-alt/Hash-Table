package com.controllers;

import java.util.ArrayList;
import java.util.List;

public class HashController {
    
    public List<Object[]> getHashTableData() {
        List<Object[]> data = new ArrayList<>();
        data.add(new Object[]{"001", "clavepara1", "Ocupado"});
        return data;
    }
    
    public String[] getHashTableHeaders() {
        return new String[]{"Indice", "Clave", "Estado"};
    }
}