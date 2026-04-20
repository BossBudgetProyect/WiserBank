package com.example.wiser_bank;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

public class PrestamosActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_prestamos);

        // Configurar Bottom Navigation (seleccionado: Préstamos)
        setupBottomNavigation(R.id.navPrestamos);

        // Resto del código...
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());
        findViewById(R.id.btnSolicitarPrestamo).setOnClickListener(v ->
                Toast.makeText(PrestamosActivity.this, "Solicitar Préstamo", Toast.LENGTH_SHORT).show()
        );
        // ... resto de listeners
    }
}