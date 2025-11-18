package com.blackmamba.myexpensetrackerelvin;


import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import java.util.ArrayList;

public class AddExpenseActivity extends AppCompatActivity {

    private EditText edtName, edtAmount, edtCategory, edtDate;
    private Button btnSave, btnDelete;

    private SharedPrefManager pref;
    private ArrayList<ExpenseModel> list;

    private int editIndex = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_expense);

        pref = new SharedPrefManager(this);
        list = pref.loadData();

        edtName = findViewById(R.id.edtName);
        edtAmount = findViewById(R.id.edtAmount);
        edtCategory = findViewById(R.id.edtCategory);
        edtDate = findViewById(R.id.edtDate);
        btnSave = findViewById(R.id.btnSave);
        btnDelete = findViewById(R.id.btnDelete);

        // cek mode edit
        editIndex = getIntent().getIntExtra("editIndex", -1);

        if (editIndex != -1) {
            ExpenseModel e = list.get(editIndex);
            edtName.setText(e.getName());
            edtAmount.setText(String.valueOf(e.getAmount()));
            edtCategory.setText(e.getCategory());
            edtDate.setText(e.getDate());
            btnDelete.setEnabled(true);
        } else {
            btnDelete.setEnabled(false);
        }

        // Simpan data
        btnSave.setOnClickListener(v -> {
            String name = edtName.getText().toString();
            int amount = Integer.parseInt(edtAmount.getText().toString());
            String category = edtCategory.getText().toString();
            String date = edtDate.getText().toString();

            if (editIndex == -1) {
                // tambah
                list.add(new ExpenseModel(name, amount, category, date));
            } else {
                // edit
                ExpenseModel e = list.get(editIndex);
                e.setName(name);
                e.setAmount(amount);
                e.setCategory(category);
                e.setDate(date);
            }

            pref.saveData(list);
            finish();
        });

        // Hapus data
        btnDelete.setOnClickListener(v -> {
            if (editIndex != -1) {
                list.remove(editIndex);
                pref.saveData(list);
            }
            finish();
        });
    }
}