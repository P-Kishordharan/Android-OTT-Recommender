package com.example.ottrecommender;

import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class ViewMoreActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_view_more);

        String title = getIntent().getStringExtra("CATEGORY_TITLE");
        List<Movie> fullMovieList = (List<Movie>) getIntent().getSerializableExtra("FULL_MOVIE_LIST");

        TextView tvGridTitle = findViewById(R.id.tvGridTitle);
        tvGridTitle.setText(title);

        RecyclerView rvVerticalGrid = findViewById(R.id.rvVerticalGrid);
        rvVerticalGrid.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        rvVerticalGrid.setHasFixedSize(true);

        // Segmenting our 41 total movies into 4 clean horizontal rows (10, 10, 10, 11)
        List<RowCategory> viewMoreRowsList = new ArrayList<>();
        List<Movie> part1 = new ArrayList<>();
        List<Movie> part2 = new ArrayList<>();
        List<Movie> part3 = new ArrayList<>();
        List<Movie> part4 = new ArrayList<>();

        if (fullMovieList != null) {
            for (int i = 0; i < fullMovieList.size(); i++) {
                if (i < 10) part1.add(fullMovieList.get(i));         // 0 to 9 (10 movies)
                else if (i < 20) part2.add(fullMovieList.get(i));    // 10 to 19 (10 movies)
                else if (i < 30) part3.add(fullMovieList.get(i));    // 20 to 29 (10 movies)
                else part4.add(fullMovieList.get(i));                // 30 to 40 (11 movies)
            }
        }

        // Add segmented data pools to the view framework row collector list
        viewMoreRowsList.add(new RowCategory("Blockbuster Hits - Part I", part1));
        viewMoreRowsList.add(new RowCategory("Blockbuster Hits - Part II", part2));
        viewMoreRowsList.add(new RowCategory("Top Curated Classics", part3));
        viewMoreRowsList.add(new RowCategory("Extended Collector Specials", part4));

        // Attach our new row layout adapter
        ViewMoreRowAdapter rowAdapter = new ViewMoreRowAdapter(viewMoreRowsList);
        rvVerticalGrid.setAdapter(rowAdapter);
    }
}