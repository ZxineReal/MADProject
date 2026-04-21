package com.example.madproject;

import android.content.Intent;
import android.os.Bundle;
import android.widget.*;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.*;

import java.util.*;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    ListView listTop;
    Spinner spnFilter;
    Button btnAdd, btnManageType;

    public static List<PhoneType> typeList = new ArrayList<>();
    List<Accessory> list;

    AccessoryAdapter adapter;

    int editPosition = -1;

    ActivityResultLauncher<Intent> launcher =
            registerForActivityResult(
                    new ActivityResultContracts.StartActivityForResult(),
                    result -> {
                        if (result.getResultCode() == RESULT_OK) {
                            Intent data = result.getData();

                            String id = data.getStringExtra("id");
                            String name = data.getStringExtra("name");
                            String image = data.getStringExtra("image");
                            String desc = data.getStringExtra("desc");
                            int typeIndex = data.getIntExtra("typeIndex", 0);

                            PhoneType type = typeList.get(typeIndex);

                            if (editPosition == -1) {
                                list.add(new Accessory(id, name, image, desc, type));
                            } else {
                                list.set(editPosition, new Accessory(id, name, image, desc, type));
                                editPosition = -1;
                            }

                            adapter.notifyDataSetChanged();
                            showTop();
                        }
                    });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        listTop = findViewById(R.id.listTop);
        spnFilter = findViewById(R.id.spnFilter);
        btnAdd = findViewById(R.id.btnAdd);
        btnManageType = findViewById(R.id.btnManageType);

        list = new ArrayList<>();

        if (typeList.isEmpty()) {
            typeList.add(new PhoneType("1", "Samsung", "", "Samsung"));
            typeList.add(new PhoneType("2", "iPhone", "", "Apple"));
        }

        list.add(new Accessory("1", "Ốp lưng", "", "Chống sốc", typeList.get(0)));
        list.add(new Accessory("2", "Tai nghe", "", "Nghe nhạc", typeList.get(1)));

        adapter = new AccessoryAdapter(this, list, this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        loadFilter();
        showTop();

        btnAdd.setOnClickListener(v -> {
            editPosition = -1;
            Intent intent = new Intent(this, AddActivity.class);
            intent.putExtra("types", getTypeNames());
            launcher.launch(intent);
        });

        btnManageType.setOnClickListener(v -> {
            startActivity(new Intent(this, PhoneTypeActivity.class));
        });

        spnFilter.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, android.view.View view, int position, long id) {
                filterData(position);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {}
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadFilter();
    }

    public void editAccessory(int position) {
        editPosition = position;
        Accessory a = list.get(position);

        Intent intent = new Intent(this, AddActivity.class);
        intent.putExtra("types", getTypeNames());

        intent.putExtra("id", a.id);
        intent.putExtra("name", a.name);
        intent.putExtra("image", a.image);
        intent.putExtra("desc", a.description);

        int typeIndex = 0;
        for (int i = 0; i < typeList.size(); i++) {
            if (typeList.get(i).id.equals(a.type.id)) {
                typeIndex = i;
                break;
            }
        }
        intent.putExtra("typeIndex", typeIndex);
        intent.putExtra("isEdit", true);

        launcher.launch(intent);
    }

    private void loadFilter() {
        List<String> names = new ArrayList<>();
        names.add("Tất cả");

        for (PhoneType t : typeList) {
            names.add(t.name);
        }

        spnFilter.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_spinner_item, names));
    }

    private void filterData(int position) {
        List<Accessory> displayList;
        if (position == 0) {
            displayList = list;
        } else {
            String selected = typeList.get(position - 1).name;
            displayList = new ArrayList<>();
            for (Accessory a : list) {
                if (a.type.name.equals(selected)) {
                    displayList.add(a);
                }
            }
        }

        AccessoryAdapter filteredAdapter = new AccessoryAdapter(this, displayList, this);
        recyclerView.setAdapter(filteredAdapter);
    }

    private String[] getTypeNames() {
        String[] arr = new String[typeList.size()];
        for (int i = 0; i < typeList.size(); i++) {
            arr[i] = typeList.get(i).name;
        }
        return arr;
    }

    public void showTop() {
        Map<String, Integer> map = new HashMap<>();

        for (Accessory a : list) {
            String brand = a.type.brand;
            map.put(brand, map.getOrDefault(brand, 0) + 1);
        }

        List<Map.Entry<String, Integer>> sorted = new ArrayList<>(map.entrySet());
        sorted.sort((a, b) -> b.getValue() - a.getValue());

        List<String> result = new ArrayList<>();

        for (int i = 0; i < Math.min(5, sorted.size()); i++) {
            result.add(sorted.get(i).getKey() + " - " + sorted.get(i).getValue());
        }

        listTop.setAdapter(new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, result));
    }
}