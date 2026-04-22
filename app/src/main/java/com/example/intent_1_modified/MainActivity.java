package com.example.intent_1_modified;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

Button viewDataMahasiswa;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

viewDataMahasiswa = findViewById(R.id.formDataMahasiswa);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void rataNilaiMhs(View view) {
         // Ambil input
        EditText etNim = findViewById(R.id.nimMhs);
        EditText etNama = findViewById(R.id.namaMhs);
        EditText etKelas = findViewById(R.id.kelasMhs);
        EditText etIpk = findViewById(R.id.ipkMhs);
        EditText etMtk1 = findViewById(R.id.nilaiMtk1);
        EditText etMtk2 = findViewById(R.id.nilaiMtk2);

        String nim = etNim.getText().toString();
        String nama = etNama.getText().toString();
        String kelas = etKelas.getText().toString();
        String ipk = etIpk.getText().toString();

        // Ambil nilai MTK dan ubah ke angka
        double mtk1 = Double.parseDouble(etMtk1.getText().toString());
        double mtk2 = Double.parseDouble(etMtk2.getText().toString());

        // Hitung rata-rata
        double rata = (mtk1 + mtk2) / 2;

        // Kirim ke Activity berikutnya
        Intent dataMahasiswa = new Intent(this, DataMahasiswa.class);
        dataMahasiswa.putExtra("nim", nim);
        dataMahasiswa.putExtra("name", nama);
        dataMahasiswa.putExtra("kelas", kelas);
        dataMahasiswa.putExtra("ipk", ipk);
        dataMahasiswa.putExtra("rata", String.valueOf(rata));

        startActivity(dataMahasiswa);
    }
}