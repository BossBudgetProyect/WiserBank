package com.example.wiser_bank;

import android.content.Intent;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class BaseActivity extends AppCompatActivity {

    protected void setupBottomNavigation(int selectedItem) {
        // Buscar los elementos del Bottom Navigation
        LinearLayout navInicio = findViewById(R.id.navInicio);
        LinearLayout navTarjetas = findViewById(R.id.navTarjetas);
        LinearLayout navPrestamos = findViewById(R.id.navPrestamos);
        LinearLayout navPerfil = findViewById(R.id.navPerfil);

        // Verificar que no sean null
        if (navInicio == null || navTarjetas == null || navPrestamos == null || navPerfil == null) {
            return; // Salir si no encuentra los elementos
        }

        // Resetear todos los colores
        resetNavigationColors(navInicio, navTarjetas, navPrestamos, navPerfil);

        // Marcar el elemento seleccionado
        if (selectedItem == R.id.navInicio) {
            setActiveColor(navInicio);
        } else if (selectedItem == R.id.navTarjetas) {
            setActiveColor(navTarjetas);
        } else if (selectedItem == R.id.navPrestamos) {
            setActiveColor(navPrestamos);
        } else if (selectedItem == R.id.navPerfil) {
            setActiveColor(navPerfil);
        }

        // Configurar listeners
        navInicio.setOnClickListener(v -> {
            Intent intent = new Intent(BaseActivity.this, MainActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });

        navTarjetas.setOnClickListener(v -> {
            Intent intent = new Intent(BaseActivity.this, TarjetasActivity.class);
            startActivity(intent);
            finish();
        });

        navPrestamos.setOnClickListener(v -> {
            Intent intent = new Intent(BaseActivity.this, PrestamosActivity.class);
            startActivity(intent);
            finish();
        });

        navPerfil.setOnClickListener(v -> {
            Intent intent = new Intent(BaseActivity.this, PerfilActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void resetNavigationColors(LinearLayout... navItems) {
        for (LinearLayout item : navItems) {
            if (item != null && item.getChildCount() >= 2) {
                TextView icon = (TextView) item.getChildAt(0);
                TextView text = (TextView) item.getChildAt(1);
                if (icon != null) {
                    icon.setTextColor(0xFF808080);
                }
                if (text != null) {
                    text.setTextColor(0xFF808080);
                    text.setTypeface(null, android.graphics.Typeface.NORMAL);
                }
            }
        }
    }

    private void setActiveColor(LinearLayout navItem) {
        if (navItem != null && navItem.getChildCount() >= 2) {
            TextView icon = (TextView) navItem.getChildAt(0);
            TextView text = (TextView) navItem.getChildAt(1);
            if (icon != null) {
                icon.setTextColor(0xFF136dec);
            }
            if (text != null) {
                text.setTextColor(0xFF136dec);
                text.setTypeface(null, android.graphics.Typeface.BOLD);
            }
        }
    }
}