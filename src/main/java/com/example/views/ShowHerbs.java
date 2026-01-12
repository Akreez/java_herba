/*
* File: ShowHerbs.java
* Author: Kövesdi Ákos
* Copyright: 2026, Kövesdi Ákos
* Group: Szoft II-N
* Date: 2026-01-12
* Github: https://github.com/Akreez/
* Licenc: MIT
*/
package com.example.views;

import java.util.ArrayList;

import com.example.models.Herb;

public class ShowHerbs {
    public static void showHerbs(ArrayList<Herb> herbList) {
        for (Herb herb : herbList) {
            System.out.printf(
                "%d %s\n",
                herb.getId(),
                herb.getName()
            );
        }
    }
}
