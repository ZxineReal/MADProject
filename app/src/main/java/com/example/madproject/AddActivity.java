package com.example.madproject;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class AddActivity extends AppCompatActivity {

    private EditText edtId, edtName, edtImage, edtDesc;
    private Spinner spnType;
    private Button btnSave, btnCancel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add);

        edtId    = findViewById(R.id.edtId);
        edtName  = findViewById(R.id.edtName);
        edtImage = findViewById(R.id.edtImage);
        edtDesc  = findViewById(R.id.edtDesc);
        spnType  = findViewById(R.id.spnType);
        btnSave  = findViewById(R.id.btnSave);
        btnCancel= findViewById(R.id.btnCancel);

        String[] types = getIntent().getStringArrayExtra("types");

        if (types != null) {
            ArrayAdapter<String> adapter = new ArrayAdapter<>(
                    this,
                    android.R.layout.simple_spinner_item,
                    types
            );
            adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
            spnType.setAdapter(adapter);
        }

        boolean isEdit = getIntent().getBooleanExtra("isEdit", false);
        if (isEdit) {
            edtId.setText(getIntent().getStringExtra("id"));
            edtName.setText(getIntent().getStringExtra("name"));
            edtImage.setText(getIntent().getStringExtra("image"));
            edtDesc.setText(getIntent().getStringExtra("desc"));

            int typeIndex = getIntent().getIntExtra("typeIndex", 0);
            spnType.setSelection(typeIndex);

            setTitle("Chỉnh sửa phụ kiện");
            btnSave.setText("Cập nhật");
        } else {
            setTitle("Thêm phụ kiện mới");
            btnSave.setText("Lưu");
        }

        btnSave.setOnClickListener(v -> {
            Intent intent = new Intent();

            intent.putExtra("id", edtId.getText().toString().trim());
            intent.putExtra("name", edtName.getText().toString().trim());
            intent.putExtra("image", edtImage.getText().toString().trim());
            intent.putExtra("desc", edtDesc.getText().toString().trim());
            intent.putExtra("typeIndex", spnType.getSelectedItemPosition());

            setResult(RESULT_OK, intent);
            finish();
        });

        btnCancel.setOnClickListener(v -> finish());
    }
}