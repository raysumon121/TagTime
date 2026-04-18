package com.raykay121.taginfo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;

import java.util.ArrayList;
import java.util.List;

public class AdapterTopRich extends RecyclerView.Adapter<AdapterTopRich.ViewHolder> {

    List<ModelTopRich> list = new ArrayList<ModelTopRich>();

    public AdapterTopRich(List<ModelTopRich> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public AdapterTopRich.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_layout_top_rich,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterTopRich.ViewHolder holder, int position) {

        String uPosition = list.get(position).getaPosition();
        String uName = list.get(position).getbName();
        String uWorth = list.get(position).getcWorth();
        String uAge = list.get(position).getdAge();
        String uSource = list.get(position).geteSource();
        String uSummary = list.get(position).getfSummary();
        String uUrl = list.get(position).getgImage();

        holder.setData(uPosition, uName, uWorth, uAge, uSource, uSummary, uUrl);
        setAnimation(holder.itemView);

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imageView;
        TextView position, name, worth, age, source, summary;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imageView = itemView.findViewById(R.id.topRichImageId);
            position = itemView.findViewById(R.id.topRichPositionId);
            name = itemView.findViewById(R.id.topRichNameId);
            worth = itemView.findViewById(R.id.worthId);
            age = itemView.findViewById(R.id.ageId);
            source = itemView.findViewById(R.id.sourceId);
            summary = itemView.findViewById(R.id.topRichSummaryId);
        }

        void setData(String pPosition, String pName, String pWorth, String pAge, String pSource, String pSummary, String pUrl){
            Glide.with(itemView.getContext()).load(pUrl).placeholder(R.drawable.icon).into(imageView);
            position.setText(pPosition);
            name.setText(pName);
            worth.setText(pWorth);
            age.setText(pAge);
            source.setText(pSource);
            summary.setText(pSummary);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (summary.getVisibility() == View.VISIBLE) {
                        summary.setVisibility(View.GONE);
                    } else {
                        summary.setVisibility(View.VISIBLE);
                        setAnimation(summary);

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
                .setDuration(500)
                .start();
    }
}
