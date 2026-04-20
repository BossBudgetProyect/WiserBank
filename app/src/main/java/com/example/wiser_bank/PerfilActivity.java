package com.example.wiser_bank;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;

public class PerfilActivity extends BaseActivity {

    private ActivityResultLauncher<Intent> imagePickerLauncher;
    private ImageView ivFotoPerfil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil);

        // Configurar Bottom Navigation (seleccionado: Perfil)
        setupBottomNavigation(R.id.navPerfil);

        ivFotoPerfil = findViewById(R.id.ivFotoPerfil);

        // Registrar selector de imagen
        imagePickerLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Uri selectedImageUri = result.getData().getData();
                        if (selectedImageUri != null) {
                            ivFotoPerfil.setImageURI(selectedImageUri);
                            ivFotoPerfil.setScaleType(ImageView.ScaleType.CENTER_CROP);
                            Toast.makeText(PerfilActivity.this, "Foto de perfil actualizada", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
        );

        // Botón de retroceso
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Editar foto de perfil
        findViewById(R.id.btnEditarFoto).setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            imagePickerLauncher.launch(intent);
        });

        // También el frame completo permite cambiar foto
        findViewById(R.id.frameFotoPerfil).setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            imagePickerLauncher.launch(intent);
        });

        // Opciones del menú
        findViewById(R.id.btnMiInformacion).setOnClickListener(v ->
                Toast.makeText(PerfilActivity.this, "Mi Información", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.btnSeguridad).setOnClickListener(v ->
                Toast.makeText(PerfilActivity.this, "Seguridad y Privacidad", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.btnNotificacionesConfig).setOnClickListener(v ->
                Toast.makeText(PerfilActivity.this, "Configuración de Notificaciones", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.btnAyudaSoporte).setOnClickListener(v ->
                Toast.makeText(PerfilActivity.this, "Ayuda y Soporte", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.btnTerminos).setOnClickListener(v ->
                Toast.makeText(PerfilActivity.this, "Términos y Condiciones", Toast.LENGTH_SHORT).show()
        );

        // Cerrar Sesión
        findViewById(R.id.btnCerrarSesion).setOnClickListener(v -> {
            // Volver al LoginActivity
            Intent intent = new Intent(PerfilActivity.this, LoginActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}