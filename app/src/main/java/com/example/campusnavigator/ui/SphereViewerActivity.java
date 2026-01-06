package com.example.campusnavigator.ui;

import android.os.Bundle;
import android.widget.Toast;
import android.widget.TextView;


import androidx.appcompat.app.AppCompatActivity;

import com.example.campusnavigator.R;
import com.github.chrisbanes.photoview.PhotoView;

public class SphereViewerActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_sphere_viewer);

        PhotoView photoView = findViewById(R.id.spherePhotoView);
        TextView title = findViewById(R.id.tvSphereTitle);

        int imageResId = getIntent().getIntExtra("SPHERE_IMAGE", -1);

        if (imageResId == -1) {
            finish();
            return;
        }

        photoView.setImageResource(imageResId);

        // Lock zoom levels (UX polish)
        photoView.setMinimumScale(1.0f);
        photoView.setMaximumScale(3.0f);

        // Set title based on image
        if (imageResId == R.drawable.admin_block) {
            title.setText("Administrative Block");
        } else if (imageResId == R.drawable.library) {
            title.setText("Library");
        } else if (imageResId == R.drawable.new_acedemic_block) {
            title.setText("New Academic Block");
        }
    }

}
