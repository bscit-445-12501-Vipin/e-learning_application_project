package com.r4mika.ready4studyadminpannel;

import android.app.Dialog;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;

import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.r4mika.ready4studyadminpannel.Adapters.CategoryAdapter;
import com.r4mika.ready4studyadminpannel.Adapters.SubCategoryAdapter;
import com.r4mika.ready4studyadminpannel.Models.CategoryModel;
import com.r4mika.ready4studyadminpannel.Models.SubCategoryModel;
import com.r4mika.ready4studyadminpannel.Quiz.QuizMaintainActivity;
import com.r4mika.ready4studyadminpannel.Quiz.UploadCategoryActivity;
import com.r4mika.ready4studyadminpannel.databinding.ActivityQuizMaintainBinding;
import com.r4mika.ready4studyadminpannel.databinding.ActivitySubCategoryBinding;

import java.util.ArrayList;

public class SubCategoryActivity extends AppCompatActivity {

    ActivitySubCategoryBinding binding;
    FirebaseDatabase database;
    SubCategoryAdapter adapter;
    ArrayList<SubCategoryModel> list;
    Dialog loadingDialog;

    private String categoryId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding=ActivitySubCategoryBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        database=FirebaseDatabase.getInstance();
        categoryId=getIntent().getStringExtra("catId");

        list=new ArrayList<>();


        loadingDialog=new Dialog(this);
        loadingDialog.setContentView(R.layout.loading_dialog);
        loadingDialog.setCancelable(true);
        loadingDialog.show();

        LinearLayoutManager layoutManager=new LinearLayoutManager(this);
        binding.rvCategory.setLayoutManager(layoutManager);

        adapter=new SubCategoryAdapter(this,list,categoryId);
        binding.rvCategory.setAdapter(adapter);

        database.getReference().child("categories").child(categoryId).child("subCategories").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                if(snapshot.exists())
                {
                    list.clear();
                    for(DataSnapshot dataSnapshot:snapshot.getChildren()){

                        SubCategoryModel model=dataSnapshot.getValue(SubCategoryModel.class);
                        assert model != null;
                        model.setKey(dataSnapshot.getKey());
                        list.add(model);
                    }
                    adapter.notifyDataSetChanged();
                    loadingDialog.dismiss();
                }
                else
                {
                    loadingDialog.dismiss();
                    Toast.makeText(SubCategoryActivity.this, "category not exist", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

                loadingDialog.dismiss();
                Toast.makeText(SubCategoryActivity.this, error.getMessage().toString(), Toast.LENGTH_SHORT).show();
            }
        });

        binding.uploadcategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(SubCategoryActivity.this, UploadSubCategoryActivity.class);
                intent.putExtra("catId",categoryId);
                startActivity(intent);
            }
        });

    }
}