package com.example.daftartugasmahasiswaapp.Ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.daftartugasmahasiswaapp.R;
import com.example.daftartugasmahasiswaapp.model.Tugas;
import com.example.daftartugasmahasiswaapp.repository.TugasRepository;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    ListView listView;
    Button btnAdd;
    TugasRepository repo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        listView = findViewById(R.id.listView);
        btnAdd = findViewById(R.id.btnAdd);

        repo = new TugasRepository(this);
        loadData();

        // TAMBAH DATA
        btnAdd.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, AddEditActivity.class))
        );

        // EDIT DATA (KLIK)
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Tugas t = repo.getAll().get(position);

            Intent i = new Intent(MainActivity.this, AddEditActivity.class);
            i.putExtra("ID", t.getId());
            i.putExtra("MK", t.getMataKuliah());
            i.putExtra("NM", t.getNamaTugas());
            i.putExtra("DL", t.getDeadline());
            startActivity(i);
        });

        // DELETE DATA (TEKAN LAMA + KONFIRMASI)
        listView.setOnItemLongClickListener((parent, view, position, id) -> {

            Tugas t = repo.getAll().get(position);

            new AlertDialog.Builder(MainActivity.this)
                    .setTitle("Konfirmasi Hapus")
                    .setMessage("Yakin ingin menghapus tugas ini?\n\n" + t.getNamaTugas())
                    .setPositiveButton("HAPUS", (dialog, which) -> {
                        repo.delete(t.getId());
                        loadData();
                    })
                    .setNegativeButton("BATAL", (dialog, which) -> dialog.dismiss())
                    .show();

            return true;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadData();
    }

    private void loadData() {
        ArrayList<String> tampil = new ArrayList<>();
        for (Tugas t : repo.getAll()) {
            tampil.add(
                    t.getMataKuliah() + " | " +
                            t.getNamaTugas() + " | " +
                            t.getDeadline()
            );
        }

        listView.setAdapter(new ArrayAdapter<>(
                this,
                android.R.layout.simple_list_item_1,
                tampil
        ));
    }
}