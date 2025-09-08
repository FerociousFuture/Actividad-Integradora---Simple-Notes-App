package com.example.appnotes;

import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.List;

public class NotesViewModel extends ViewModel {
    private final List<Nota> notas = new ArrayList<>();

    public void agregarNota(Nota nota) {
        notas.add(nota);
    }

    public void limpiarNotas() {
        notas.clear();
    }

    public List<Nota> getNotas() {
        return notas;
    }

    public int getContador() {
        return notas.size();
    }
}
