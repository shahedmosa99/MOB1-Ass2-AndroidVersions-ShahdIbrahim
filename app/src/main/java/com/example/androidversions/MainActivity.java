package com.example.androidversions;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.example.androidversions.databinding.ActivityMainBinding;

import java.util.ArrayList;
import java.util.Collections;

public class MainActivity extends AppCompatActivity {

    public static ActivityMainBinding mainBinding;

    private ArrayList<AndroidVersion> versionList = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        mainBinding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(mainBinding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        versionList.add(new AndroidVersion(R.drawable.donut, "Donut", "1.6"));
        versionList.add(new AndroidVersion(R.drawable.eclair, "Eclair", "2.0 - 2.1"));
        versionList.add(new AndroidVersion(R.drawable.froyo, "Froyo", "2.2 - 2.2.3"));
        versionList.add(new AndroidVersion(R.drawable.gingerbread, "Gingerbread", "2.3 - 2.3.7"));
        versionList.add(new AndroidVersion(R.drawable.honeycomb, "Honeycomb", "3.0 - 3.2.6"));
        versionList.add(new AndroidVersion(R.drawable.ice_cream_sandwich, "Ice Cream Sandwich", "4.0 - 4.0.4"));
        versionList.add(new AndroidVersion(R.drawable.jelly_bean, "Jelly Bean", "4.1 - 4.3.1"));
        versionList.add(new AndroidVersion(R.drawable.kitkat, "KitKat", "4.4 - 4.4.4"));
        versionList.add(new AndroidVersion(R.drawable.lollipop, "Lollipop", "5.0 - 5.1.1"));
        versionList.add(new AndroidVersion(R.drawable.marshmallow, "Marshmallow", "6.0 - 6.0.1"));
        versionList.add(new AndroidVersion(R.drawable.nougat, "Nougat", "7.0 - 7.1.2"));
        versionList.add(new AndroidVersion(R.drawable.oreo, "Oreo", "8.0 - 8.1"));

        VersionAdapter adapter = new VersionAdapter(this, versionList);
        mainBinding.recyclerView.setAdapter(adapter);
        mainBinding.recyclerView.setLayoutManager(new LinearLayoutManager(this));

        mainBinding.sortButton.setOnClickListener(view -> {
            Collections.sort(versionList, (a, b) -> b.version.compareTo(a.version));
            adapter.notifyDataSetChanged();
            mainBinding.recyclerView.smoothScrollToPosition(0);
        });
    }
}
