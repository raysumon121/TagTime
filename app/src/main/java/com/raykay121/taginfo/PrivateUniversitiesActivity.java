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
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class PrivateUniversitiesActivity extends AppCompatActivity {




    FirebaseDatabase database = FirebaseDatabase.getInstance();
    DatabaseReference myRef = database.getReference();
    Toolbar toolbar;

    String heading;
    RecyclerView privateUniversitiesRv;
    AdapterPrivateUniversities adapterPrivateUniversities;
    TextView first, second;

    private Handler handler;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_private_universities);

        heading = getIntent().getStringExtra("UniversityTypeKey");
        toolbar = findViewById(R.id.toolbar5);
        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle(heading);

        Animation slideInLeftToolbar = AnimationUtils.loadAnimation(this, R.anim.slide_in_left);
        toolbar.setAnimation(slideInLeftToolbar);

        privateUniversitiesRv = findViewById(R.id.privateUniversitiesRvId);
        first = findViewById(R.id.firstNoticsId);
        second = findViewById(R.id.secondNoticsId);


        //internet connection checking
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(getResources().getColor(R.color.status_bar_color));
        }

        // Initialize handler for UI thread operations
        handler = new Handler(Looper.getMainLooper());




        myRef.child("21Private Universities").child("first").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                String firstString = snapshot.getValue().toString();
                first.setText(firstString);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(PrivateUniversitiesActivity.this, error.getMessage(), Toast.LENGTH_SHORT).show();

            }
        });


        myRef.child("21Private Universities").child("second").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                String secondString = snapshot.getValue().toString();
                second.setText(secondString);
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(PrivateUniversitiesActivity.this, error.getMessage(), Toast.LENGTH_SHORT).show();

            }
        });


        LinearLayoutManager manager = new LinearLayoutManager(this);
        manager.setOrientation(LinearLayoutManager.VERTICAL);
        privateUniversitiesRv.setLayoutManager(manager);


        List<ModelPrivateUniversities> list = new ArrayList<ModelPrivateUniversities>();


        myRef.child("20Private Universities").child("University").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                    list.add(dataSnapshot.getValue(ModelPrivateUniversities.class));
                }
                handler.post(() -> adapterPrivateUniversities.notifyDataSetChanged());
                //adapterPrivateUniversities.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

            }
        });

        adapterPrivateUniversities = new AdapterPrivateUniversities(list);
        privateUniversitiesRv.setAdapter(adapterPrivateUniversities);

        loadAds();


        //closing line of onCreate method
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
        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);
    }
}