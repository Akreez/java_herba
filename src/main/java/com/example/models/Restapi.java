/*
* File: Restapi.java
* Author: Kövesdi Ákos
* Copyright: 2026, Kövesdi Ákos
* Group: Szoft II-N
* Date: 2026-01-12
* Github: https://github.com/Akreez/
* Licenc: MIT
*/
package com.example.models;

import java.util.ArrayList;

import hu.szit.resclient.ResClient;
import hu.szit.resclient.ResConvert;

public class Restapi {
    String url = "http://localhost:8000/api/herbs";

    public ArrayList<Herb> getHerbs(){
        ResClient client = new ResClient();
        String json = client.get(url);
        Result result = ResConvert.toObject(json, Result.class);
        if (result.success) {
            return result.data;
        }
        return null;
    }
}
