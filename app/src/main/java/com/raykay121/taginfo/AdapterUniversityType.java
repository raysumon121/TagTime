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

public class AdapterUniversityType extends RecyclerView.Adapter<AdapterUniversityType.ViewHolder> {


    List<ModelUniversityType> list = new ArrayList();

    public AdapterUniversityType(List<ModelUniversityType> list) {
        this.list = list;
    }

    AdView adView;

    @NonNull
    @Override
    public AdapterUniversityType.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_layout_university,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterUniversityType.ViewHolder holder, int position) {

        String logo = list.get(position).getLogoUrl();
        String name = list.get(position).getuName();
        String cRank = list.get(position).getcRank();
        String wRank = list.get(position).getwRank();
        String pAdmission = list.get(position).getAdmissionInfo();

        holder.setData(logo, name, cRank, wRank, pAdmission);
        setAnimation(holder.itemView);
        holder.loadAds();

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        ImageView logo;
        TextView universityName, countryRank, worldRank, admission;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            logo = itemView.findViewById(R.id.universityLogoId);
            universityName = itemView.findViewById(R.id.universityNameId);
            countryRank = itemView.findViewById(R.id.countryRankId);
            worldRank = itemView.findViewById(R.id.worldRankId);
            admission = itemView.findViewById(R.id.admissionId);

            adView = itemView.findViewById(R.id.adViewPublicUniversity);
        }

        void setData(String urlLogo, String name, String cRank, String wRank, String admissionInformation){

            Glide.with(itemView.getContext()).load(urlLogo).placeholder(R.drawable.icon).into(logo);
            universityName.setText(name);
            countryRank.setText(cRank);
            worldRank.setText(wRank);
            admission.setText(admissionInformation);

            loadAds();
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (admission.getVisibility() == View.VISIBLE && adView.getVisibility() == View.VISIBLE) {
                        admission.setVisibility(View.GONE);
                        adView.setVisibility(View.GONE);
                    } else {
                        admission.setVisibility(View.VISIBLE);
                        adView.setVisibility(View.VISIBLE);
                        setAnimation(admission);
                        setAnimationRe(adView);
                    }
                }
            });

        }



        void loadAds(){
            AdRequest adRequest = new AdRequest.Builder().build();
            adView.loadAd(adRequest);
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

    private void setAnimationRe(View viewToAnimate) {
        viewToAnimate.setTranslationX(-1000); // Starting point off the screen to the right
        viewToAnimate.animate()
                .translationX(0) // End point at the original position
                .setInterpolator(new DecelerateInterpolator())
                .setDuration(500)
                .start();
    }
}
