package com.raykay121.taginfo;

import android.os.Build;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.Window;
import android.view.WindowManager;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.ImageView;
import android.widget.TextView;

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

public class NewsDetailsActivity extends AppCompatActivity {

    Toolbar toolbar;
    ImageView imageView;
    TextView heading, details;

    String headline, imageUrl;
    String detailsNews;

    Animation slideIn;

    Animation slideInLeft;
    Animation floatIn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_news_details);

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(getResources().getColor(R.color.status_bar_color));
        }



        headline = getIntent().getStringExtra("headline");
        imageUrl = getIntent().getStringExtra("imageLink");
        detailsNews = getIntent().getStringExtra("details");

        toolbar = findViewById(R.id.toolbar4);
        imageView = findViewById(R.id.detailsImageId);
        heading = findViewById(R.id.headingId);
        details = findViewById(R.id.detailsId);

        setSupportActionBar(toolbar);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        getSupportActionBar().setTitle("বিস্তারিত");

        slideIn = AnimationUtils.loadAnimation(this, R.anim.slide_in_speed);
        slideInLeft = AnimationUtils.loadAnimation(this, R.anim.slide_in_left_speed);
        floatIn = AnimationUtils.loadAnimation(this, R.anim.float_in_speed);
        Animation slideInLeftToolbar = AnimationUtils.loadAnimation(this, R.anim.slide_in_left);

        imageView.startAnimation(slideIn);
        heading.startAnimation(slideInLeft);
        details.startAnimation(slideIn);
        toolbar.startAnimation(slideInLeftToolbar);

        loadAds();

        Glide.with(NewsDetailsActivity.this).load(imageUrl).placeholder(R.drawable.icon).into(imageView);
        heading.setText(headline);
        details.setText(detailsNews);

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
        AdView adView2 = findViewById(R.id.adView2);
        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);
        adView2.loadAd(adRequest);
    }
}