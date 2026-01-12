/*
* File: MainController.java
* Author: Kövesdi Ákos
* Copyright: 2026, Kövesdi Ákos
* Group: Szoft II-N
* Date: 2026-01-12
* Github: https://github.com/Akreez/
* Licenc: MIT
*/
package com.example.controllers;

import java.util.ArrayList;

import com.example.models.Herb;
import com.example.models.Restapi;
import com.example.views.ShowHerbs;

public class MainController {
    public static void startProgram(){
        ArrayList<Herb> herbList = new Restapi().getHerbs();
        ShowHerbs.showHerbs(herbList);
    }
}
