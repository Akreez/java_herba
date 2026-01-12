/*
* File: Herb.java
* Author: Kövesdi Ákos
* Copyright: 2026, Kövesdi Ákos
* Group: Szoft II-N
* Date: 2026-01-12
* Github: https://github.com/Akreez/
* Licenc: MIT
*/
package com.example.models;

public class Herb {
    int id;
    String name;

    public Herb() {
    }

    public Herb(String name) {
        this.name = name;
    }

    public Herb(int id, String name) {
        this.id = id;
        this.name = name;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
    
    
}
