package com.example.wiser_bank;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

public class MainActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Configurar Bottom Navigation (seleccionado: Inicio)
        setupBottomNavigation(R.id.navInicio);

        TextView tvNombreUsuario = findViewById(R.id.tvNombreUsuario);
        tvNombreUsuario.setText("Alex Rivera");

        // ========== ACCIONES RÁPIDAS ==========
        LinearLayout btnTransferencias = findViewById(R.id.btnTransferencias);
        LinearLayout btnBolsillos = findViewById(R.id.btnBolsillos);
        LinearLayout btnDocumentos = findViewById(R.id.btnDocumentos);

        btnTransferencias.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Abrir Transferencias", Toast.LENGTH_SHORT).show()
        );

        // BOLSILLOS - Abre AhorrosActivity
        btnBolsillos.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AhorrosActivity.class);
            startActivity(intent);
        });

        btnDocumentos.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Abrir Documentos", Toast.LENGTH_SHORT).show()
        );

        // ========== HEADER ==========
        Button btnToggleSaldo = findViewById(R.id.btnToggleSaldo);
        Button btnNotificaciones = findViewById(R.id.btnNotificaciones);

        btnToggleSaldo.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Ocultar/Mostrar saldo", Toast.LENGTH_SHORT).show()
        );

        btnNotificaciones.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Notificaciones", Toast.LENGTH_SHORT).show()
        );

        // ========== MIS CUENTAS ==========
        Button btnVerTodasCuentas = findViewById(R.id.btnVerTodasCuentas);
        LinearLayout cardAhorros = findViewById(R.id.cardAhorros);
        LinearLayout cardCorriente = findViewById(R.id.cardCorriente);

        btnVerTodasCuentas.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Ver todas las cuentas", Toast.LENGTH_SHORT).show()
        );

        cardAhorros.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Cuenta de Ahorros - Saldo: $4.250.000", Toast.LENGTH_SHORT).show()
        );

        cardCorriente.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Cuenta Corriente - Saldo: $1.120.500", Toast.LENGTH_SHORT).show()
        );

        // ========== ACTIVIDAD RECIENTE ==========
        Button btnVerHistorial = findViewById(R.id.btnVerHistorial);
        LinearLayout transaction1 = findViewById(R.id.transaction1);
        LinearLayout transaction2 = findViewById(R.id.transaction2);
        LinearLayout transaction3 = findViewById(R.id.transaction3);

        btnVerHistorial.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Ver historial completo", Toast.LENGTH_SHORT).show()
        );

        transaction1.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Café Local - $12.500", Toast.LENGTH_SHORT).show()
        );

        transaction2.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Depósito de Nómina + $1.500.000", Toast.LENGTH_SHORT).show()
        );

        transaction3.setOnClickListener(v ->
                Toast.makeText(MainActivity.this, "Restaurante El Portal - $85.000", Toast.LENGTH_SHORT).show()
        );
    }
}