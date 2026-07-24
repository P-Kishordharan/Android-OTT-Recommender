package com.example.ottrecommender;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class MainRowAdapter extends RecyclerView.Adapter<MainRowAdapter.RowViewHolder> {
    private List<RowCategory> rowList;
    private List<Movie> globalFullDatabaseList; // Tracks full global asset database

    public MainRowAdapter(List<RowCategory> rowList, List<Movie> globalFullDatabaseList) {
        this.rowList = rowList;
        this.globalFullDatabaseList = globalFullDatabaseList;
    }

    @NonNull
    @Override
    public RowViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_row, parent, false);
        return new RowViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RowViewHolder holder, int position) {
        RowCategory currentCategory = rowList.get(position);
        holder.tvRowTitle.setText(currentCategory.getRowTitle());
        Context context = holder.itemView.getContext();

        List<Movie> horizontalCategoryList = currentCategory.getMovieList();

        // Caps the home screen preview strictly at 10 items
        List<Movie> previewList = new ArrayList<>();
        int limit = Math.min(horizontalCategoryList.size(), 10);
        for (int i = 0; i < limit; i++) {
            previewList.add(horizontalCategoryList.get(i));
        }

        LinearLayoutManager horizontalManager = new LinearLayoutManager(context, LinearLayoutManager.HORIZONTAL, false);
        holder.rvHorizontal.setLayoutManager(horizontalManager);
        holder.rvHorizontal.setHasFixedSize(true);
        holder.rvHorizontal.setAdapter(new MovieAdapter(previewList));

        // When clicked, always bundles and launches the full global data list
        holder.btnViewMore.setOnClickListener(v -> {
            Intent intent = new Intent(context, ViewMoreActivity.class);
            intent.putExtra("CATEGORY_TITLE", "All Available Catalog Collections");
            intent.putExtra("FULL_MOVIE_LIST", (Serializable) globalFullDatabaseList);
            context.startActivity(intent);
        });
    }

    @Override public int getItemCount() { return rowList.size(); }

    public static class RowViewHolder extends RecyclerView.ViewHolder {
        TextView tvRowTitle, btnViewMore; RecyclerView rvHorizontal;
        public RowViewHolder(@NonNull View itemView) {
            super(itemView);
            tvRowTitle = itemView.findViewById(R.id.tvRowTitle);
            btnViewMore = itemView.findViewById(R.id.btnViewMore);
            rvHorizontal = itemView.findViewById(R.id.rvHorizontal);
        }
    }
}