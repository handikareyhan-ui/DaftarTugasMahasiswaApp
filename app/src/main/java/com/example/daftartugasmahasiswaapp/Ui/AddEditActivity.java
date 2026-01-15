package com.example.daftartugasmahasiswaapp.Ui;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;

import com.example.daftartugasmahasiswaapp.R;
import com.example.daftartugasmahasiswaapp.model.Tugas;
import com.example.daftartugasmahasiswaapp.repository.TugasRepository;

public class AddEditActivity extends AppCompatActivity {

    EditText etMatkul, etNama, etDeadline;
    Button btnSimpan;
    TugasRepository repo;
    int idEdit = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_edit);

        etMatkul = findViewById(R.id.etMatkul);
        etNama = findViewById(R.id.etNama);
        etDeadline = findViewById(R.id.etDeadline);
        btnSimpan = findViewById(R.id.btnSimpan);

        repo = new TugasRepository(this);

        if (getIntent().hasExtra("ID")) {
            idEdit = getIntent().getIntExtra("ID", -1);
            etMatkul.setText(getIntent().getStringExtra("MK"));
            etNama.setText(getIntent().getStringExtra("NM"));
            etDeadline.setText(getIntent().getStringExtra("DL"));
        }

        btnSimpan.setOnClickListener(v -> {
            if (idEdit == -1) {
                repo.insert(new Tugas(0,
                        etMatkul.getText().toString(),
                        etNama.getText().toString(),
                        etDeadline.getText().toString()));
            } else {
                repo.update(new Tugas(idEdit,
                        etMatkul.getText().toString(),
                        etNama.getText().toString(),
                        etDeadline.getText().toString()));
            }
            finish();
        });
    }
}