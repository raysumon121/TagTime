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

import com.google.android.gms.ads.AdRequest;
import com.google.android.gms.ads.AdView;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class TopRichActivity extends AppCompatActivity {


    FirebaseDatabase database = FirebaseDatabase.getInstance();
    DatabaseReference myRef = database.getReference();
    Toolbar toolbar;
    RecyclerView recyclerView;

    String topRich;

    AdapterTopRich adapterTopRich;
    List<ModelTopRich> list;

    private Handler handler;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_top_rich);


        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(getResources().getColor(R.color.status_bar_color));
        }

        toolbar = findViewById(R.id.toolbar7);
        recyclerView = findViewById(R.id.topRichRvId);

        topRich = getIntent().getStringExtra("topRich");
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle(topRich);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);

        // Initialize handler for UI thread operations
        handler = new Handler(Looper.getMainLooper());

        Animation slideInLeftToolbar = AnimationUtils.loadAnimation(this, R.anim.slide_in_left);
        toolbar.setAnimation(slideInLeftToolbar);



        
        list = new ArrayList<ModelTopRich>();
        myRef.child("30Rich Person").child("Persons").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                    list.add(dataSnapshot.getValue(ModelTopRich.class));
                }

                handler.post(() -> adapterTopRich.notifyDataSetChanged());
                //adapterTopRich.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(TopRichActivity.this, error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });


        LinearLayoutManager manager = new LinearLayoutManager(this);
        manager.setOrientation(RecyclerView.VERTICAL);
        recyclerView.setLayoutManager(manager);
        adapterTopRich = new AdapterTopRich(list);
        recyclerView.setAdapter(adapterTopRich);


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
        AdRequest adRequest = new AdRequest.Builder().build();
        adView.loadAd(adRequest);

    }
}