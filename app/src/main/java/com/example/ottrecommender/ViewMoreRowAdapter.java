package com.example.ottrecommender;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ViewMoreRowAdapter extends RecyclerView.Adapter<ViewMoreRowAdapter.RowViewHolder> {
    private List<RowCategory> viewMoreRows;

    public ViewMoreRowAdapter(List<RowCategory> viewMoreRows) {
        this.viewMoreRows = viewMoreRows;
    }

    @NonNull
    @Override
    public RowViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_row, parent, false);
        return new RowViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull RowViewHolder holder, int position) {
        RowCategory currentCategory = viewMoreRows.get(position);
        holder.tvRowTitle.setText(currentCategory.getRowTitle());

        // Hide the "View More" button since we are already on the detailed subpage
        holder.btnViewMore.setVisibility(View.GONE);

        // Enforce the smooth horizontal sliding row format for this row
        holder.rvHorizontal.setLayoutManager(new LinearLayoutManager(holder.itemView.getContext(), LinearLayoutManager.HORIZONTAL, false));
        holder.rvHorizontal.setHasFixedSize(true);
        holder.rvHorizontal.setAdapter(new MovieAdapter(currentCategory.getMovieList()));
    }

    @Override public int getItemCount() { return viewMoreRows.size(); }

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