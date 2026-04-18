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
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.AdView;

import java.util.List;

public class AdapterMinister extends RecyclerView.Adapter<AdapterMinister.ViewHolder> {
    List<ModelMinister> ministerList;

    public AdapterMinister(List<ModelMinister> ministerList) {
        this.ministerList = ministerList;
    }

    @NonNull
    @Override
    public AdapterMinister.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_minister,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterMinister.ViewHolder holder, int position) {

        String photoLink = ministerList.get(position).getMinisterPhotoLink();
        String nameOfMinister = ministerList.get(position).getMinisterName();
        String designationOfMinister = ministerList.get(position).getMinisterDesignation();
        String placeOfMinister = ministerList.get(position).getMinisterPlace();
        String members = ministerList.get(position).getMembers();

        holder.setInfo(photoLink, nameOfMinister, designationOfMinister, placeOfMinister, position, members);

        setAnimation(holder.itemView);


    }

    @Override
    public int getItemCount() {
        return ministerList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder{

        ImageView ministerPhoto;
        TextView ministerName, ministerDesignation, ministerPlace;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            ministerPhoto = itemView.findViewById(R.id.universityLogoId);
            ministerName = itemView.findViewById(R.id.universityNameId);
            ministerDesignation = itemView.findViewById(R.id.countryRankId);
            ministerPlace = itemView.findViewById(R.id.worldRankId);
        }
        void setInfo(String mpPhotoLink, String mpName, String mpDesignation, String mpPlace , int position, String members){


            Glide.with(itemView.getContext()).load(mpPhotoLink).into(ministerPhoto);
            ministerName.setText(mpName);
            ministerDesignation.setText(mpDesignation);
            ministerPlace.setText(mpPlace);

            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    Intent intent = new Intent(itemView.getContext(), MinisterInfoActivity.class);
                    intent.putExtra("ministerInfoKey", mpName);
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
