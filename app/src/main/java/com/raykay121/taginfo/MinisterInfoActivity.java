package com.raykay121.taginfo;

import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.MenuItem;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.bumptech.glide.Glide;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.ktx.Firebase;

import java.util.ArrayList;
import java.util.List;

public class MinisterInfoActivity extends AppCompatActivity {

    String nameOFmp;
    TextView infoNameOfMinister;
    ImageView infoImageId;
    TextView fName, mName, wName, dob, contact, bPlace, seatName, eduLife, wLife, url;
    FirebaseDatabase database = FirebaseDatabase.getInstance();
    DatabaseReference myRef = database.getReference();


    Animation slideIn;
    Animation slideInLeft;
    Animation fadeIn;

    private Handler handler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_minister_info);


        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(getResources().getColor(R.color.status_bar_color));
        }

        Toolbar toolbar = findViewById(R.id.ministerInfoToolbarId);
        nameOFmp = getIntent().getStringExtra("ministerInfoKey");
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle(nameOFmp);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        Animation slideInLeftToolbar = AnimationUtils.loadAnimation(this, R.anim.slide_in_left);
        toolbar.setAnimation(slideInLeftToolbar);


        // Initialize handler for UI thread operations
        handler = new Handler(Looper.getMainLooper());


        slideIn = AnimationUtils.loadAnimation(this, R.anim.slide_in_speed);
        slideInLeft = AnimationUtils.loadAnimation(this, R.anim.slide_in_left_speed);
        fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        infoImageId = findViewById(R.id.ministerInfoImageId);
        infoNameOfMinister = findViewById(R.id.ministerInfoNameId);
        fName = findViewById(R.id.fNameId);
        mName = findViewById(R.id.mNameId);
        wName = findViewById(R.id.wNameId);
        dob = findViewById(R.id.dobId);
        contact = findViewById(R.id.contactId);
        bPlace = findViewById(R.id.birtPlaceId);
        seatName = findViewById(R.id.seatId);
        eduLife = findViewById(R.id.eduLifeId);
        wLife = findViewById(R.id.wLifeId);
        infoNameOfMinister.setText(nameOFmp);



        infoImageId.setAnimation(slideIn);
        infoNameOfMinister.setAnimation(slideInLeft);
        fName.setAnimation(slideInLeft);
        wName.setAnimation(slideInLeft);
        bPlace.setAnimation(slideInLeft);
        contact.setAnimation(slideInLeft);
        eduLife.setAnimation(slideInLeft);
        wLife.setAnimation(slideIn);

        mName.setAnimation(slideIn);
        dob.setAnimation(slideIn);
        seatName.setAnimation(slideIn);


        ///////////////////////////////////////
        ///////////////////////////////////////
        TextView tagFather = findViewById(R.id.tagFather);
        TextView tagMother = findViewById(R.id.tagMother);
        TextView tagSpouse = findViewById(R.id.tagSpouse);
        TextView tagDOB = findViewById(R.id.tagDOB);
        TextView tagBirthPlace = findViewById(R.id.tagBirthPlace);
        TextView tagCom = findViewById(R.id.tagCom);
        TextView tagEduLife = findViewById(R.id.tagEduLife);
        TextView tagWork = findViewById(R.id.tagWork);

        tagFather.setAnimation(slideInLeft);
        tagSpouse.setAnimation(slideInLeft);
        tagBirthPlace.setAnimation(slideInLeft);
        tagCom.setAnimation(slideInLeft);


        tagWork.setAnimation(slideInLeft);


        tagMother.setAnimation(slideIn);
        tagDOB.setAnimation(slideIn);

        tagEduLife.setAnimation(slideIn);
        ///////////////////////////////////////
        ///////////////////////////////////////





        myRef.child("Person Info").child("Information").child(nameOFmp).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                    ModelInfo modelInfo = dataSnapshot.getValue(ModelInfo.class);

                    fName.setText(modelInfo.getFatherName());
                    mName.setText(modelInfo.getMotherName());
                    wName.setText(modelInfo.getSpouse());
                    dob.setText(modelInfo.getBirthday());
                    contact.setText(modelInfo.getContact());
                    bPlace.setText(modelInfo.getBirthPlace());
                    seatName.setText(modelInfo.getSeatPlace());
                    eduLife.setText(modelInfo.getEduLife());
                    wLife.setText(modelInfo.getWorkLife());

                    String url = modelInfo.getUrl();
                    Glide.with(MinisterInfoActivity.this).load(url).placeholder(R.drawable.icon).into(infoImageId);
                }



            }
            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(MinisterInfoActivity.this, error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });

        loadAds();

    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if (item.getItemId() == android.R.id.home){
            finish();
        }
        return super.onOptionsItemSelected(item);
    }

    void loadAds(){
        AdView adView = findViewById(R.id.adView);
        AdView adView4 = findViewById(R.id.adView4);
        AdView adView5 = findViewById(R.id.adView5);
        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);
        adView4.loadAd(adRequest);
        adView5.loadAd(adRequest);
    }
}