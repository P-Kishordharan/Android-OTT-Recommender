package com.example.ottrecommender;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import org.json.JSONArray;
import org.json.JSONObject;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class MainActivity3 extends AppCompatActivity {
    private LinearLayout filterHeader, filterSection;
    private ImageView ivfilterarrow;
    private boolean isfilterExpanded = false;

    private EditText etSearch;
    private TextView tvNoResults;
    private RecyclerView rvMovieGrid;
    private MainRowAdapter mainRowAdapter;

    private Spinner spinnerYear, spinnerGenre, spinnerActor, spinnerPlatform;

    private List<RowCategory> masterRowList = new ArrayList<>();
    private List<Movie> allMoviesDatabase = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main3);

        filterHeader = findViewById(R.id.filterHeader);
        filterSection = findViewById(R.id.filsec);
        ivfilterarrow = findViewById(R.id.ivfilterarrow);
        tvNoResults = findViewById(R.id.tvNoResults);
        etSearch = findViewById(R.id.etsearch);
        rvMovieGrid = findViewById(R.id.rvMovieGrid);

        filterHeader.setOnClickListener(view -> toggleFilters());

        spinnerYear = findViewById(R.id.spinner);
        setupSpinner(spinnerYear, getYearList());

        spinnerGenre = findViewById(R.id.spinnerGenre);
        setupSpinner(spinnerGenre, getGenreList());

        spinnerActor = findViewById(R.id.spinnerActor);
        setupSpinner(spinnerActor, getActorList());

        spinnerPlatform = findViewById(R.id.spinnerPlatform);
        setupSpinner(spinnerPlatform, getPlatformList());

        loadMoviesFromJSON();

        rvMovieGrid.setLayoutManager(new LinearLayoutManager(this, LinearLayoutManager.VERTICAL, false));
        buildDefaultThreeRows();

        // Pass the full global database list as a secondary parameter so "View More" always has access to all movies
        mainRowAdapter = new MainRowAdapter(masterRowList, allMoviesDatabase);
        rvMovieGrid.setAdapter(mainRowAdapter);

        etSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { applyMasterFilters(); }
            @Override public void afterTextChanged(Editable s) {}
        });

        AdapterView.OnItemSelectedListener spinnerListener = new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) { applyMasterFilters(); }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        };
        spinnerYear.setOnItemSelectedListener(spinnerListener);
        spinnerGenre.setOnItemSelectedListener(spinnerListener);
        spinnerActor.setOnItemSelectedListener(spinnerListener);
        spinnerPlatform.setOnItemSelectedListener(spinnerListener);
    }

    private void loadMoviesFromJSON() {
        allMoviesDatabase.clear();
        try {
            InputStream is = getAssets().open("movies.json");
            int size = is.available();
            byte[] buffer = new byte[size];
            is.read(buffer);
            is.close();

            String jsonString = new String(buffer, StandardCharsets.UTF_8);
            JSONArray jsonArray = new JSONArray(jsonString);

            for (int i = 0; i < jsonArray.length(); i++) {
                JSONObject obj = jsonArray.getJSONObject(i);
                allMoviesDatabase.add(new Movie(
                        obj.getString("title"), obj.getString("year"),
                        obj.getString("genre"), obj.getString("actor"),
                        obj.getString("posterName"), obj.getString("streamUrl"),
                        obj.getString("platform")
                ));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void buildDefaultThreeRows() {
        masterRowList.clear();
        List<Movie> trendingNowList = new ArrayList<>();
        List<Movie> actionThrillerList = new ArrayList<>();
        List<Movie> topRecommendationsList = new ArrayList<>();

        // Explicit filter loops to avoid duplicates across categories
        for (Movie m : allMoviesDatabase) {
            String title = m.getTitle();
            String genre = m.getGenre();

            // 1. Top Recommendations Row: Gets 6 specific, exclusive Tamil movies
            if (title.equals("Asuran") || title.equals("Soorarai Pottru") ||
                    title.equals("Master") || title.equals("Vikram") ||
                    title.equals("Jailer") || title.equals("Leo")) {
                topRecommendationsList.add(m);
                continue; // Skip so it doesn't duplicate into other categories
            }

            // 2. Trending Now Row: Sci-Fi, Drama, and select blockbusters
            if (genre.equalsIgnoreCase("Sci-Fi") || genre.equalsIgnoreCase("Drama") ||
                    title.equals("Inception") || title.equals("Interstellar") || title.equals("Sivaji")) {
                trendingNowList.add(m);
            }
            // 3. Action & Thriller Row: Suspense, Action, and Crime entries
            else if (genre.equalsIgnoreCase("Thriller") || genre.equalsIgnoreCase("Action") || genre.equalsIgnoreCase("Crime")) {
                actionThrillerList.add(m);
            }
        }

        masterRowList.add(new RowCategory("Trending Now", trendingNowList));
        masterRowList.add(new RowCategory("Action & Thriller", actionThrillerList));
        masterRowList.add(new RowCategory("Top Recommendations", topRecommendationsList));
    }

    private void applyMasterFilters() {
        String query = etSearch.getText().toString().trim().toLowerCase();
        String selectedYear = spinnerYear.getSelectedItem().toString();
        String selectedGenre = spinnerGenre.getSelectedItem().toString();
        String selectedActor = spinnerActor.getSelectedItem().toString();
        String selectedPlatform = spinnerPlatform.getSelectedItem().toString();

        List<Movie> filteredList = new ArrayList<>();

        for (Movie movie : allMoviesDatabase) {
            boolean matchesQuery = query.isEmpty() || movie.getTitle().toLowerCase().contains(query);
            boolean matchesYear = selectedYear.equals("Select Year") || movie.getYear().equals(selectedYear);
            boolean matchesGenre = selectedGenre.equals("Select Genre") || movie.getGenre().equalsIgnoreCase(selectedGenre);
            boolean matchesActor = selectedActor.equals("Select Actor") || movie.getActor().equalsIgnoreCase(selectedActor);
            boolean matchesPlatform = selectedPlatform.equals("Select Platform") || movie.getPlatform().equalsIgnoreCase(selectedPlatform);

            if (matchesQuery && matchesYear && matchesGenre && matchesActor && matchesPlatform) {
                filteredList.add(movie);
            }
        }

        if (filteredList.isEmpty()) {
            rvMovieGrid.setVisibility(View.GONE);
            tvNoResults.setVisibility(View.VISIBLE);
            tvNoResults.setText("No Results Found");
        } else {
            rvMovieGrid.setVisibility(View.VISIBLE);
            tvNoResults.setVisibility(View.GONE);

            masterRowList.clear();
            if (query.isEmpty() && selectedYear.equals("Select Year") && selectedGenre.equals("Select Genre") && selectedActor.equals("Select Actor") && selectedPlatform.equals("Select Platform")) {
                buildDefaultThreeRows();
            } else {
                masterRowList.add(new RowCategory("Search Results (" + filteredList.size() + ")", filteredList));
            }
            mainRowAdapter.notifyDataSetChanged();
        }
    }

    private void setupSpinner(Spinner spinner, List<String> items) {
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, items);
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner.setAdapter(adapter);
    }

    private List<String> getYearList() {
        List<String> years = new ArrayList<>(); years.add("Select Year");
        for (int i = 2026; i >= 1980; i--) years.add(String.valueOf(i));
        return years;
    }

    private List<String> getGenreList() {
        List<String> genres = new ArrayList<>(); genres.add("Select Genre");
        genres.add("Action"); genres.add("Thriller"); genres.add("Sci-Fi"); genres.add("Drama"); genres.add("Crime");
        return genres;
    }

    private List<String> getActorList() {
        List<String> actors = new ArrayList<>(); actors.add("Select Actor");
        actors.add("Vijay"); actors.add("Rajinikanth"); actors.add("Leonardo DiCaprio"); actors.add("Kamal Haasan");
        actors.add("Suriya"); actors.add("Brad Pitt"); actors.add("Vijay Sethupathi"); actors.add("Christian Bale");
        actors.add("Vikram"); actors.add("Hugh Jackman"); actors.add("Ajith Kumar"); actors.add("Dhanush");
        actors.add("Madhavan"); actors.add("Jayam Ravi"); actors.add("Vishnu Vishal");
        return actors;
    }

    private List<String> getPlatformList() {
        List<String> platforms = new ArrayList<>(); platforms.add("Select Platform");
        platforms.add("Netflix"); platforms.add("Amazon Prime"); platforms.add("Jio Hotstar"); platforms.add("Sun NXT");
        return platforms;
    }

    private void toggleFilters() {
        if (isfilterExpanded) {
            filterSection.setVisibility(View.GONE);
            ivfilterarrow.setRotation(360);
        } else {
            filterSection.setVisibility(View.VISIBLE);
            ivfilterarrow.setRotation(180);
        }
        isfilterExpanded = !isfilterExpanded;
    }
}