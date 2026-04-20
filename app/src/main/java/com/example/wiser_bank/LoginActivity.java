package com.example.wiser_bank;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class LoginActivity extends AppCompatActivity {

    // Datos de prueba para validación
    private static final String TEST_USER = "alex_walker_88";
    private static final String TEST_PASSWORD = "123456";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText etUsuario = findViewById(R.id.etUsuario);
        EditText etPassword = findViewById(R.id.etPassword);
        Button btnLogin = findViewById(R.id.btnLogin);
        TextView tvOlvidastePassword = findViewById(R.id.tvOlvidastePassword);
        TextView tvAbrirCuenta = findViewById(R.id.tvAbrirCuenta);
        View layoutFaceId = findViewById(R.id.layoutFaceId);

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String usuario = etUsuario.getText().toString().trim();
                String password = etPassword.getText().toString().trim();

                if (usuario.equals(TEST_USER) && password.equals(TEST_PASSWORD)) {
                    // Login exitoso - ir al Dashboard
                    Intent intent = new Intent(LoginActivity.this, MainActivity.class);
                    intent.putExtra("USERNAME", usuario);
                    startActivity(intent);
                    finish();
                } else {
                    Toast.makeText(LoginActivity.this, "Usuario o contraseña incorrectos", Toast.LENGTH_SHORT).show();
                }
            }
        });

        tvOlvidastePassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(LoginActivity.this, "Función en desarrollo", Toast.LENGTH_SHORT).show();
            }
        });

        tvAbrirCuenta.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(LoginActivity.this, "Apertura de cuenta - Próximamente", Toast.LENGTH_SHORT).show();
            }
        });

        layoutFaceId.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(LoginActivity.this, "FaceID - Próximamente", Toast.LENGTH_SHORT).show();
            }
        });
    }
}