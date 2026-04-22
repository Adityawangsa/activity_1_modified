package com.example.intent_1_modified;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class DataMahasiswa extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_tampil_data_mhs);

        // Inisialisasi View
        TextView tvNim =(TextView)findViewById(R.id.nimMhs);
        TextView tvNama =(TextView)findViewById(R.id.namaMhs);
        TextView tvKelas =(TextView)findViewById(R.id.kelasMhs);
        TextView tvIpk =(TextView)findViewById(R.id.ipkMhs);
        TextView tvRata =(TextView)findViewById(R.id.nilaiRataMtk);

        // Ambil data dari Intent (Cukup panggil getIntent() sekali saja)
        Bundle bundle = getIntent().getExtras();

        if (bundle != null) {
            // Ambil data
            String nim = bundle.getString("nim");
            String nama = bundle.getString("name");
            String kelas = bundle.getString("kelas");
            String ipk = bundle.getString("ipk");
            String rata = bundle.getString("rata");

            // Tampilkan ke TextView
            tvNim.setText("NIM: " + nim);
            tvNama.setText("Nama: " + nama);
            tvKelas.setText("Kelas: " + kelas);
            tvIpk.setText("IPK: " + ipk);
            tvRata.setText("Rata-rata MTK: " + rata);
        } else {
            tvNim.setText("Data tidak tersedia");
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}