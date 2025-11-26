package com.example.ut2_06_bluetooth_aula;

import android.Manifest;
import android.bluetooth.BluetoothAdapter;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.annotation.RequiresPermission;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    BluetoothAdapter BTAdapter;
    private static final int CODIGO_BT = 100;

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

        BTAdapter = BluetoothAdapter.getDefaultAdapter();

        if (BTAdapter == null){
            Toast.makeText(this, "El dispositivo carece de adaptador bluetooth", Toast.LENGTH_SHORT).show();
        } else {

            if(!BTAdapter.isEnabled()){
                Intent enableBTAdapter = new Intent(BluetoothAdapter.ACTION_REQUEST_ENABLE); // solicita que se habilite el bluetooth
                startActivity(enableBTAdapter);
            }

            if(ContextCompat.checkSelfPermission(this, Manifest.permission.BLUETOOTH_CONNECT) == PackageManager.PERMISSION_DENIED){
                Toast.makeText(this, "Permsio a bluetooth concedido", Toast.LENGTH_SHORT).show();
                requestPermissions(new String[]{Manifest.permission.BLUETOOTH_CONNECT, Manifest.permission.BLUETOOTH_SCAN}, CODIGO_BT);
            } else {
                Toast.makeText(this, "Permiso no concedido", Toast.LENGTH_SHORT).show();
            }
        }
    }

    @RequiresPermission(Manifest.permission.BLUETOOTH_SCAN)
    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if(requestCode == CODIGO_BT){
            if(grantResults.length > 0 && grantResults[0] == PackageManager.PERMISSION_GRANTED){
                // usuario aceptó
                boolean ok = BTAdapter.startDiscovery();
                Log.d("TEST", "startDiscovery" + ok);
            }
        }
    }
}