package com.ifsc.app;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText editPeso, editAltura;
    Button buttonCalcular;
    TextView textResultado, textClassificacao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        editPeso = findViewById(R.id.editPeso);
        editAltura = findViewById(R.id.editAltura);
        buttonCalcular = findViewById(R.id.buttonCalcular);
        textResultado = findViewById(R.id.textResultado);
        textClassificacao = findViewById(R.id.textClassificacao);

        buttonCalcular.setOnClickListener(v -> calcularIMC());
    }

    private void calcularIMC() {
        String pesoStr = editPeso.getText().toString().replace(",", ".");
        String alturaStr = editAltura.getText().toString().replace(",", ".");

        if (pesoStr.isEmpty() || alturaStr.isEmpty()) {
            textResultado.setText("Preencha todos os campos!");
            textClassificacao.setText("");
            return;
        }

        double peso = Double.parseDouble(pesoStr);
        double altura = Double.parseDouble(alturaStr);

        double imc = peso / (altura * altura);

        textResultado.setText(String.format("IMC: %.2f", imc));
        textClassificacao.setText(classificarIMC(imc));
    }
    private String classificarIMC(double imc) {
        if (imc < 18.5) {
            return "Abaixo do peso";
        } else if (imc < 24.9) {
            return "Peso normal";
        } else if (imc < 29.9) {
            return "Sobrepeso";
        } else if (imc < 34.9) {
            return "Obesidade grau I";
        } else if (imc < 39.9) {
            return "Obesidade grau II";
        } else {
            return "Obesidade grau III SEU GORDO";
        }
    }
}