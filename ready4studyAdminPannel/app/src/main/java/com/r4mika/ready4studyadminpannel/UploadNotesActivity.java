package com.r4mika.ready4studyadminpannel;

import android.app.ProgressDialog;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.provider.OpenableColumns;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;
import java.util.HashMap;
import java.util.Map;

public class UploadNotesActivity extends AppCompatActivity {

    private static final int PICK_PDF_REQUEST = 1;
    private Uri pdfUri;
    private Button selectPdf, uploadPdf;
    private TextView pdfNameTextView;
    private EditText pdfTitleEditText;
    private ProgressDialog progressDialog;
    private FirebaseStorage storage;
    private FirebaseFirestore firestore;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_upload_notes);

        selectPdf = findViewById(R.id.selectPdf);
        uploadPdf = findViewById(R.id.uploadPdf);
        pdfNameTextView = findViewById(R.id.pdfNameTextView);
        pdfTitleEditText = findViewById(R.id.pdfTitleEditText); // Initialize EditText

        storage = FirebaseStorage.getInstance();
        firestore = FirebaseFirestore.getInstance();
        progressDialog = new ProgressDialog(this);

        selectPdf.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent();
                intent.setType("application/pdf");
                intent.setAction(Intent.ACTION_GET_CONTENT);
                startActivityForResult(Intent.createChooser(intent, "Select PDF"), PICK_PDF_REQUEST);
            }
        });
        pdfNameTextView = findViewById(R.id.pdfNameTextView);

        uploadPdf.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (pdfUri != null) {
                    String pdfTitle = pdfTitleEditText.getText().toString().trim();
                    if (pdfTitle.isEmpty()) {
                        Toast.makeText(UploadNotesActivity.this, "Enter PDF Name", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    uploadPdfToFirebase(pdfUri, pdfTitle);
                } else {
                    Toast.makeText(UploadNotesActivity.this, "Select a PDF first", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }

    private String pdfName = "";  // Add this at the top of your class

    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_PDF_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            pdfUri = data.getData();

            // Get the PDF name and store it
            pdfName = getFileName(pdfUri);
            pdfNameTextView.setText(pdfName); // Show file name on screen

            Toast.makeText(this, "PDF Selected: " + pdfName, Toast.LENGTH_SHORT).show();
        }
    }



    private String getFileName(Uri uri) {
        String result = null;
        if (uri.getScheme().equals("content")) {
            try (Cursor cursor = getContentResolver().query(uri, null, null, null, null)) {
                if (cursor != null && cursor.moveToFirst()) {
                    int nameIndex = cursor.getColumnIndex(OpenableColumns.DISPLAY_NAME);
                    if (nameIndex != -1) { // Ensure column exists
                        result = cursor.getString(nameIndex);
                    }
                }
            }
        }
        if (result == null) {
            result = uri.getLastPathSegment(); // Fallback method
        }
        return result;
    }



    private void uploadPdfToFirebase(Uri pdfUri, String pdfTitle) {
        progressDialog.setTitle("Uploading...");
        progressDialog.show();

        StorageReference storageRef = storage.getReference().child("notes/" + System.currentTimeMillis() + ".pdf");
        storageRef.putFile(pdfUri)
                .addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
                    @Override
                    public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
                        storageRef.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
                            @Override
                            public void onSuccess(Uri uri) {
                                // Pass correct PDF title here
                                savePdfUrlToFirestore(uri.toString(), pdfTitle);
                            }
                        });
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        progressDialog.dismiss();
                        Toast.makeText(UploadNotesActivity.this, "Upload Failed", Toast.LENGTH_SHORT).show();
                    }
                });
    }


    private void savePdfUrlToFirestore(String url, String pdfTitle) {
        if (pdfTitle == null || pdfTitle.isEmpty()) {
            pdfTitle = "Unknown";  // Default name if empty
        }

        Map<String, Object> pdfData = new HashMap<>();
        pdfData.put("pdfName", pdfTitle);  // Store correct name
        pdfData.put("pdfUrl", url);
        pdfData.put("timestamp", System.currentTimeMillis());

        firestore.collection("Notes").add(pdfData)
                .addOnSuccessListener(new OnSuccessListener<com.google.firebase.firestore.DocumentReference>() {
                    @Override
                    public void onSuccess(com.google.firebase.firestore.DocumentReference documentReference) {
                        progressDialog.dismiss();
                        Toast.makeText(UploadNotesActivity.this, "Upload Successful", Toast.LENGTH_SHORT).show();
                    }
                })
                .addOnFailureListener(new OnFailureListener() {
                    @Override
                    public void onFailure(@NonNull Exception e) {
                        progressDialog.dismiss();
                        Toast.makeText(UploadNotesActivity.this, "Failed to save PDF data", Toast.LENGTH_SHORT).show();
                    }
                });
    }


}
