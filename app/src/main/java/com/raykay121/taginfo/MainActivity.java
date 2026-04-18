package com.raykay121.taginfo;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.FullScreenContentCallback;
import com.google.android.gms.ads.LoadAdError;
import com.google.android.gms.ads.MobileAds;
import com.google.android.gms.ads.rewarded.RewardedAd;
import com.google.android.gms.ads.rewarded.RewardedAdLoadCallback;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Timer;
import java.util.TimerTask;

public class MainActivity extends AppCompatActivity {
    FirebaseDatabase database = FirebaseDatabase.getInstance();
    DatabaseReference myRef = database.getReference();
    DatabaseReference myRef1 = database.getReference();
    RecyclerView mainRV, uniTypeRV, topRV;
    Toolbar toolbar;
    List<ModelList> modelLists;
    List<ModelUniversity> uniTypeList;

    ModelAdapter adapter;
    AdapterUniversity adapterUniversity;

    TextView topSearchText, nationalText, universitiesText;

    AdapterViewPager adapterViewPager;
    List<ModelViewPager> viewPagerList;
    ViewPager2 viewPager2;
    int currentPage = 0;
    Timer timer;

    AdapterTopRv adapterTopRv;
    List<ModelTopRV> topRVList;


    private Handler handler;



    private RewardedAd rewardedAd;
    private Runnable adRunnable;
    private Handler handlerAds;


