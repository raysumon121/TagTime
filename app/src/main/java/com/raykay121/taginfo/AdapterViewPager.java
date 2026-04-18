package com.raykay121.taginfo;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.List;
import java.util.Timer;

public class AdapterViewPager extends RecyclerView.Adapter<AdapterViewPager.ViewHolder> {

    List<ModelViewPager> list;
    int currentPosition = 0;
    Timer timer;


    public AdapterViewPager(List<ModelViewPager> list) {
        this.list = list;
    }



    @NonNull
    @Override
    public AdapterViewPager.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.view_pager_layout,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterViewPager.ViewHolder holder, int position) {

        String imageUrl = list.get(position).getHeadImage();
        String headline = list.get(position).getHeadLine();

        holder.setData(imageUrl, headline);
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

            imageView = itemView.findViewById(R.id.viewPagerImageId);
            headline = itemView.findViewById(R.id.viewPagerTextId);
        }

        void setData(String imageUrl, String headLing){

            Glide.with(itemView.getContext()).load(imageUrl).placeholder(R.drawable.icon).into(imageView);
            headline.setText(headLing);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(itemView.getContext(), NewsActivity.class);
                    itemView.getContext().startActivity(intent);
                }
            });
        }
    }
}
