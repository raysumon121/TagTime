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

public class TopPersonActivity extends AppCompatActivity {

    Toolbar toolbar;

    String toolbarString;
    RecyclerView topPersonRv;

    AdapterTopPerson adapterTopPerson;
    List<ModelTopPerson> list;


    private Handler handler;

    FirebaseDatabase database = FirebaseDatabase.getInstance();
    DatabaseReference myRef = database.getReference();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_top_person);


        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            window.setStatusBarColor(getResources().getColor(R.color.status_bar_color));
        }

        toolbar = findViewById(R.id.toolbar6);
        toolbarString = getIntent().getStringExtra("topPersonName");
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle(toolbarString);
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);


        // Initialize handler for UI thread operations
        handler = new Handler(Looper.getMainLooper());

        Animation slideInLeftToolbar = AnimationUtils.loadAnimation(this, R.anim.slide_in_left);
        toolbar.setAnimation(slideInLeftToolbar);

        topPersonRv = findViewById(R.id.topPersonRvId);

        list = new ArrayList<ModelTopPerson>();

        myRef.child("03Top Person").child("Persons").addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                for (DataSnapshot dataSnapshot : snapshot.getChildren()){
                    list.add(dataSnapshot.getValue(ModelTopPerson.class));
                }

                handler.post(() -> adapterTopPerson.notifyDataSetChanged());
                //adapterTopPerson.notifyDataSetChanged();

            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(TopPersonActivity.this, error.getMessage(), Toast.LENGTH_SHORT).show();

            }
        });

        LinearLayoutManager manager = new LinearLayoutManager(this);
        manager.setOrientation(LinearLayoutManager.VERTICAL);
        topPersonRv.setLayoutManager(manager);

        adapterTopPerson = new AdapterTopPerson(list);
        topPersonRv.setAdapter(adapterTopPerson);


        loadAds();

        //closing of onCreate method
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