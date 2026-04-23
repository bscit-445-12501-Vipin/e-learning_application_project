package com.r4mika.e_learning;

import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.recyclerview.widget.GridLayoutManager;

import com.google.android.material.navigation.NavigationView;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.r4mika.e_learning.Adapters.CategoryAdapter;
import com.r4mika.e_learning.Models.CategoryModel;
import com.r4mika.e_learning.databinding.ActivityQuizBinding;

import java.util.ArrayList;

public class Quiz extends AppCompatActivity {


    ActivityQuizBinding binding;
    FirebaseDatabase database;
    CategoryAdapter adapter;
    ArrayList<CategoryModel> list;
    Dialog loadingDialog;
    DrawerLayout drawerLayout;
    NavigationView navigationView;
    ImageView menu;
    View header;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding=ActivityQuizBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        database=FirebaseDatabase.getInstance();

        list=new ArrayList<>();


        loadingDialog=new Dialog(this);
        loadingDialog.setContentView(R.layout.loading_dialog);
        loadingDialog.setCancelable(true);
        loadingDialog.show();

        GridLayoutManager layoutManager=new GridLayoutManager(this,2);
        binding.rvcategory.setLayoutManager(layoutManager);

        adapter=new CategoryAdapter(this,list);
        binding.rvcategory.setAdapter(adapter);

        database.getReference().child("categories").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                if(snapshot.exists())
                {
                    list.clear();
                    for(DataSnapshot dataSnapshot:snapshot.getChildren()){

                        CategoryModel model=dataSnapshot.getValue(CategoryModel.class);
                        model.setKey(dataSnapshot.getKey());
                        list.add(model);
                    }
                    adapter.notifyDataSetChanged();
                    loadingDialog.dismiss();
                }
                else
                {
                    loadingDialog.dismiss();
                    Toast.makeText(Quiz.this, "category not exist", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

                loadingDialog.dismiss();
                Toast.makeText(Quiz.this, error.getMessage().toString(), Toast.LENGTH_SHORT).show();
            }
        });

        Window window=this.getWindow();
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
        window.setStatusBarColor(getResources().getColor(R.color.white));

        // Initialize views
        drawerLayout = findViewById(R.id.drawerLayout);
        navigationView = findViewById(R.id.navigationView);
        menu = findViewById(R.id.menu_btn); // Initialize menu ImageView
        header = navigationView.getHeaderView(0);

        // Set click listener for menu button
        menu.setOnClickListener(v -> {
            if (drawerLayout.isDrawerOpen(GravityCompat.START)) {
                drawerLayout.closeDrawer(GravityCompat.START);
            } else {
                drawerLayout.openDrawer(GravityCompat.START);
            }
        });

        // Set navigation item selection listener
        navigationView.setNavigationItemSelectedListener(item -> {
            if (item.getItemId() == R.id.share) {
                String shareBody = "Hye, It is best quiz platform" +
                        "http://play.google.com/store/apps/details?id=" + Quiz.this.getPackageName();
                Intent intent = new Intent(Intent.ACTION_SEND);
                intent.setType("text/plain");
                intent.putExtra(Intent.EXTRA_TEXT, shareBody);
                startActivity(intent);
                drawerLayout.closeDrawer(GravityCompat.START);
            } else if (item.getItemId() == R.id.rate) {
                startActivity(new Intent(Intent.ACTION_VIEW,
                        Uri.parse("http://play.google.com/store/apps/details?id=" + Quiz.this.getPackageName())));
                drawerLayout.closeDrawer(GravityCompat.START);
            } else if (item.getItemId() == R.id.privacy) {
                startActivity(new Intent(Intent.ACTION_VIEW, Uri.parse("add privacy policy link")));
                drawerLayout.closeDrawer(GravityCompat.START);
            }
            return false;
        });
    }
}
