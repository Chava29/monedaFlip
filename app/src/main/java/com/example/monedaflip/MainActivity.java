package com.example.monedaflip;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity implements AdapterView.OnItemClickListener {
    ListView listita;
    ArrayList<String> retornadito = new ArrayList<>();
    Basurita opciones;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        opciones = new Basurita();
        retornadito = opciones.regreso();
        listita = findViewById(R.id.lista);
        listita.setOnItemClickListener(this);
        ArrayAdapter<String> adaptadito = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item , retornadito);
        listita.setAdapter(adaptadito);

    }

    @Override
    public void onItemClick(AdapterView<?> parent, View view, int position, long id) {

        Random random = new Random();
        int randomNumber = random.nextInt(2);

        Intent intent = new Intent(this, MainActivity2.class);

        intent.putExtra("resultado", randomNumber);

        intent.putExtra("eleccion", parent.getItemAtPosition(position).toString());
        startActivity(intent);
    }
}