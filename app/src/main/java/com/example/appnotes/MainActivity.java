package com.example.appnotes;

import android.content.SharedPreferences;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import com.example.appnotes.databinding.ActivityMainBinding;
import java.util.StringJoiner;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private NotesViewModel notesViewModel;
    private SharedPreferences prefs;
    private static final String PREFS_NAME = "notas_prefs";
    private static final String KEY_NOTAS = "notas_guardadas";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        notesViewModel = new ViewModelProvider(this).get(NotesViewModel.class);
        prefs = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        cargarNotas();

        binding.saveNoteButton.setOnClickListener(v -> {
            String texto = binding.noteEditText.getText().toString().trim();
            if (!texto.isEmpty()) {
                notesViewModel.agregarNota(new Nota(texto));
                binding.noteEditText.setText("");
                actualizarUI();
            }
        });

        binding.clearNotesButton.setOnClickListener(v -> {
            notesViewModel.limpiarNotas();
            actualizarUI();
        });

        actualizarUI();
    }

    @Override
    protected void onPause() {
        super.onPause();
        guardarNotas();
    }

    private void actualizarUI() {
        binding.notesCounterTextView.setText("Notas: " + notesViewModel.getContador());

        StringBuilder builder = new StringBuilder();
        for (Nota n : notesViewModel.getNotas()) {
            builder.append("• ").append(n.getTexto()).append("\n");
        }
        binding.notesListTextView.setText(builder.toString());
    }

    private void guardarNotas() {
        StringJoiner joiner = new StringJoiner(";;");
        for (Nota n : notesViewModel.getNotas()) {
            joiner.add(n.getId() + "::" + n.getTexto());
        }
        prefs.edit().putString(KEY_NOTAS, joiner.toString()).apply();
    }

    private void cargarNotas() {
        String notasGuardadas = prefs.getString(KEY_NOTAS, "");
        if (!notasGuardadas.isEmpty()) {
            String[] partes = notasGuardadas.split(";;");
            for (String parte : partes) {
                String[] datos = parte.split("::", 2);
                if (datos.length == 2) {
                    notesViewModel.agregarNota(new Nota(datos[1]));
                }
            }
        }
    }
}
