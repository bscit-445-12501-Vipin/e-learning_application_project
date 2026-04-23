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
import com.r4mika.ready4studyadminpannel.Adapters.QuestionAdapter;
import com.r4mika.ready4studyadminpannel.Models.CategoryModel;
import com.r4mika.ready4studyadminpannel.Models.QuestionsModel;
import com.r4mika.ready4studyadminpannel.Quiz.QuizMaintainActivity;
import com.r4mika.ready4studyadminpannel.Quiz.UploadCategoryActivity;
import com.r4mika.ready4studyadminpannel.databinding.ActivityQuestionsBinding;
import com.r4mika.ready4studyadminpannel.databinding.ActivityQuizMaintainBinding;

import java.util.ArrayList;

public class QuestionsActivity extends AppCompatActivity {

    ActivityQuestionsBinding binding;
    FirebaseDatabase database;
    QuestionAdapter adapter;
    ArrayList<QuestionsModel> list;
    Dialog loadingDialog;
    private String catId,subCatId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding=ActivityQuestionsBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        catId=getIntent().getStringExtra("catId");
        subCatId=getIntent().getStringExtra("subCatId");

        database=FirebaseDatabase.getInstance();

        list=new ArrayList<>();



        loadingDialog=new Dialog(this);
        loadingDialog.setContentView(R.layout.loading_dialog);
        loadingDialog.setCancelable(true);
        loadingDialog.show();

        LinearLayoutManager layoutManager=new LinearLayoutManager(this);
        binding.rvQuestions.setLayoutManager(layoutManager);

        adapter=new QuestionAdapter(this,list,catId,subCatId);
        binding.rvQuestions.setAdapter(adapter);

        database.getReference().child("categories").child(catId).child("subCategories").child(subCatId)
                .child("questions").addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {

                if(snapshot.exists())
                {
                    list.clear();
                    for(DataSnapshot dataSnapshot:snapshot.getChildren()){

                        QuestionsModel model=dataSnapshot.getValue(QuestionsModel.class);
                        model.setKey(dataSnapshot.getKey());
                        list.add(model);
                    }
                    adapter.notifyDataSetChanged();
                    loadingDialog.dismiss();
                }
                else
                {
                    loadingDialog.dismiss();
                    Toast.makeText(QuestionsActivity.this, "category not exist", Toast.LENGTH_SHORT).show();
                }
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {

                loadingDialog.dismiss();
                Toast.makeText(QuestionsActivity.this, error.getMessage().toString(), Toast.LENGTH_SHORT).show();
            }
        });


        binding.uploadcategory.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(QuestionsActivity.this, UploadQuestionActivity.class);
                intent.putExtra("catId",catId);
                intent.putExtra("subCatId",subCatId);
                startActivity(intent);
            }
        });

    }
}