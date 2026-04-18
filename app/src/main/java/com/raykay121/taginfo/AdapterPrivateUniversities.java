package com.raykay121.taginfo;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;
import android.widget.TableLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.bumptech.glide.request.RequestOptions;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;

import java.util.ArrayList;
import java.util.List;

public class AdapterPrivateUniversities extends RecyclerView.Adapter<AdapterPrivateUniversities.ViewHolder> {

    List<ModelPrivateUniversities> list = new ArrayList<ModelPrivateUniversities>();

    AdView adView;

    public AdapterPrivateUniversities(List<ModelPrivateUniversities> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public AdapterPrivateUniversities.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_layout_private_universities,parent,false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull AdapterPrivateUniversities.ViewHolder holder, int position) {


        String uName = list.get(position).getaName();
        String uAddress = list.get(position).getaAddress();
        String uContact = list.get(position).getaContact();
        String urlImage = list.get(position).getaImage();


        String aad = list.get(position).getaDept();
        String aaf = list.get(position).getaFees();
        String bbd = list.get(position).getbDept();
        String bbf = list.get(position).getbFees();
        String ccd  = list.get(position).getcDept();
        String ccf  = list.get(position).getcFees();
        String ddd  = list.get(position).getdDept();
        String ddf  = list.get(position).getdFees();
        String eed  = list.get(position).geteDept();
        String eef  = list.get(position).geteFees();
        String ffd  = list.get(position).getfDept();
        String fff  = list.get(position).getfFees();
        String ggd  = list.get(position).getgDept();
        String ggf  = list.get(position).getgFees();
        String hhd  = list.get(position).gethDept();
        String hhf  = list.get(position).gethFees();
        String iid  = list.get(position).getiDept();
        String iif  = list.get(position).getiFees();
        String jjd  = list.get(position).getjDept();
        String jjf  = list.get(position).getjFees();
        String kkd  = list.get(position).getkDept();
        String kkf  = list.get(position).getkFees();
        String lld  = list.get(position).getlDept();
        String llf  = list.get(position).getlFees();
        String mmd  = list.get(position).getmDept();
        String mmf  = list.get(position).getmFees();
        String nnd  = list.get(position).getnDept();
        String nnf  = list.get(position).getnFees();
        String ood  = list.get(position).getoDept();
        String oof  = list.get(position).getoFees();
        String ppd  = list.get(position).getpDept();
        String ppf  = list.get(position).getpFees();
        String qqd  = list.get(position).getqDept();
        String qqf  = list.get(position).getqFees();
        String rrd  = list.get(position).getrDept();
        String rrf  = list.get(position).getrFees();
        String ssd  = list.get(position).getsDept();
        String ssf  = list.get(position).getsFees();
        String ttd  = list.get(position).gettDept();
        String ttf  = list.get(position).gettFees();

        holder.setData(uName, uAddress, uContact, urlImage, aad, aaf, bbd, bbf, ccd, ccf, ddd, ddf, eed, eef, ffd, fff,
                ggd, ggf, hhd, hhf, iid, iif, jjd, jjf, kkd, kkf, lld, llf, mmd, mmf, nnd, nnf, ood, oof,
                ppd, ppf, qqd, qqf, rrd, rrf, ssd, ssf, ttd, ttf);


        setAnimation(holder.itemView);
        //holder.loadAds();

    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {


        TableLayout tableLayout;
        ImageView logo;
        TextView aName, aAddress, aContact;


        TextView aDeptTextView, aFeesTextView, bDeptTextView, bFeesTextView, cDeptTextView, cFeesTextView, dDeptTextView,
                dFeesTextView, eDeptTextView, eFeesTextView, fDeptTextView, fFeesTextView,
                gDeptTextView, gFeesTextView, hDeptTextView, hFeesTextView, iDeptTextView, iFeesTextView, jDeptTextView,
                jFeesTextView, kDeptTextView, kFeesTextView, lDeptTextView, lFeesTextView,
                mDeptTextView, mFeesTextView, nDeptTextView, nFeesTextView, oDeptTextView, oFeesTextView,
                pDeptTextView, pFeesTextView,  qDeptTextView, qFeesTextView, rDeptTextView, rFeesTextView,
                sDeptTextView, sFeesTextView, tDeptTextView, tFeesTextView;



        public ViewHolder(@NonNull View itemView) {
            super(itemView);


            tableLayout = itemView.findViewById(R.id.tableLayout);

            aName = itemView.findViewById(R.id.privateUniversityNameId);
            aAddress = itemView.findViewById(R.id.aAddressId);
            aContact = itemView.findViewById(R.id.aContactId);
            logo = itemView.findViewById(R.id.privateUniversityLogoId);

            aDeptTextView = itemView.findViewById(R.id.ad);
            aFeesTextView = itemView.findViewById(R.id.af);
            bDeptTextView = itemView.findViewById(R.id.bd);
            bFeesTextView = itemView.findViewById(R.id.bf);
            cDeptTextView = itemView.findViewById(R.id.cd);
            cFeesTextView = itemView.findViewById(R.id.cf);
            dDeptTextView = itemView.findViewById(R.id.dd);
            dFeesTextView = itemView.findViewById(R.id.df);
            eDeptTextView = itemView.findViewById(R.id.ed);
            eFeesTextView = itemView.findViewById(R.id.ef);
            fDeptTextView = itemView.findViewById(R.id.fd);
            fFeesTextView = itemView.findViewById(R.id.ff);
            gDeptTextView = itemView.findViewById(R.id.gd);
            gFeesTextView = itemView.findViewById(R.id.gf);
            hDeptTextView = itemView.findViewById(R.id.hd);
            hFeesTextView = itemView.findViewById(R.id.hf);
            iDeptTextView = itemView.findViewById(R.id.idee);
            iFeesTextView = itemView.findViewById(R.id.ifee);
            jDeptTextView = itemView.findViewById(R.id.jd);
            jFeesTextView = itemView.findViewById(R.id.jf);
            kDeptTextView = itemView.findViewById(R.id.kd);
            kFeesTextView = itemView.findViewById(R.id.kf);
            lDeptTextView = itemView.findViewById(R.id.ld);
            lFeesTextView = itemView.findViewById(R.id.lf);
            mDeptTextView = itemView.findViewById(R.id.md);
            mFeesTextView = itemView.findViewById(R.id.mf);
            nDeptTextView = itemView.findViewById(R.id.nd);
            nFeesTextView = itemView.findViewById(R.id.nf);
            oDeptTextView = itemView.findViewById(R.id.od);
            oFeesTextView = itemView.findViewById(R.id.of);
            pDeptTextView = itemView.findViewById(R.id.pd);
            pFeesTextView = itemView.findViewById(R.id.pf);
            qDeptTextView = itemView.findViewById(R.id.qd);
            qFeesTextView = itemView.findViewById(R.id.qf);
            rDeptTextView = itemView.findViewById(R.id.rd);
            rFeesTextView = itemView.findViewById(R.id.rf);
            sDeptTextView = itemView.findViewById(R.id.sd);
            sFeesTextView = itemView.findViewById(R.id.sf);
            tDeptTextView = itemView.findViewById(R.id.td);
            tFeesTextView = itemView.findViewById(R.id.tf);


            adView = itemView.findViewById(R.id.adViewPrivateUniversities);

        }

        void setData(String name, String address, String contact, String url,
                     String aDept, String aFees, String bDept, String bFees, String cDept,
                     String cFees, String dDept, String dFees, String eDept, String eFees,
                     String fDept, String fFees, String gDept, String gFees, String hDept,
                     String hFees, String iDept, String iFees, String jDept, String jFees,
                     String kDept, String kFees, String lDept, String lFees, String mDept,
                     String mFees, String nDept, String nFees, String oDept, String oFees,
                     String pDept, String pFees, String qDept, String qFees, String rDept,
                     String rFees, String sDept, String sFees, String tDept, String tFees){
            aName.setText(name);
            aAddress.setText(address);
            aContact.setText(contact);
            Glide.with(itemView.getContext()).load(url).placeholder(R.drawable.icon).apply(RequestOptions.circleCropTransform()).into(logo);
            //first
            aDeptTextView.setText(aDept);
            aFeesTextView.setText(aFees);
            bDeptTextView.setText(bDept);
            bFeesTextView.setText(bFees);
            cDeptTextView.setText(cDept);
            cFeesTextView.setText(cFees);
            dDeptTextView.setText(dDept);
            dFeesTextView.setText(dFees);
            eDeptTextView.setText(eDept);
            eFeesTextView.setText(eFees);

            fDeptTextView.setText(fDept);
            fFeesTextView.setText(fFees);
            gDeptTextView.setText(gDept);
            gFeesTextView.setText(gFees);
            hDeptTextView.setText(hDept);
            hFeesTextView.setText(hFees);
            iDeptTextView.setText(iDept);
            iFeesTextView.setText(iFees);
            jDeptTextView.setText(jDept);
            jFeesTextView.setText(jFees);
            kDeptTextView.setText(kDept);
            kFeesTextView.setText(kFees);
            lDeptTextView.setText(lDept);
            lFeesTextView.setText(lFees);
            mDeptTextView.setText(mDept);

            mFeesTextView.setText(mFees);
            nDeptTextView.setText(nDept);
            nFeesTextView.setText(nFees);
            oDeptTextView.setText(oDept);
            oFeesTextView.setText(oFees);
            pDeptTextView.setText(pDept);
            pFeesTextView.setText(pFees);
            qDeptTextView.setText(qDept);
            qFeesTextView.setText(qFees);
            rDeptTextView.setText(rDept);
            rFeesTextView.setText(rFees);
            sDeptTextView.setText(sDept);
            sFeesTextView.setText(sFees);
            tDeptTextView.setText(tDept);
            tFeesTextView.setText(tFees);


            loadAds();
            itemView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    if (tableLayout.getVisibility() == View.VISIBLE && adView.getVisibility() == View.VISIBLE){
                        tableLayout.setVisibility(View.GONE);
                        adView.setVisibility(View.GONE);
                    }else {
                        tableLayout.setVisibility(View.VISIBLE);
                        adView.setVisibility(View.VISIBLE);
                        setAnimation(tableLayout);
                        setAnimationRe(adView);
                    }
                }
            });
        }
    }

    void loadAds(){
        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);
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