    Animation slideIn;
    Animation slideInLeft;
    Animation fadeIn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(getResources().getColor(R.color.status_bar_color));
        }

        toolbar = findViewById(R.id.toolbar);
        viewPager2 = findViewById(R.id.viewPagerId);

        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(false);
        getSupportActionBar().setTitle("Tag Time ।। Over The Campus.");

        slideIn = AnimationUtils.loadAnimation(this, R.anim.slide_in);
        slideInLeft = AnimationUtils.loadAnimation(this, R.anim.slide_in_left);
        fadeIn = AnimationUtils.loadAnimation(this, R.anim.fade_in);

        MobileAds.initialize(this);
        loadAds();


        /////////////////////////////////////////////////////////////////////
        /////////////////////////////////////////////////////////////////////
        loadRewardedAd();
        // Initialize the handler and runnable for showing ads automatically
        handlerAds = new Handler();
        adRunnable = new Runnable() {
            @Override
            public void run() {
                showRewardedAd();
                // Schedule the next ad show after 5 minutes
                handlerAds.postDelayed(this, 5 * 60 * 1000); // 5 minutes
            }
        };
        // Start the runnable after the initial delay
        handlerAds.postDelayed(adRunnable, 5 * 60 * 1000); // 5 minutes
        //////////////////////////////////////////////////////////////////////
        //////////////////////////////////////////////////////////////////////



        // Initialize handler for UI thread operations
        handler = new Handler(Looper.getMainLooper());

        mainRV = findViewById(R.id.mainACrvId);
        uniTypeRV = findViewById(R.id.uniRVId);
        topRV = findViewById(R.id.topRVId);

        topSearchText = findViewById(R.id.topSearchId);
        nationalText = findViewById(R.id.genaralNationalId);
        universitiesText = findViewById(R.id.universitiesId);

        topSearchText.startAnimation(fadeIn);
        nationalText.startAnimation(fadeIn);
        universitiesText.startAnimation(fadeIn);
        viewPager2.startAnimation(slideInLeft);

        if (!isConnected()) {
            Toast.makeText(this, "No Internet Connection", Toast.LENGTH_SHORT).show();
        }

        // Retrieve data from Firebase for heading text
        retrieveFirebaseData();

        // Retrieve data for common national
        retrieveCategoryData();

        // Layout manager and adapter for universities
        retrieveUniversityTypeData();

        // View pager or news updates
        retrieveViewPagerData();

        // Timer for view pager automatic sliding
        setupViewPagerTimer();

        // Adapter for top search
        retrieveTopSearchData();

        // Close onCreate method
    }

    private void retrieveFirebaseData() {
        myRef.child("10Title").child("00text").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                String topSearch = snapshot.getValue(String.class);
                handler.post(() -> topSearchText.setText(topSearch));
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                handler.post(() -> Toast.makeText(MainActivity.this, error.getMessage(), Toast.LENGTH_SHORT).show());
            }
        });

        myRef.child("10Title").child("01text").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                String national = snapshot.getValue(String.class);
                handler.post(() -> nationalText.setText(national));
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                handler.post(() -> Toast.makeText(MainActivity.this, error.getMessage(), Toast.LENGTH_SHORT).show());
            }
        });

        myRef.child("10Title").child("02text").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                String universities = snapshot.getValue(String.class);
                handler.post(() -> universitiesText.setText(universities));
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                handler.post(() -> Toast.makeText(MainActivity.this, error.getMessage(), Toast.LENGTH_SHORT).show());
            }
        });
    }
    private void retrieveCategoryData() {
        modelLists = new ArrayList<>();
        myRef.child("Category").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    modelLists.add(dataSnapshot.getValue(ModelList.class));
                }
                handler.post(() -> adapter.notifyDataSetChanged());
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                handler.post(() -> Toast.makeText(MainActivity.this, error.getMessage(), Toast.LENGTH_SHORT).show());
            }
        });

        GridLayoutManager manager = new GridLayoutManager(this, 3);
        manager.setOrientation(RecyclerView.VERTICAL);
        mainRV.setLayoutManager(manager);
        adapter = new ModelAdapter(modelLists);
        mainRV.setAdapter(adapter);
    }
    private void retrieveUniversityTypeData() {
        uniTypeList = new ArrayList<>();
        myRef1.child("University Type").child("Types").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    uniTypeList.add(dataSnapshot.getValue(ModelUniversity.class));
                }
                handler.post(() -> adapterUniversity.notifyDataSetChanged());
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                handler.post(() -> Toast.makeText(MainActivity.this, error.getMessage(), Toast.LENGTH_SHORT).show());
            }
        });

        LinearLayoutManager layoutManager = new LinearLayoutManager(this);
        layoutManager.setOrientation(RecyclerView.VERTICAL);
        uniTypeRV.setLayoutManager(layoutManager);
        adapterUniversity = new AdapterUniversity(uniTypeList);
        uniTypeRV.setAdapter(adapterUniversity);
    }
    private void retrieveViewPagerData() {
        viewPagerList = new ArrayList<>();
        myRef.child("00ViewPager").child("Updates").orderByKey().limitToLast(100).addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    viewPagerList.add(dataSnapshot.getValue(ModelViewPager.class));
                }
                Collections.reverse(viewPagerList);
                handler.post(() -> adapterViewPager.notifyDataSetChanged());
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                handler.post(() -> Toast.makeText(MainActivity.this, error.getMessage(), Toast.LENGTH_SHORT).show());
            }
        });

        adapterViewPager = new AdapterViewPager(viewPagerList);
        viewPager2.setAdapter(adapterViewPager);
    }
    private void setupViewPagerTimer() {

        timer = new Timer();
        timer.schedule(new TimerTask() {
            @Override
            public void run() {

                runOnUiThread(() -> {
                    if (currentPage == viewPagerList.size()) {
                        currentPage = 0;
                    }
                    viewPager2.setCurrentItem(currentPage++, true);
                });


            }
        }, 7000, 7000);
    }
    private void retrieveTopSearchData() {
        topRVList = new ArrayList<>();
        myRef.child("01Top Search").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    topRVList.add(dataSnapshot.getValue(ModelTopRV.class));
                }
                handler.post(() -> adapterTopRv.notifyDataSetChanged());
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                handler.post(() -> Toast.makeText(MainActivity.this, error.getMessage(), Toast.LENGTH_SHORT).show());
            }
        });

        LinearLayoutManager manager1 = new LinearLayoutManager(MainActivity.this);
        manager1.setOrientation(RecyclerView.HORIZONTAL);
        topRV.setLayoutManager(manager1);
        adapterTopRv = new AdapterTopRv(topRVList);
        topRV.setAdapter(adapterTopRv);
    }
    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (timer != null) {
            timer.cancel();
            timer = null;
        }

        if (handlerAds != null && adRunnable != null) {
            handlerAds.removeCallbacks(adRunnable);
        }
    }
    private boolean isConnected() {
        ConnectivityManager connectivityManager = (ConnectivityManager) getSystemService(Context.CONNECTIVITY_SERVICE);
        if (connectivityManager != null) {
            NetworkInfo activeNetwork = connectivityManager.getActiveNetworkInfo();
            return activeNetwork != null && activeNetwork.isConnectedOrConnecting();
        }
        return false;
    }
    void loadAds() {
        AdView adView = findViewById(R.id.adView);
        adView.startAnimation(fadeIn);
        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);
    }
    private void loadRewardedAd() {
        RewardedAd.load(this, "ca-app-pub-9071832008421285/1766356008", new AdRequest.Builder().build(), new RewardedAdLoadCallback() {
            @Override
            public void onAdFailedToLoad(@NonNull LoadAdError loadAdError) {
                rewardedAd = null;
            }

            @Override
            public void onAdLoaded(@NonNull RewardedAd rewardedAd) {
                MainActivity.this.rewardedAd = rewardedAd;
                setFullScreenContentCallback();
            }
        });
    }
    private void setFullScreenContentCallback() {
        if (rewardedAd != null) {
            rewardedAd.setFullScreenContentCallback(new FullScreenContentCallback() {
                @Override
                public void onAdShowedFullScreenContent() {
                    rewardedAd = null; // Set the ad reference to null so we can reload a new ad.
                }

                @Override
                public void onAdDismissedFullScreenContent() {
                    loadRewardedAd(); // Load a new ad.
                }

                @Override
                public void onAdFailedToShowFullScreenContent(com.google.android.gms.ads.AdError adError) {
                    loadRewardedAd(); // Load a new ad.
                }
            });
        }
    }
    public void showRewardedAd() {
        if (rewardedAd != null) {
            rewardedAd.show(this, rewardItem -> {
                // Handle the reward.
            });
        } else {
            loadRewardedAd();
        }
    }
}
