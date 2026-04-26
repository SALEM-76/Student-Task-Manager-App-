package com.example.myapplicationareej;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class SearchActivity extends AppCompatActivity {

    EditText etSearch;
    Button btnSearch;
    RecyclerView recyclerView;

    DBHelper db;
    ArrayList<Task> list;
    TaskAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_search);

        etSearch = findViewById(R.id.etSearch);
        btnSearch = findViewById(R.id.btnSearch);
        recyclerView = findViewById(R.id.recyclerSearch);

        db = new DBHelper(this);
        list = new ArrayList<>();

        btnSearch.setOnClickListener(v -> {
            String keyword = etSearch.getText().toString();
            searchData(keyword);
        });
    }

    private void searchData(String keyword) {
        Cursor cursor = db.searchTask(keyword);
        list.clear();

        if (cursor.moveToFirst()) {
            do {
                list.add(new Task(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2)
                ));
            } while (cursor.moveToNext());
        }

        adapter = new TaskAdapter(list, db);
        recyclerView.setAdapter(adapter);
    }
}