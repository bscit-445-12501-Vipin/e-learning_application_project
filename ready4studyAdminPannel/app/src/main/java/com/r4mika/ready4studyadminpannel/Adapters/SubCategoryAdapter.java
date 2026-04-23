package com.r4mika.ready4studyadminpannel.Adapters;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.database.FirebaseDatabase;
import com.r4mika.ready4studyadminpannel.Models.CategoryModel;
import com.r4mika.ready4studyadminpannel.Models.SubCategoryModel;
import com.r4mika.ready4studyadminpannel.QuestionsActivity;
import com.r4mika.ready4studyadminpannel.R;
import com.r4mika.ready4studyadminpannel.SubCategoryActivity;
import com.r4mika.ready4studyadminpannel.databinding.RvCategoryDesignBinding;
import com.r4mika.ready4studyadminpannel.databinding.RvSubcategoryDesignBinding;
import com.squareup.picasso.Picasso;

import java.util.ArrayList;

public class SubCategoryAdapter extends RecyclerView.Adapter<SubCategoryAdapter.viewHolder> {

    Context context;
    ArrayList<SubCategoryModel> list;
    private String catId;
    private String subCatId;


    public SubCategoryAdapter(Context context, ArrayList<SubCategoryModel> list, String catId)  {
        this.context = context;
        this.list = list;
        this.catId = catId;
    }

    @NonNull
    @Override
    public viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(context).inflate(R.layout.rv_subcategory_design, parent, false);

        return new viewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull viewHolder holder, int position) {

        SubCategoryModel categoryModel = list.get(position);

        holder.binding.subCategoryName.setText(categoryModel.getCategoryName());

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(context, QuestionsActivity.class);
                intent.putExtra("catId",catId);
                intent.putExtra("subCatId",categoryModel.getKey());
                context.startActivity(intent);

            }
        });

        holder.itemView.setOnLongClickListener(new View.OnLongClickListener() {
            @Override
            public boolean onLongClick(View v) {

                AlertDialog.Builder builder=new AlertDialog.Builder(context);
                builder.setTitle("Delete");
                builder.setMessage("Are you sure want to delete this category");

                builder.setPositiveButton("Yes",(dialogInterface,i) -> {

                    FirebaseDatabase.getInstance().getReference().child("categories").child(catId).child("subCategories").child(categoryModel.getKey())
                            .removeValue().addOnSuccessListener(new OnSuccessListener<Void>() {
                                @Override
                                public void onSuccess(Void unused) {

                                    Toast.makeText(context, "Deleted", Toast.LENGTH_SHORT).show();
                                }
                            });
                });

                builder.setNegativeButton("No",(dialogInterface,i) -> {

                    dialogInterface.cancel();
                });

                AlertDialog alertDialog=builder.create();
                alertDialog.show();

                return true;
            }
        });


    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class viewHolder extends RecyclerView.ViewHolder {

        RvSubcategoryDesignBinding binding;

        public viewHolder(@NonNull View itemView) {
            super(itemView);

            binding = RvSubcategoryDesignBinding.bind(itemView);
        }
    }

}
