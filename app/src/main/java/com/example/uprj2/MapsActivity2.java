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
import com.google.android.gms.maps.model.BitmapDescriptorFactory;
import com.google.android.gms.maps.model.JointType;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.maps.model.Marker;
import com.google.android.gms.maps.model.MarkerOptions;
import com.google.android.gms.maps.model.PolygonOptions;
import com.google.android.gms.maps.model.PolylineOptions;
import com.google.android.gms.maps.model.RoundCap;

public class MapsActivity2 extends AppCompatActivity implements OnMapReadyCallback {

    private GoogleMap mMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_maps2);

        SupportMapFragment mapFragment = (SupportMapFragment) getSupportFragmentManager()
                .findFragmentById(R.id.location_map);
        if (mapFragment != null) {
            mapFragment.getMapAsync(this);
        }
    }

    @Override
    public void onMapReady(GoogleMap googleMap) {
        mMap = googleMap;

        Button tusofiaB = (Button) findViewById(R.id.tusofia);
        Button unssB = (Button) findViewById(R.id.unss);
        Button ltyB = (Button) findViewById(R.id.lty);
        Button nsaB = (Button) findViewById(R.id.nsa);
        Button plusZOOM = (Button) findViewById(R.id.zoomIN);
        Button minusZOOM = (Button) findViewById(R.id.zoomOUT);
        Button line = (Button) findViewById(R.id.line);
        Button polygon = (Button) findViewById(R.id.polygon);
        Button back = (Button) findViewById(R.id.BACK);

        // Coordinates of points of interest in Sofia
        final LatLng TUsofia = new LatLng(42.6570607, 23.3551086);
        final LatLng unss   = new LatLng(42.651266,  23.3466593);
        final LatLng lty    = new LatLng(42.6537179, 23.3564474);
        final LatLng nsa    = new LatLng(42.6484442, 23.3466905);

        // Set initial camera to TU Sofia area
        mMap.moveCamera(CameraUpdateFactory.newLatLng(TUsofia));

        // ТУ София button
        tusofiaB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mMap.setMinZoomPreference(14);
                MarkerOptions markerOptions = new MarkerOptions();
                markerOptions.position(TUsofia)
                        .title("ТУ SOFIA")
                        .icon(BitmapDescriptorFactory.defaultMarker(
                                BitmapDescriptorFactory.HUE_GREEN));
                Marker m = mMap.addMarker(markerOptions);
                if (m != null) m.showInfoWindow();
                mMap.moveCamera(CameraUpdateFactory.newLatLng(TUsofia));
            }
        });

        // УНСС button
        unssB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mMap.setMinZoomPreference(14);
                MarkerOptions markerOptions = new MarkerOptions();
                markerOptions.position(unss)
                        .title("УНСС")
                        .icon(BitmapDescriptorFactory.defaultMarker(
                                BitmapDescriptorFactory.HUE_GREEN));
                Marker m = mMap.addMarker(markerOptions);
                if (m != null) m.showInfoWindow();
                mMap.moveCamera(CameraUpdateFactory.newLatLng(unss));
            }
        });

        // ЛТУ button (Лесотехнически Университет)
        ltyB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mMap.setMinZoomPreference(14);
                MarkerOptions markerOptions = new MarkerOptions();
                markerOptions.position(lty)
                        .title("ЛТУ")
                        .icon(BitmapDescriptorFactory.defaultMarker(
                                BitmapDescriptorFactory.HUE_GREEN));
                Marker m = mMap.addMarker(markerOptions);
                if (m != null) m.showInfoWindow();
                mMap.moveCamera(CameraUpdateFactory.newLatLng(lty));
            }
        });

        // НСА button
        nsaB.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mMap.setMinZoomPreference(14);
                MarkerOptions markerOptions = new MarkerOptions();
                markerOptions.position(nsa)
                        .title("НСА")
                        .icon(BitmapDescriptorFactory.defaultMarker(
                                BitmapDescriptorFactory.HUE_GREEN));
                Marker m = mMap.addMarker(markerOptions);
                if (m != null) m.showInfoWindow();
                mMap.moveCamera(CameraUpdateFactory.newLatLng(nsa));
            }
        });

        // Zoom IN button
        plusZOOM.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mMap.animateCamera(CameraUpdateFactory.zoomIn());
            }
        });

        // Zoom OUT button
        minusZOOM.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mMap.animateCamera(CameraUpdateFactory.zoomOut());
            }
        });

        // LINE button – draws polyline between TU Sofia and УНСС
        line.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mMap.setMinZoomPreference(14);
                PolylineOptions plo = new PolylineOptions();
                plo.add(TUsofia);
                plo.add(unss);
                plo.color(Color.YELLOW);
                plo.geodesic(true);
                plo.startCap(new RoundCap());
                plo.width(20);
                plo.jointType(JointType.BEVEL);
                mMap.addPolyline(plo);
                mMap.moveCamera(CameraUpdateFactory.newLatLng(TUsofia));
            }
        });

        // POLYGON button – draws polygon connecting all four universities
        polygon.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                mMap.setMinZoomPreference(14);
                PolygonOptions polygonOptions = new PolygonOptions();
                polygonOptions.add(TUsofia, unss, lty, nsa);
                polygonOptions.strokeJointType(JointType.ROUND);
                polygonOptions.strokeColor(Color.BLUE);
                polygonOptions.strokeWidth(10);
                mMap.addPolygon(polygonOptions);
                mMap.moveCamera(CameraUpdateFactory.newLatLng(unss));
            }
        });

        // BACK button – return to MainActivity
        back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(MapsActivity2.this, MainActivity.class));
            }
        });
    }
}
