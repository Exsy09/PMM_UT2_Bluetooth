package com.example.ut2_04_permisoaula;

import android.Manifest;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.content.PackageManagerCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        int permisoSMS = ContextCompat.checkSelfPermission(this, Manifest.permission.SEND_SMS);

        if(permisoSMS == PackageManager.PERMISSION_GRANTED){
            Toast.makeText(this, "Permiso SMS concedido", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Permiso SMS no concedido", Toast.LENGTH_SHORT).show();
            int CODIGO_RESPUESTA = 100;
            requestPermissions(new String[]{Manifest.permission.SEND_SMS}, CODIGO_RESPUESTA);
        }

        int permisosBiometricos = ContextCompat.checkSelfPermission(this, Manifest.permission.USE_BIOMETRIC);

        if(permisoSMS == PackageManager.PERMISSION_GRANTED){
            Toast.makeText(this, "Permiso Biometrico concedido", Toast.LENGTH_SHORT).show();
        } else {
            Toast.makeText(this, "Permiso Biometrico no concedido", Toast.LENGTH_SHORT).show();
        }

        int permisoMedia = ContextCompat.checkSelfPermission(this, Manifest.permission.ACCESS_MEDIA_LOCATION);

        if(permisoMedia == PackageManager.PERMISSION_DENIED){
            int CODIGO_RESPUESTA = 200;
            Toast.makeText(this, "Permiso acceso a medios no concedido", Toast.LENGTH_SHORT).show();
            requestPermissions(new String[]{Manifest.permission.ACCESS_MEDIA_LOCATION}, CODIGO_RESPUESTA);
        } else {
            Toast.makeText(this, "Permiso para media concedido", Toast.LENGTH_SHORT).show();
        }

        int permisoInternet = ContextCompat.checkSelfPermission(this, Manifest.permission.INTERNET);

        if (permisoInternet == PackageManager.PERMISSION_GRANTED){
            int CODIGO_RESPUESTA = 300;
            Toast.makeText(this, "Permiso a Internet concedido", Toast.LENGTH_SHORT).show();
            requestPermissions(new String[]{Manifest.permission.INTERNET}, CODIGO_RESPUESTA);
        } else {
            Toast.makeText(this, "Permiso a Internet no concedido", Toast.LENGTH_SHORT).show();
        }

        int permisoContactos = ContextCompat.checkSelfPermission(this, Manifest.permission.READ_CONTACTS);

        if (permisoContactos == PackageManager.PERMISSION_GRANTED){
            int CODIGO_RESPUESTA = 400;
            Toast.makeText(this, "Permiso a contactos concedido", Toast.LENGTH_SHORT).show();
            requestPermissions(new String[]{Manifest.permission.READ_CONTACTS}, CODIGO_RESPUESTA);
        } else {
            Toast.makeText(this, "Permiso a contactos no concedido", Toast.LENGTH_SHORT).show();
        }

        int permisoUbicacion = ContextCompat.checkSelfPermission(this, Manifest.permission.LOCATION_HARDWARE);

        if (permisoUbicacion == PackageManager.PERMISSION_GRANTED){
            int CODIGO_RESPUESTA = 500;
            Toast.makeText(this, "Permiso a ubicación concedido", Toast.LENGTH_SHORT).show();
            requestPermissions(new String[]{Manifest.permission.LOCATION_HARDWARE}, CODIGO_RESPUESTA);
        } else {
            Toast.makeText(this, "Permiso a ubicación no concedido", Toast.LENGTH_SHORT).show();
        }

    }
}