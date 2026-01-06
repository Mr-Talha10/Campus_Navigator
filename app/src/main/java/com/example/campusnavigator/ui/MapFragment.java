package com.example.campusnavigator.ui;

import android.content.Intent;
import android.graphics.RectF;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;

import com.example.campusnavigator.R;
import com.github.chrisbanes.photoview.OnViewTapListener;
import com.github.chrisbanes.photoview.PhotoView;

public class MapFragment extends Fragment {

    PhotoView mapView;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_map, container, false);

        mapView = view.findViewById(R.id.mapViewCampus);

        mapView.setOnViewTapListener(new OnViewTapListener() {
            @Override
            public void onViewTap(View view, float x, float y) {
                handleTap(x, y);
            }
        });

        return view;
    }

    private void handleTap(float viewX, float viewY) {

        RectF displayRect = mapView.getDisplayRect();
        if (displayRect == null) return;

        // Convert VIEW tap → IMAGE coordinates
        float imageX = (viewX - displayRect.left) *
                (mapView.getDrawable().getIntrinsicWidth() / displayRect.width());

        float imageY = (viewY - displayRect.top) *
                (mapView.getDrawable().getIntrinsicHeight() / displayRect.height());

        int range = 40;

        // New Academic Block
        if (isInside(imageX, imageY, 552, 338, range)) {
            openSphere(R.drawable.new_acedemic_block);
        }

        // Admin Block
        else if (isInside(imageX, imageY, 664, 297, range)) {
            openSphere(R.drawable.admin_block);
        }

        // Library
        else if (isInside(imageX, imageY, 623, 303, range)) {
            openSphere(R.drawable.library);
        }
    }

    private boolean isInside(float x, float y, int cx, int cy, int range) {
        return x > (cx - range) && x < (cx + range)
                && y > (cy - range) && y < (cy + range);
    }

    private void openSphere(int drawableId) {
        Intent intent = new Intent(getActivity(), SphereViewerActivity.class);
        intent.putExtra("SPHERE_IMAGE", drawableId);
        startActivity(intent);
    }
}
