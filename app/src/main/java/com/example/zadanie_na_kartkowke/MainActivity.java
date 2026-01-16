package com.example.zadanie_na_kartkowke;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ArrayList<String> lista;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        ListView lvNotes = findViewById(R.id.lvNotes);
        EditText etNew = findViewById(R.id.etNew);
        Button btnAdd = findViewById(R.id.btnAdd);

        lista = new ArrayList<>();
        lista.add("Zakupy: chleb, masło, ser");
        lista.add("Do zrobienia: obiad, umyć podłogi");
        lista.add("Weekend: kino, spacer z psem");

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, lista);
        lvNotes.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> {
            String tekst = etNew.getText().toString().trim();
            if (tekst.length() == 0) return;

            lista.add(tekst);
            adapter.notifyDataSetChanged();
            etNew.setText("");
        });
    }
}
