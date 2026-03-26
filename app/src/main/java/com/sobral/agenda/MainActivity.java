package com.sobral.agenda;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Button btnCadastrar, btnConsultar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnCadastrar = findViewById(R.id.btnCadastrar);
        btnConsultar = findViewById(R.id.btnConsultar);

        // Ir para tela de cadastro
        btnCadastrar.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, CadastrarActivity.class);
            startActivity(intent);
        });

        // Ir para tela de consulta
        btnConsultar.setOnClickListener(view -> {
            Intent intent = new Intent(MainActivity.this, ConsultaActivity.class);
            startActivity(intent);
        });
    }
}