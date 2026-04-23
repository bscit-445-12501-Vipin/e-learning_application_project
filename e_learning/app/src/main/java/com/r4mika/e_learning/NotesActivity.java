package com.r4mika.e_learning;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.ListResult;
import com.google.firebase.storage.StorageReference;

import java.util.ArrayList;
import java.util.List;

public class NotesActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    NotesAdapter adapter;
    List<String> noteNames;
    List<String> noteUrls;

    FirebaseStorage storage;
    ProgressBar progressBar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notes);

        recyclerView = findViewById(R.id.recyclerView);
        progressBar = new ProgressBar(this);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        noteNames = new ArrayList<>();
        noteUrls = new ArrayList<>();

        storage = FirebaseStorage.getInstance();

        fetchNotes();
    }

    private void fetchNotes() {
        progressBar.setVisibility(View.VISIBLE);

        StorageReference storageRef = storage.getReference().child("notes"); // Notes folder in Firebase Storage

        storageRef.listAll().addOnSuccessListener(new OnSuccessListener<ListResult>() {
            @Override
            public void onSuccess(ListResult listResult) {
                for (StorageReference fileRef : listResult.getItems()) {
                    fileRef.getDownloadUrl().addOnSuccessListener(uri -> {
                        noteNames.add(fileRef.getName());
                        noteUrls.add(uri.toString());

                        if (noteNames.size() == listResult.getItems().size()) {
                            progressBar.setVisibility(View.GONE);
                            adapter = new NotesAdapter(noteNames, noteUrls, NotesActivity.this);
                            recyclerView.setAdapter(adapter);
                        }
                    });
                }
            }
        }).addOnFailureListener(e -> {
            progressBar.setVisibility(View.GONE);
            Toast.makeText(NotesActivity.this, "Failed to load notes", Toast.LENGTH_SHORT).show();
        });
    }
}
