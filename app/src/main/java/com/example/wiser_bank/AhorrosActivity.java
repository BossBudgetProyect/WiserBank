package com.example.wiser_bank;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Toast;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class AhorrosActivity extends AppCompatActivity {

    private ActivityResultLauncher<Intent> imagePickerLauncher;
    private String currentBolsillo = "";

    // Referencias a las imágenes
    private ImageView ivJapon, ivCarro, ivEmergencias;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ahorros);

        // Inicializar ImageViews
        ivJapon = findViewById(R.id.ivJapon);
        ivCarro = findViewById(R.id.ivCarro);
        ivEmergencias = findViewById(R.id.ivEmergencias);

        // Registrar el launcher para seleccionar imagen
        imagePickerLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Uri selectedImageUri = result.getData().getData();
                        if (selectedImageUri != null) {
                            // Guardar la URI de forma persistente aquí (SharedPreferences o Base de Datos)
                            setImageForCurrentBolsillo(selectedImageUri);
                        }
                    }
                }
        );

        // Botón de retroceso
        findViewById(R.id.btnBack).setOnClickListener(v -> finish());

        // Botón de información
        findViewById(R.id.btnInfo).setOnClickListener(v ->
                Toast.makeText(AhorrosActivity.this, "Información de Ahorros", Toast.LENGTH_SHORT).show()
        );

        // Configurar selección de imagen para cada bolsillo
        setupImagePicker(R.id.imgJapon, "japon");
        setupImagePicker(R.id.imgCarro, "carro");
        setupImagePicker(R.id.imgEmergencias, "emergencias");

        // Ver todos los bolsillos
        findViewById(R.id.btnVerTodosBolsillos).setOnClickListener(v ->
                Toast.makeText(AhorrosActivity.this, "Ver todos los bolsillos", Toast.LENGTH_SHORT).show()
        );

        // Click en bolsillos
        findViewById(R.id.bolsilloJapon).setOnClickListener(v ->
                Toast.makeText(AhorrosActivity.this, "Bolsillo Viaje Japón", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.bolsilloCarro).setOnClickListener(v ->
                Toast.makeText(AhorrosActivity.this, "Bolsillo Carro Nuevo", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.bolsilloEmergencias).setOnClickListener(v ->
                Toast.makeText(AhorrosActivity.this, "Bolsillo Emergencias", Toast.LENGTH_SHORT).show()
        );

        // Nuevo Bolsillo
        findViewById(R.id.btnNuevoBolsillo).setOnClickListener(v ->
                Toast.makeText(AhorrosActivity.this, "Crear nuevo bolsillo", Toast.LENGTH_SHORT).show()
        );

        // CDTs
        findViewById(R.id.cardCDT).setOnClickListener(v ->
                Toast.makeText(AhorrosActivity.this, "Detalles del CDT", Toast.LENGTH_SHORT).show()
        );

        findViewById(R.id.btnNuevoCDT).setOnClickListener(v ->
                Toast.makeText(AhorrosActivity.this, "Abrir nuevo CDT", Toast.LENGTH_SHORT).show()
        );

        // Bottom Navigation
        findViewById(R.id.navInicio).setOnClickListener(v -> {
            Intent intent = new Intent(AhorrosActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });

        findViewById(R.id.navTarjetas).setOnClickListener(v -> {
            Intent intent = new Intent(AhorrosActivity.this, TarjetasActivity.class);
            startActivity(intent);
            finish();
        });

        findViewById(R.id.navPrestamos).setOnClickListener(v -> {
            Intent intent = new Intent(AhorrosActivity.this, PrestamosActivity.class);
            startActivity(intent);
            finish();
        });

        findViewById(R.id.navPerfil).setOnClickListener(v ->
                Toast.makeText(AhorrosActivity.this, "Abrir Perfil", Toast.LENGTH_SHORT).show()
        );
    }

    private void setupImagePicker(int frameLayoutId, String bolsilloName) {
        FrameLayout frameLayout = findViewById(frameLayoutId);
        frameLayout.setOnClickListener(v -> {
            currentBolsillo = bolsilloName;
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            imagePickerLauncher.launch(intent);
        });
    }

    private void setImageForCurrentBolsillo(Uri imageUri) {
        switch (currentBolsillo) {
            case "japon":
                ivJapon.setImageURI(imageUri);
                ivJapon.setScaleType(ImageView.ScaleType.CENTER_CROP);
                Toast.makeText(this, "Imagen actualizada para Viaje Japón", Toast.LENGTH_SHORT).show();
                break;
            case "carro":
                ivCarro.setImageURI(imageUri);
                ivCarro.setScaleType(ImageView.ScaleType.CENTER_CROP);
                Toast.makeText(this, "Imagen actualizada para Carro Nuevo", Toast.LENGTH_SHORT).show();
                break;
            case "emergencias":
                ivEmergencias.setImageURI(imageUri);
                ivEmergencias.setScaleType(ImageView.ScaleType.CENTER_CROP);
                Toast.makeText(this, "Imagen actualizada para Emergencias", Toast.LENGTH_SHORT).show();
                break;
        }
    }
}