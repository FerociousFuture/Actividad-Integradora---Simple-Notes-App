package com.example.appnotes;

import java.util.UUID;

public class Nota {
    private String id;
    private String texto;

    public Nota(String texto) {
        this.id = UUID.randomUUID().toString();
        this.texto = texto;
    }

    public String getId() {
        return id;
    }

    public String getTexto() {
        return texto;
    }
}
