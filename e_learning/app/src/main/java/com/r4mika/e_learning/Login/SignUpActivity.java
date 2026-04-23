package com.r4mika.e_learning.Login;

import android.app.Dialog;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.FirebaseDatabase;
import com.r4mika.e_learning.MainActivity;
import com.r4mika.e_learning.Model.UserModel;
import com.r4mika.e_learning.R;
import com.r4mika.e_learning.databinding.ActivitySignUpBinding;

public class SignUpActivity extends AppCompatActivity {

    private ActivitySignUpBinding binding;
    private FirebaseAuth auth;
    private FirebaseDatabase database;
    private Dialog loadingDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding = ActivitySignUpBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        auth = FirebaseAuth.getInstance();
        database = FirebaseDatabase.getInstance();

        setupLoadingDialog();

        binding.btnSignUp.setOnClickListener(v -> validateAndSignUp());
        binding.alreadyAccount.setOnClickListener(v -> {
            startActivity(new Intent(SignUpActivity.this, SignInActivity.class));
            finish();
        });
    }

    private void setupLoadingDialog() {
        loadingDialog = new Dialog(this);
        loadingDialog.setContentView(R.layout.loading_dialog);
        if (loadingDialog.getWindow() != null) {
            loadingDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        }
        loadingDialog.setCancelable(false);
    }

    private void validateAndSignUp() {
        String name = binding.edtName.getText().toString();
        String email = binding.edtEmail.getText().toString();
        String password = binding.edtPassword.getText().toString();

        if (name.isEmpty()) {
            binding.edtName.setError("Enter your name");
        } else if (email.isEmpty()) {
            binding.edtEmail.setError("Enter your email-id");
        } else if (password.isEmpty()) {
            binding.edtPassword.setError("Enter your password");
        } else {
            signUp(name, email, password);
        }
    }

    private void signUp(String name, String email, String password) {
        loadingDialog.show();
        auth.createUserWithEmailAndPassword(email, password).addOnCompleteListener(task -> {
            if (task.isSuccessful() && task.getResult() != null && task.getResult().getUser() != null) {
                String userId = task.getResult().getUser().getUid();
                UserModel userModel = new UserModel(name, email, password);
                saveUserToDatabase(userId, userModel);
            } else {
                loadingDialog.dismiss();
                Toast.makeText(SignUpActivity.this, task.getException() != null ? task.getException().getMessage() : "Signup failed", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void saveUserToDatabase(String userId, UserModel userModel) {
        database.getReference("user_details").child(userId).setValue(userModel).addOnCompleteListener(task -> {
            if (task.isSuccessful()) {
                sendEmailVerification();
            } else {
                loadingDialog.dismiss();
                Toast.makeText(SignUpActivity.this, task.getException() != null ? task.getException().getMessage() : "Failed to save user details", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void sendEmailVerification() {
        auth.getCurrentUser().sendEmailVerification().addOnCompleteListener(task -> {
            loadingDialog.dismiss();
            if (task.isSuccessful()) {
                Toast.makeText(SignUpActivity.this, "Registered successfully", Toast.LENGTH_SHORT).show();
                Intent intent=new Intent(SignUpActivity.this, MainActivity.class);
                startActivity(intent);
                finish();

            } else {
                Toast.makeText(SignUpActivity.this, task.getException() != null ? task.getException().getMessage() : "Failed to send verification email", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
