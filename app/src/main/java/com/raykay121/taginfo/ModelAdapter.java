package com.raykay121.taginfo;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class ModelAdapter extends RecyclerView.Adapter<ModelAdapter.ViewHolder> {

    List<ModelList> modelList;

    public ModelAdapter(List<ModelList> modelList) {
        this.modelList = modelList;
    }

    @NonNull
    @Override
    public ModelAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_model, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ModelAdapter.ViewHolder holder, int position) {

        String itemIconLink = modelList.get(position).getCatIconLink();
        String itemNames = modelList.get(position).getCatName();

        holder.setCatData(itemNames, itemIconLink, position);

        Animation animation = AnimationUtils.loadAnimation(holder.itemImage.getContext(), R.anim.float_in);
        holder.itemView.startAnimation(animation);

    }

    @Override
    public int getItemCount() {
        return modelList.size();
    }
    public class ViewHolder extends RecyclerView.ViewHolder {

        ImageView itemImage;
        TextView itemName;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            itemImage = itemView.findViewById(R.id.topImageId);
            itemName = itemView.findViewById(R.id.topNameId);
        }

        private void setCatData(final String categoryName, final String cetIconLink, int position){

            Glide.with(itemView.getContext()).load(cetIconLink).placeholder(R.drawable.icon).into(itemImage);
            itemName.setText(categoryName);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(itemView.getContext(), MinisterActivity.class);
                    intent.putExtra("CategoryName", categoryName);
                    itemView.getContext().startActivity(intent);
                }
            });

        }
    }



}
