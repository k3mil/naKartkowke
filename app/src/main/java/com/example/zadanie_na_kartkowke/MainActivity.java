package com.example.zadanie_na_kartkowke;

import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Arrays;

public class MainActivity extends AppCompatActivity {

    private ArrayList<String> notatki;
    private ArrayAdapter<String> adapter;

    private ListView lista_notatek;
    private Button przycisk_dodaj;
    private EditText pole_notatki;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.ekran_glowny), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        lista_notatek = findViewById(R.id.lista_notatek);
        przycisk_dodaj = findViewById(R.id.przycisk_dodaj);
        pole_notatki = findViewById(R.id.pole_notatki);

        String[] start = getResources().getStringArray(R.array.notatki_startowe);
        notatki = new ArrayList<>(Arrays.asList(start));

        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, notatki);
        lista_notatek.setAdapter(adapter);

        przycisk_dodaj.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String tekst = pole_notatki.getText().toString().trim();
                if (tekst.length() == 0) return;

                notatki.add(tekst);
                adapter.notifyDataSetChanged();
                pole_notatki.setText("");
            }
        });
        lista_notatek.setOnItemClickListener(
                new AdapterView.OnItemClickListener() {
                    @Override
                    public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                        gitview.setBackgroundColor(Color.GRAY);
                        TextView textView = (TextView) view;
                        textView.setTextColor(Color.WHITE);
                        textView.setPaintFlags(Paint.STRIKE_THRU_TEXT_FLAG);
                    }
                }
        );
    }
}
