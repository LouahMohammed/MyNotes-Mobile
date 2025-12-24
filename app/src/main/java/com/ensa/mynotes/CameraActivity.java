package com.ensa.mynotes;

import android.os.Bundle;
import android.widget.GridView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class CameraActivity extends AppCompatActivity {
    private GridView gridViewPhotos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_camera);

        gridViewPhotos = findViewById(R.id.gridViewPhotos);

        Toast.makeText(this, "Fonctionnalité Galerie - À implémenter", Toast.LENGTH_SHORT).show();
    }
}