package com.example.uprj2;

import android.content.Intent;
import android.graphics.Color;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.CircleOptions;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.MarkerOptions;

public class MapsActivity extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap mMap;
    float zoomvar = 0;

    LatLng SofiaCenter = new LatLng(42.6977082, 23.3218675);
    LatLng TUsofia = new LatLng(42.6570607, 23.3551086);

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maps);

        // Obtain the SupportMapFragment and get notified when the map is ready to be used.
        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.location_map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        // Add initial marker at Sofia Center and move camera
        mMap.addMarker(new MarkerOptions().position(SofiaCenter).title("Sofia Center"));
        mMap.moveCamera(CameraUpdateFactory.newLatLng(SofiaCenter));

        Button plusZOOM = findViewById(R.id.zoomIN);
        Button minusZOOM = findViewById(R.id.zoomOUT);
        Button hybrid = findViewById(R.id.hybridBUT);
        Button normal = findViewById(R.id.normalBUT);
        Button satellite = findViewById(R.id.satelliteBUT);
        Button terrain = findViewById(R.id.terrainBUT);
        Button tus = findViewById(R.id.tusBUT);
        Button back = findViewById(R.id.BACK);

        // Zoom IN button
        plusZOOM.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                zoomvar += 1;
                mMap.animateCamera(CameraUpdateFactory.zoomIn());
            }
        });

        // Zoom OUT button
        minusZOOM.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                zoomvar -= 1;
                mMap.animateCamera(CameraUpdateFactory.zoomOut());
            }
        });

        // HYBRID map type
        hybrid.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mMap.setMapType(GoogleMap.MAP_TYPE_HYBRID);
            }
        });

        // NORMAL map type
        normal.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mMap.setMapType(GoogleMap.MAP_TYPE_NORMAL);
            }
        });

        // SATELLITE map type
        satellite.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mMap.setMapType(GoogleMap.MAP_TYPE_SATELLITE);
            }
        });

        // TERRAIN map type
        terrain.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mMap.setMapType(GoogleMap.MAP_TYPE_TERRAIN);
            }
        });

        // TU Sofia button – adds marker, zooms in, draws circle
        tus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Add marker with title "TU SOFIA"
                mMap.addMarker(new MarkerOptions().position(TUsofia).title("TU SOFIA"));

                // Move camera and animate zoom to TU Sofia
                mMap.moveCamera(CameraUpdateFactory.newLatLng(TUsofia));
                mMap.animateCamera(CameraUpdateFactory.zoomTo(18));

                // Draw circle around TU Sofia location
                CircleOptions circleOptions = new CircleOptions();
                circleOptions.center(TUsofia);
                circleOptions.radius(25);
                circleOptions.fillColor(Color.BLUE);
                circleOptions.strokeColor(Color.RED);
                circleOptions.strokeWidth(4);
                mMap.addCircle(circleOptions);
            }
        });

        // BACK button – return to MainActivity
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MapsActivity.this, MainActivity.class));
            }
        });
    }
}
