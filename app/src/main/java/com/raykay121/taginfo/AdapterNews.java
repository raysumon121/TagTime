package com.raykay121.taginfo;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;

public class AdapterNews extends RecyclerView.Adapter<AdapterNews.ViewHolder> {

    List<ModelViewPager> list;

    public AdapterNews(List<ModelViewPager> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public AdapterNews.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_news_layout,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterNews.ViewHolder holder, int position) {

        String headString = list.get(position).getHeadLine();
        String headImageUrl = list.get(position).getHeadImage();
        String details = list.get(position).getDetails();
        holder.setData(headString, headImageUrl, details);

        setAnimation(holder.itemView);

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imageView;
        TextView headline;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imageView = itemView.findViewById(R.id.headlineImageId);
            headline = itemView.findViewById(R.id.headlineId);
        }

        void setData(String headLine, String imageUrl, String details){

            Glide.with(itemView.getContext()).load(imageUrl).placeholder(R.drawable.icon).into(imageView);
            headline.setText(headLine);
            
            
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {

                    Intent intent = new Intent(itemView.getContext(), NewsDetailsActivity.class);
                    intent.putExtra("headline", headLine);
                    intent.putExtra("imageLink", imageUrl);
                    intent.putExtra("details", details);
                    itemView.getContext().startActivity(intent);
                }
            });

        }

    }

    private void setAnimation(View viewToAnimate) {
        viewToAnimate.setTranslationX(1000); // Starting point off the screen to the right
        viewToAnimate.animate()
                .translationX(0) // End point at the original position
                .setInterpolator(new DecelerateInterpolator())
                .setDuration(500)
                .start();
    }
}
