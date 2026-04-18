package com.raykay121.taginfo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;

import java.util.ArrayList;
import java.util.List;

public class AdapterScholarship extends RecyclerView.Adapter<AdapterScholarship.ViewHolder> {

    List<ModelScholarship> list = new ArrayList<ModelScholarship>();

    public AdapterScholarship(List<ModelScholarship> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public AdapterScholarship.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_layout_scholarship,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterScholarship.ViewHolder holder, int position) {
        String uScholarship = list.get(position).getaScholarshipName();
        String uUniversity = list.get(position).getbUniversityName();
        String uDepartment = list.get(position).getcDepartment();
        String uCourse = list.get(position).getdCourse();
        String uStipend = list.get(position).geteStipend();
        String uAwardNumber = list.get(position).getfAwardNumber();
        String uEligibility = list.get(position).getgEligibility();
        String uLastDate = list.get(position).gethLastDate();

        holder.setData(uScholarship, uUniversity, uDepartment, uCourse, uStipend, uAwardNumber, uEligibility, uLastDate);
        setAnimation(holder.itemView);
        //holder.loadAds();

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView scholarshipName, scholarshipUniversity, scholarshipDepartment, course, stipend, awardNumber, eligibility, lastDate;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            scholarshipName = itemView.findViewById(R.id.scholarshipNameId);
            scholarshipUniversity = itemView.findViewById(R.id.scholarshipUniversityNameId);
            scholarshipDepartment = itemView.findViewById(R.id.scholarshipDepartmentId);
            course = itemView.findViewById(R.id.scholarshipCourseLevelId);
            stipend = itemView.findViewById(R.id.stipendId);
            awardNumber = itemView.findViewById(R.id.numberOfAwardId);
            eligibility = itemView.findViewById(R.id.eligibilityId);
            lastDate = itemView.findViewById(R.id.scholarshipLastDateId);
        }

        void setData(String uScholarshipName, String uUniversityName, String uDepartment, String uCourse, String uStipend, String uAwardNumber, String uEligibility, String uLastDate){

            scholarshipName.setText(uScholarshipName);
            scholarshipUniversity.setText(uUniversityName);
            scholarshipDepartment.setText(uDepartment);
            course.setText(uCourse);
            stipend.setText(uStipend);
            awardNumber.setText(uAwardNumber);
            eligibility.setText(uEligibility);
            lastDate.setText(uLastDate);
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
