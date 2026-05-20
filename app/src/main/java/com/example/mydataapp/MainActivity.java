package com.example.mydataapp; // Sesuaikan dengan package name-mu

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText etUsername, etPassword;
    private Button btnLogin, btnCancel;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etUsername = findViewById(R.id.etUsername);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        btnCancel = findViewById(R.id.btnCancel);

        // Inisialisasi SharedPreferences
        sharedPreferences = getSharedPreferences("MyDataAppPrefs", MODE_PRIVATE);

        // Cek jika sudah login, langsung ke halaman 2
        if (sharedPreferences.getBoolean("isLoggedIn", false)) {
            goToDashboard();
        }

        // Tombol Cancel: hapus data input [cite: 12]
        btnCancel.setOnClickListener(v -> {
            etUsername.setText("");
            etPassword.setText("");
        });

        // Tombol Login: Verifikasi data [cite: 11]
        btnLogin.setOnClickListener(v -> {
            String username = etUsername.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (username.isEmpty() || password.isEmpty()) {
                Toast.makeText(MainActivity.this, "Data tidak boleh kosong!", Toast.LENGTH_SHORT).show();
            } else if (username.equals("admin") && password.equals("admin123")) {
                // Simpan ke SharedPreferences
                SharedPreferences.Editor editor = sharedPreferences.edit();
                editor.putBoolean("isLoggedIn", true);
                editor.putString("username", username);
                editor.apply();

                goToDashboard();
            } else {
                Toast.makeText(MainActivity.this, "Username atau Password salah!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void goToDashboard() {
        Intent intent = new Intent(MainActivity.this, DashboardActivity.class);
        startActivity(intent);
        finish(); // Menutup halaman login
    }
}