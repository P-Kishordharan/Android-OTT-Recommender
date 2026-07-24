package com.example.ottrecommender;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.ExtendedFloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


            RecyclerView rv = findViewById(R.id.rvSteps);
            rv.setLayoutManager(new LinearLayoutManager(this));

            List<StepModel> data = new ArrayList<>();
            data.add(new StepModel("Choose Your Format","Decide whether you are in the mood for a full-length movie or a web series.",R.drawable.ic_format));
            data.add(new StepModel("Apply Custom Filters","Narrow down your options by selecting your preferred geners,release years,or favorite actors.",R.drawable.ic_filter));
            data.add(new StepModel("Browse Tailored Results","Explore a focused list of recommendations that match your exact search criteria.",R.drawable.ic_browse));
            data.add(new StepModel("Pick Your Favorite","Tap on any title from results to choose what you want to watch.",R.drawable.ic_touch));
            data.add(new StepModel("Watch Instantly","Launch directly into the specific OTT app to start playing your title immediately.",R.drawable.ic_play));

            StepAdapter adapter = new StepAdapter(data);
            rv.setAdapter(adapter);
        ExtendedFloatingActionButton btnBack=findViewById(R.id.btnBack);
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                finish();
            }
        });


    }
}