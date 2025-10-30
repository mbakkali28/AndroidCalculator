package com.example.androidcalculator;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private TextView resultado;
    private TextView view;

    private String operacion_completa;
    private float total;

    private TextView modoDisplay;
    private boolean enModoGrados = true;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        resultado = findViewById(R.id.result);
        view = findViewById(R.id.operacion);
        modoDisplay = findViewById(R.id.degrad_textview);
        modoDisplay.setText("DEG");

        operacion_completa = "";
        total = 0;
        resultado.setText("");
        view.setText("");

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
    public void onEquals(View v)
    {
        String[] partes = operacion_completa.split(" ");

        if(partes.length < 3 || partes.length % 2 == 0) {
            resultado.setText("Error");
            return;
        }

        total = Float.parseFloat(partes[0]);

        for(int i = 1; i < partes.length; i += 2) {

            String operador = partes[i];
            float num2 = Float.parseFloat(partes[i + 1]);

            switch (operador) {
                case "+":
                    total += num2;
                    break;
                case "-":
                    total -= num2;
                    break;
                case "*":
                    total *= num2;
                    break;
                case "/":
                    if (num2 != 0) {
                        total /= num2;
                    } else {
                        resultado.setText("Error");
                        return;
                    }
                    break;
            }

        }

        resultado.setText(String.valueOf(total));

        view.setText(operacion_completa);
        operacion_completa = "";
    }
    public void onClear(View v)
    {
        operacion_completa = "";
        total = 0;
        view.setText("");
        resultado.setText("");
    }
    public void onAdd(View v)
    {
        operacion_completa += " + ";
        view.setText(operacion_completa);
    }
    public void onSubstract(View v)
    {
        operacion_completa += " - ";
        view.setText(operacion_completa);
    }
    public void onMultiply(View v)
    {
        operacion_completa += " * ";
        view.setText(operacion_completa);
    }
    public void onDivision(View v)
    {
        operacion_completa += " / ";
        view.setText(operacion_completa);
    }
    public void onSin(View v)
    {
        if (operacion_completa.isEmpty()) {
            resultado.setText("Error");
            return;
        }

        try {
            double numero = Double.parseDouble(operacion_completa);
            double angulo = numero;

            if (enModoGrados) {
                angulo = Math.toRadians(numero);
            }

            double res = Math.sin(angulo);

            resultado.setText(String.valueOf(res));
            operacion_completa = String.valueOf(res);
            view.setText("sin(" + numero + ")");

        } catch (NumberFormatException e) {
            resultado.setText("Error de sintaxis");
        }

    }
    public void onCos(View v)
    {
        if (operacion_completa.isEmpty()) {
            resultado.setText("Error");
            return;
        }

        try {
            double numero = Double.parseDouble(operacion_completa);
            double angulo = numero;

            if (enModoGrados) {
                angulo = Math.toRadians(numero);
            }

            double res = Math.cos(angulo);

            resultado.setText(String.valueOf(res));
            operacion_completa = String.valueOf(res);
            view.setText("cos(" + numero + ")");

        } catch (NumberFormatException e) {
            resultado.setText("Error de sintaxis");
        }

    }
    public void onTan(View v)
    {
        if (operacion_completa.isEmpty()) {
            resultado.setText("Error");
            return;
        }

        try {
            double numero = Double.parseDouble(operacion_completa);
            double angulo = numero;

            if (enModoGrados) {
                angulo = Math.toRadians(numero);
            }

            double res = Math.tan(angulo);

            resultado.setText(String.valueOf(res));
            operacion_completa = String.valueOf(res);
            view.setText("tan(" + numero + ")");

        } catch (NumberFormatException e) {
            resultado.setText("Error de sintaxis");
        }

    }
    public void onComma(View v)
    {
        operacion_completa += ".";
        view.setText(operacion_completa);
    }
    public void onNumberClick(View v) {

        android.widget.Button button = (android.widget.Button) v;

        String digito = button.getText().toString();

        operacion_completa += digito;

        view.setText(operacion_completa);
    }
    public void onDEGRAD(View v) {
        if (enModoGrados) {
            modoDisplay.setText("RAD");
            enModoGrados = false;
        } else {
            modoDisplay.setText("DEG");
            enModoGrados = true;
        }
    }
}
