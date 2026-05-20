package com.example.recyclerview;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {
    private RecyclerView recyclerView;
    private ProductAdapter adapter;
    private List<Product> productList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        productList = new ArrayList<>();
        loadProducts();

        adapter = new ProductAdapter(this, productList);
        recyclerView.setAdapter(adapter);
    }

    private void loadProducts() {
        productList.add(new Product("iPhone 15", 25000000, R.drawable.ic_phone, "Điện thoại thông minh"));
        productList.add(new Product("Samsung Galaxy S24", 22000000, R.drawable.ic_phone, "Điện thoại cao cấp"));
        productList.add(new Product("Laptop Dell XPS", 35000000, R.drawable.ic_laptop, "Máy tính xách tay"));
        productList.add(new Product("Tai nghe Sony", 5000000, R.drawable.ic_headphone, "Tai nghe chất lượng cao"));
        productList.add(new Product("iPad Pro", 20000000, R.drawable.ic_tablet, "Máy tính bảng Apple"));
        productList.add(new Product("Apple Watch", 8000000, R.drawable.ic_watch, "Đồng hồ thông minh"));
    }
}
