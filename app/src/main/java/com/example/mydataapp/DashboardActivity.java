package com.example.mydataapp;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;

public class DashboardActivity extends AppCompatActivity {

    private TextView tvWelcome;
    private EditText etNim, etNama, etProdi, etKelas, etAlamat, etEmail;
    private Button btnTambahData, btnLogout;
    private ListView listViewData;

    private SharedPreferences sharedPreferences;
    private DatabaseHelper dbHelper; // Tambahkan ini
    private ArrayList<String> dataList;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        // View
        tvWelcome = findViewById(R.id.tvWelcome);
        etNim = findViewById(R.id.etNim);
        etNama = findViewById(R.id.etNama);
        etProdi = findViewById(R.id.etProdi);
        etKelas = findViewById(R.id.etKelas);
        etAlamat = findViewById(R.id.etAlamat);
        etEmail = findViewById(R.id.etEmail);
        btnTambahData = findViewById(R.id.btnTambahData);
        btnLogout = findViewById(R.id.btnLogout);
        listViewData = findViewById(R.id.listViewData);

        // DatabaseHelper
        dbHelper = new DatabaseHelper(this);

        // SharedPreferences
        sharedPreferences = getSharedPreferences("MyDataAppPrefs", MODE_PRIVATE);
        String username = sharedPreferences.getString("username", "Pengguna");
        tvWelcome.setText("Selamat Datang, " + username);

        // Load data Database
        loadDataToListView();

        // Tambah Data
        btnTambahData.setOnClickListener(v -> {
            String nim = etNim.getText().toString().trim();
            String nama = etNama.getText().toString().trim();
            String prodi = etProdi.getText().toString().trim();
            String kelas = etKelas.getText().toString().trim();
            String alamat = etAlamat.getText().toString().trim();
            String email = etEmail.getText().toString().trim();

            if (nim.isEmpty() || nama.isEmpty() || prodi.isEmpty()) {
                Toast.makeText(DashboardActivity.this, "NIM, Nama, dan Prodi wajib diisi!", Toast.LENGTH_SHORT).show();
            } else {
                boolean isInserted = dbHelper.insertData(nim, nama, prodi, kelas, alamat, email);

                if (isInserted) {
                    Toast.makeText(DashboardActivity.this, "Data berhasil disimpan", Toast.LENGTH_SHORT).show();
                    loadDataToListView(); // Refresh ListView dari database
                    etNim.setText(""); etNama.setText(""); etProdi.setText("");
                    etKelas.setText(""); etAlamat.setText(""); etEmail.setText("");
                } else {
                    Toast.makeText(DashboardActivity.this, "Gagal menyimpan data", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Logout
        btnLogout.setOnClickListener(v -> {
            SharedPreferences.Editor editor = sharedPreferences.edit();
            editor.clear(); // Hapus sesi login
            editor.apply();
            Intent intent = new Intent(DashboardActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        });
    }

    private void loadDataToListView() {
        dataList = dbHelper.getAllData();
        adapter = new ArrayAdapter<>(this, R.layout.list_item, dataList);
        listViewData.setAdapter(adapter);
    }
}