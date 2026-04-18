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

public class AdapterTopPerson extends RecyclerView.Adapter<AdapterTopPerson.ViewHolder> {

    List<ModelTopPerson> list = new ArrayList<ModelTopPerson>();

    public AdapterTopPerson(List<ModelTopPerson> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public AdapterTopPerson.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_layout_top_person,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterTopPerson.ViewHolder holder, int position) {

        String fPosition = list.get(position).getaPosition();
        String fName = list.get(position).getbName();
        String fUrl = list.get(position).getcImage();
        String fDesignation = list.get(position).getdDesignation();
        String fSummary = list.get(position).geteSummary();

        holder.setData(fPosition, fName, fUrl, fDesignation, fSummary);
        setAnimation(holder.itemView);
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        ImageView imageView;
        TextView position, personName, personDesignation, personSummary;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            imageView = itemView.findViewById(R.id.topPersonImageId);
            position = itemView.findViewById(R.id.topPersonPositionId);
            personName = itemView.findViewById(R.id.topPersonNameId);
            personDesignation = itemView.findViewById(R.id.topPersonDesignationId);
            personSummary = itemView.findViewById(R.id.topPersonSummaryId);

        }

        void setData(String pPosition, String pName, String pImage, String pDesignation, String pSummary){

            Glide.with(itemView.getContext()).load(pImage).placeholder(R.drawable.icon).into(imageView);
            position.setText(pPosition);
            personName.setText(pName);
            personDesignation.setText(pDesignation);
            personSummary.setText(pSummary);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (personSummary.getVisibility() == View.VISIBLE){
                        personSummary.setVisibility(View.GONE);

                    }else {
                        personSummary.setVisibility(View.VISIBLE);
                        setAnimation(personSummary);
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
