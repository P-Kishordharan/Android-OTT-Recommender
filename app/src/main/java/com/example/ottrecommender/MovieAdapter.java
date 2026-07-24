package com.example.ottrecommender;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.MovieViewHolder> {
    private List<Movie> movieList;

    public MovieAdapter(List<Movie> movieList) { this.movieList = movieList; }

    @NonNull
    @Override
    public MovieViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_movie, parent, false);
        return new MovieViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MovieViewHolder holder, int position) {
        Movie currentMovie = movieList.get(position);
        Context context = holder.itemView.getContext();

        holder.tvMovieName.setText(currentMovie.getTitle());
        holder.tvPlatformName.setText(currentMovie.getPlatform());

        String cleanPoster = currentMovie.getPosterName().toLowerCase().trim();
        int imageResId = context.getResources().getIdentifier(cleanPoster, "drawable", context.getPackageName());
        holder.ivMoviePoster.setImageResource(imageResId != 0 ? imageResId : android.R.drawable.ic_menu_gallery);

        holder.itemView.setOnClickListener(v -> {
            String url = currentMovie.getStreamUrl();
            if (url != null && !url.isEmpty()) {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                context.startActivity(intent);
            }
        });
    }

    @Override public int getItemCount() { return movieList.size(); }

    public static class MovieViewHolder extends RecyclerView.ViewHolder {
        ImageView ivMoviePoster; TextView tvMovieName, tvPlatformName;
        public MovieViewHolder(@NonNull View itemView) {
            super(itemView);
            ivMoviePoster = itemView.findViewById(R.id.ivMoviePoster);
            tvMovieName = itemView.findViewById(R.id.tvMovieName);
            tvPlatformName = itemView.findViewById(R.id.tvPlatformName);
        }
    }
}