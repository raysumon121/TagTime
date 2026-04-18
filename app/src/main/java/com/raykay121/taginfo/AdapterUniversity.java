package com.raykay121.taginfo;

import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class AdapterUniversity extends RecyclerView.Adapter<AdapterUniversity.ViewHolder> {

    List<ModelUniversity> uniTypeList;

    public AdapterUniversity(List<ModelUniversity> uniTypeList) {
        this.uniTypeList = uniTypeList;
    }

    @NonNull
    @Override
    public AdapterUniversity.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_university,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterUniversity.ViewHolder holder, int position) {

        String uniTypeName = uniTypeList.get(position).getUniType();
        holder.setData(uniTypeName, position);
        setAnimation(holder.itemView);

    }

    @Override
    public int getItemCount() {
        return uniTypeList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView uniType;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            uniType = itemView.findViewById(R.id.typeNameId);
        }

        void setData(String uniTypeName, int position){
            uniType.setText(uniTypeName);


            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {


                    int position = getAdapterPosition();
                    String string = uniTypeList.get(position).getUniType();

                    if (position != 7){
                        Intent intent = new Intent(itemView.getContext(), UniversityActivity.class);
                        intent.putExtra("UniversityTypeKey", uniTypeName);
                        itemView.getContext().startActivity(intent);
                    }
                    else {
                        //private universities information with tuition fees
                        Intent intent = new Intent(itemView.getContext(), PrivateUniversitiesActivity.class);
                        intent.putExtra("UniversityTypeKey", uniTypeName);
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
                .setDuration(4000)
                .start();
    }
}
