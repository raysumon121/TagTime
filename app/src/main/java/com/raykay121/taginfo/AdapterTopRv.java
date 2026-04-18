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
import com.bumptech.glide.request.RequestOptions;

import java.util.ArrayList;
import java.util.List;

public class AdapterTopRv extends RecyclerView.Adapter<AdapterTopRv.ViewHolder> {


    List<ModelTopRV> list = new ArrayList<ModelTopRV>();

    String imageUrl;
    String catName;



    public AdapterTopRv(List<ModelTopRV> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public AdapterTopRv.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.top_rv_layout, parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterTopRv.ViewHolder holder, int position) {

        imageUrl = list.get(position).getTopImage();
        catName = list.get(position).getTopCat();

        holder.setData(imageUrl, catName);

        setAnimation(holder.itemView);

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        ImageView topImage;
        TextView topName0;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            topImage = itemView.findViewById(R.id.topImageId);
            topName0 = itemView.findViewById(R.id.topNameId);
        }

        void setData(String topUrl, String topName){

            Glide.with(itemView.getContext()).load(topUrl).placeholder(R.drawable.icon).apply(RequestOptions.circleCropTransform()).into(topImage);
            topName0.setText(topName);

            itemView.setOnClickListener(new View.OnClickListener() {

                int position = getAdapterPosition();
                String clickedItem = list.get(position).getTopCat();

                @Override
                public void onClick(View v) {
                    if (position == 0){
                        Intent intent = new Intent(itemView.getContext(), TopPersonActivity.class);
                        intent.putExtra("topPersonName", topName);
                        itemView.getContext().startActivity(intent);
                    }

                    if (position == 1){
                        Intent intent = new Intent(itemView.getContext(), TopRichActivity.class);
                        intent.putExtra("topRich", topName);
                        itemView.getContext().startActivity(intent);
                    }
                    if (position == 2){
                        Intent intent = new Intent(itemView.getContext(), JobActivity.class);
                        intent.putExtra("jobCircular", topName);
                        itemView.getContext().startActivity(intent);
                    }
                    if (position == 3){
                        Intent intent = new Intent(itemView.getContext(), ScholarshipActivity.class);
                        intent.putExtra("scholarship", topName);
                        itemView.getContext().startActivity(intent);
                    }

                }
            });

        }

    }


    private void setAnimation(View viewToAnimate) {
        viewToAnimate.setTranslationX(1000); // Starting point off the screen to the right
        viewToAnimate.animate()
                .translationX(0) // End point at the original position
                .setInterpolator(new DecelerateInterpolator())
                .setDuration(2000)
                .start();
    }
}
