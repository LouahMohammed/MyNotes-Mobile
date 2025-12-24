package com.ensa.mynotes;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class DetailsNoteActivity extends AppCompatActivity {
    private TextView tvDetailNom, tvDetailDescription, tvDetailDate, tvDetailPriorite;
    private ImageView ivDetailPhoto;
    private Button btnRetour;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_details_note);

        // Initialisation
        tvDetailNom = findViewById(R.id.tvDetailNom);
        tvDetailDescription = findViewById(R.id.tvDetailDescription);
        tvDetailDate = findViewById(R.id.tvDetailDate);
        tvDetailPriorite = findViewById(R.id.tvDetailPriorite);
        ivDetailPhoto = findViewById(R.id.ivDetailPhoto);
        btnRetour = findViewById(R.id.btnRetour);

        // Récupérer la note
        Intent intent = getIntent();
        Note note = (Note) intent.getSerializableExtra("note");

        if (note != null) {
            tvDetailNom.setText(note.getNom());
            tvDetailDescription.setText(note.getDescription());
            tvDetailDate.setText(note.getDate());
            tvDetailPriorite.setText(note.getPriorite());

            // Afficher la photo si disponible
            if (note.getPhotoPath() != null && !note.getPhotoPath().isEmpty()) {
                Bitmap bitmap = BitmapFactory.decodeFile(note.getPhotoPath());
                ivDetailPhoto.setImageBitmap(bitmap);
                ivDetailPhoto.setVisibility(View.VISIBLE);
            }
        }

        // Bouton retour
        btnRetour.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }
}