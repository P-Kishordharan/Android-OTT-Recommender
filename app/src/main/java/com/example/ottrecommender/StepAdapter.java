package com.example.ottrecommender;

import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import org.jspecify.annotations.NonNull;
import java.util.List;
public class StepAdapter extends RecyclerView.Adapter<StepAdapter.StepViewHolder> {
    private List<StepModel> steps;
    ImageView ivIcon;
    public StepAdapter(List<StepModel> steps)
    {this.steps = steps;}
    @NonNull
    @Override
    public StepViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType){
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_step, parent, false);
        return new StepViewHolder(view);
    }
    @Override
    public void onBindViewHolder(@androidx.annotation.NonNull StepAdapter.StepViewHolder holder, int position) {
         StepModel step = steps.get(position);
         holder.title.setText(step.getTitle());
         holder.desc.setText(step.getDescription());
         holder.ivIcon.setImageResource(step.getIconRes());
    }
    @Override
    public int getItemCount() {return steps.size();}
    static class StepViewHolder extends RecyclerView.ViewHolder{
        TextView title, desc;
        ImageView ivIcon;
        public  StepViewHolder(@NonNull View itemView){
            super(itemView);
            title = itemView.findViewById(R.id.tvTitle);
            desc = itemView.findViewById(R.id.tvDesc);
            ivIcon = itemView.findViewById(R.id.stepicon);
        }
    }
}


