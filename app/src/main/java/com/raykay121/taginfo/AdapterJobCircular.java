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
import com.google.android.gms.ads.rewarded.RewardedAd;

import java.util.ArrayList;
import java.util.List;

public class AdapterJobCircular extends RecyclerView.Adapter<AdapterJobCircular.ViewHolder> {



    List<ModelJobCircular> list = new ArrayList<ModelJobCircular>();

    public AdapterJobCircular(List<ModelJobCircular> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public AdapterJobCircular.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_layout_job_circular,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterJobCircular.ViewHolder holder, int position) {

        String uMinistry = list.get(position).getaMinistry();
        String uPost = list.get(position).getbPost();
        String uGrade = list.get(position).getcGrade();
        String uSalary = list.get(position).getdSalary();
        String uQualifications = list.get(position).geteQualifications();
        String uExperience = list.get(position).getfExperience();
        String uComment = list.get(position).getgComment();
        String uLastDate = list.get(position).gethLastDate();

        holder.setData(uMinistry, uPost, uGrade, uSalary, uQualifications, uExperience, uComment, uLastDate);
        setAnimation(holder.itemView);


    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {

        TextView ministryName, postName, grade, salary, qualifications, experience, comment, lastDate;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);

            ministryName = itemView.findViewById(R.id.ministryNameId);
            postName = itemView.findViewById(R.id.postNameId);
            grade = itemView.findViewById(R.id.gradeId);
            salary = itemView.findViewById(R.id.salaryId);
            qualifications = itemView.findViewById(R.id.educationQualificationsId);
            experience = itemView.findViewById(R.id.experienceId);
            comment = itemView.findViewById(R.id.commentId);
            lastDate = itemView.findViewById(R.id.lastdateId);
        }


        void setData(String uMinistryName, String uPostName, String uGrade, String uSalary, String uQualifications, String uExperience, String uComment, String uLastDate){
            ministryName.setText(uMinistryName);
            postName.setText(uPostName);
            grade.setText(uGrade);
            salary.setText(uSalary);
            qualifications.setText(uQualifications);
            experience.setText(uExperience);
            comment.setText(uComment);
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
