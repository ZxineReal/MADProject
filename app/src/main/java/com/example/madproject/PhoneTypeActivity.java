package com.example.madproject;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;

public class PhoneTypeActivity extends AppCompatActivity {

    RecyclerView rv;
    Button btnAdd, btnBack;

    PhoneTypeAdapter adapter;

    int editPos = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_phone_type);

        rv = findViewById(R.id.recyclerView);
        btnAdd = findViewById(R.id.btnAdd);
        btnBack = findViewById(R.id.btnBack);

        adapter = new PhoneTypeAdapter(MainActivity.typeList, this);

        rv.setLayoutManager(new LinearLayoutManager(this));
        rv.setAdapter(adapter);

        btnAdd.setOnClickListener(v -> showDialog());
        btnBack.setOnClickListener(v -> finish());
    }

    public void edit(int pos) {
        editPos = pos;
        showDialog();
    }

    private void showDialog() {
        EditText edt = new EditText(this);

        new android.app.AlertDialog.Builder(this)
                .setTitle(editPos == -1 ? "Thêm hãng mới" : "Sửa hãng")
                .setView(edt)
                .setPositiveButton("OK", (d, w) -> {
                    String name = edt.getText().toString().trim();
                    if (name.isEmpty()) return;

                    if (editPos == -1) {
                        // Thêm mới
                        String newId = String.valueOf(MainActivity.typeList.size() + 1);
                        MainActivity.typeList.add(new PhoneType(newId, name, "", name));
                    } else {
                        // Sửa
                        PhoneType old = MainActivity.typeList.get(editPos);
                        MainActivity.typeList.set(editPos, new PhoneType(old.id, name, old.description, name));
                        editPos = -1;
                    }

                    adapter.notifyDataSetChanged();
                })
                .setNegativeButton("Huỷ", null)
                .show();
    }
}