package com.example.examendivisas;


import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etPesos, etDolares, etEuros, etLibras;
    private Button btnConvertir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Vincular componentes con el XML
        etPesos = findViewById(R.id.etPesos);
        etDolares = findViewById(R.id.etDolares);
        etEuros = findViewById(R.id.etEuros);
        etLibras = findViewById(R.id.etLibras);
        btnConvertir = findViewById(R.id.btnConvertir);

        btnConvertir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                convertirMonedas();
            }
        });
    }

    private void convertirMonedas() {
        String valorIngresado = etPesos.getText().toString();

        if (!valorIngresado.isEmpty()) {
            double pesos = Double.parseDouble(valorIngresado);

            // Tipos de cambio (ajustar según sea necesario)
            double tasaDolar = 17.90;
            double tasaEuro = 20.56;
            double tasaLibra = 23.83;

            // Cálculos
            double dolares = pesos / tasaDolar;
            double euros = pesos / tasaEuro;
            double libras = pesos / tasaLibra;

            // Mostrar resultados con 2 decimales
            etDolares.setText(String.format("%.2f", dolares));
            etEuros.setText(String.format("%.2f", euros));
            etLibras.setText(String.format("%.2f", libras));

        } else {
            Toast.makeText(this, "Ingresa una cantidad en pesos", Toast.LENGTH_SHORT).show();
        }
    }
}