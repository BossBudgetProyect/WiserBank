package com.example.wiser_bank;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.content.ContextCompat;

public class TarjetasActivity extends BaseActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tarjetas);

        // Configurar Bottom Navigation (seleccionado: Tarjetas)
        setupBottomNavigation(R.id.navTarjetas);

        // Botón de retroceso
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Botón de menú
        findViewById(R.id.btnMenu).setOnClickListener(v ->
                Toast.makeText(TarjetasActivity.this, "Menú", Toast.LENGTH_SHORT).show()
        );

        // Tabs
        TextView tabDebito = findViewById(R.id.tabDebito);
        TextView tabCredito = findViewById(R.id.tabCredito);
        TextView tvTipoTarjeta = findViewById(R.id.tvTipoTarjeta);
        TextView tvCupoDisponible = findViewById(R.id.tvCupoDisponible);
        TextView tvVence = findViewById(R.id.tvVence);
        LinearLayout cardTarjeta = findViewById(R.id.cardTarjeta);

        // Acciones
        LinearLayout btnEstadoCuenta = findViewById(R.id.btnEstadoCuenta);
        LinearLayout btnBloquear = findViewById(R.id.btnBloquear);
        LinearLayout btnAjustarLimites = findViewById(R.id.btnAjustarLimites);
        LinearLayout btnAccion4 = findViewById(R.id.btnAccion4);
        TextView ivAccion4 = findViewById(R.id.ivAccion4);
        TextView tvAccion4 = findViewById(R.id.tvAccion4);

        // Configurar acciones comunes
        btnEstadoCuenta.setOnClickListener(v ->
                Toast.makeText(TarjetasActivity.this, "Estado de Cuenta", Toast.LENGTH_SHORT).show()
        );

        btnBloquear.setOnClickListener(v ->
                Toast.makeText(TarjetasActivity.this, "Bloquear Tarjeta", Toast.LENGTH_SHORT).show()
        );

        btnAjustarLimites.setOnClickListener(v ->
                Toast.makeText(TarjetasActivity.this, "Ajustar Límites", Toast.LENGTH_SHORT).show()
        );

        // Tab Débito
        tabDebito.setOnClickListener(v -> {
            tabDebito.setBackgroundResource(R.drawable.bg_tab_selected);
            tabDebito.setTextColor(ContextCompat.getColor(TarjetasActivity.this, R.color.primary));
            tabCredito.setBackgroundResource(R.drawable.bg_tab_unselected);
            tabCredito.setTextColor(0xFF808080);

            tvTipoTarjeta.setText("Débito Premium");
            tvCupoDisponible.setText("$5.000.000");
            tvVence.setText("05/28");
            cardTarjeta.setBackgroundResource(R.drawable.bg_card_primary);

            ivAccion4.setText("💰");
            tvAccion4.setText("Transferir");
            btnAccion4.setOnClickListener(btn ->
                    Toast.makeText(TarjetasActivity.this, "Transferir desde Cuenta Débito", Toast.LENGTH_SHORT).show()
            );
        });

        // Tab Crédito
        tabCredito.setOnClickListener(v -> {
            tabCredito.setBackgroundResource(R.drawable.bg_tab_selected);
            tabCredito.setTextColor(ContextCompat.getColor(TarjetasActivity.this, R.color.primary));
            tabDebito.setBackgroundResource(R.drawable.bg_tab_unselected);
            tabDebito.setTextColor(0xFF808080);

            tvTipoTarjeta.setText("Crédito Platinum");
            tvCupoDisponible.setText("$10.000.000");
            tvVence.setText("08/30");
            cardTarjeta.setBackgroundResource(R.drawable.bg_card_dark);

            ivAccion4.setText("💳");
            tvAccion4.setText("Pagar Tarjeta");
            btnAccion4.setOnClickListener(btn ->
                    Toast.makeText(TarjetasActivity.this, "Pagar Tarjeta de Crédito", Toast.LENGTH_SHORT).show()
            );
        });

        // Historial
        findViewById(R.id.btnVerTodo).setOnClickListener(v ->
                Toast.makeText(TarjetasActivity.this, "Ver todo el historial", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.movimiento1).setOnClickListener(v ->
                Toast.makeText(TarjetasActivity.this, "Almacenes Éxito - $425.000", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.movimiento2).setOnClickListener(v ->
                Toast.makeText(TarjetasActivity.this, "Crepes & Waffles - $85.600", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.movimiento3).setOnClickListener(v ->
                Toast.makeText(TarjetasActivity.this, "Estación Primax - $120.000", Toast.LENGTH_SHORT).show()
        );
    }
}