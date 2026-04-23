package com.r4mika.ready4studyadminpannel.Quiz;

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
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.r4mika.ready4studyadminpannel.Adapters.CategoryAdapter;
import com.r4mika.ready4studyadminpannel.Models.CategoryModel;
import com.r4mika.ready4studyadminpannel.R;
import com.r4mika.ready4studyadminpannel.databinding.ActivityQuizMaintainBinding;
import java.util.ArrayList;

public class QuizMaintainActivity extends AppCompatActivity {

    ActivityQuizMaintainBinding binding;
    FirebaseDatabase database;
    CategoryAdapter adapter;
    ArrayList<CategoryModel>list;
    Dialog loadingDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding=ActivityQuizMaintainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
//            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
//            return insets;
//        });

        database=FirebaseDatabase.getInstance();

        list=new ArrayList<>();


        loadingDialog=new Dialog(this);
        loadingDialog.setContentView(R.layout.loading_dialog);
        loadingDialog.setCancelable(true);
        loadingDialog.show();

        GridLayoutManager layoutManager=new GridLayoutManager(this,2);
        binding.rvCategory.setLayoutManager(layoutManager);

        adapter=new CategoryAdapter(this,list);
        binding.rvCategory.setAdapter(adapter);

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
                    Toast.makeText(QuizMaintainActivity.this, "category not exist", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

                loadingDialog.dismiss();
                Toast.makeText(QuizMaintainActivity.this, error.getMessage().toString(), Toast.LENGTH_SHORT).show();
            }
        });


        binding.uploadcategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(QuizMaintainActivity.this, UploadCategoryActivity.class);
                startActivity(intent);
            }
        });

    }
}