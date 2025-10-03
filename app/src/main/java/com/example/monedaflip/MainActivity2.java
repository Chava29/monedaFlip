package com.example.monedaflip;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity2 extends AppCompatActivity {
    ImageView imagenMoneda;
    TextView textoResultado;
    Button botonRegresar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main2);

        imagenMoneda = findViewById(R.id.imagenMoneda);
        textoResultado = findViewById(R.id.textoResultado);
        botonRegresar = findViewById(R.id.regresar);

        int resultado = getIntent().getIntExtra("resultado", -1);
        String eleccion = getIntent().getStringExtra("eleccion");

        if (resultado == 0) {
            // Ganaste
            textoResultado.setText("¡Ganaste!");
            if (eleccion.equals("aguila")) {
                imagenMoneda.setImageResource(R.drawable.aguila);
            } else {
                imagenMoneda.setImageResource(R.drawable.sol);
            }
        } else {
            // Perdiste
            textoResultado.setText("Perdiste...");
            if (eleccion.equals("aguila")) {
                imagenMoneda.setImageResource(R.drawable.sol);
            } else {
                imagenMoneda.setImageResource(R.drawable.aguila);
            }
        }

        botonRegresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}
