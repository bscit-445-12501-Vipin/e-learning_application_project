package com.r4mika.ready4studyadminpannel.Login;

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
import com.r4mika.ready4studyadminpannel.MainActivity;
import com.r4mika.ready4studyadminpannel.R;
import com.r4mika.ready4studyadminpannel.databinding.ActivitySignInBinding;

public class SignInActivity extends AppCompatActivity {

     ActivitySignInBinding binding;

    FirebaseAuth auth;
    FirebaseDatabase database;
    Dialog loadingDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding=ActivitySignInBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        auth=FirebaseAuth.getInstance();
        database=FirebaseDatabase.getInstance();

        loadingDialog=new Dialog(SignInActivity.this);
        loadingDialog.setContentView(R.layout.loading_dialog);

        if(loadingDialog.getWindow() !=null)
        {
            loadingDialog.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
            loadingDialog.setCancelable(false);
        }

        binding.btnSignIn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String email=binding.edtEmail.getText().toString();
                String password=binding.edtPassword.getText().toString();

                 if (email.isEmpty())
                {
                    binding.edtEmail.setError("Enter your email-id");
                }
                else if (password.isEmpty())
                {
                    binding.edtPassword.setError("Enter your password");
                }
                else
                {
                    signIn(email,password);
                }
            }
        });


        binding.forgotPassword.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent=new Intent(SignInActivity.this,ForgotPasswordActivity.class);
                startActivity(intent);

            }
        });


        if(auth.getCurrentUser()!=null)
        {
            Intent intent=new Intent(SignInActivity.this, MainActivity.class);
            startActivity(intent);
            finish();
        }
    }

    private void signIn(String email, String password) {

        loadingDialog.show();
        auth.signInWithEmailAndPassword(email,password).addOnCompleteListener(new OnCompleteListener<AuthResult>() {
            @Override
            public void onComplete(@NonNull Task<AuthResult> task) {

                if (task.isSuccessful()) {
//                    if (auth.getCurrentUser().isEmailVerified()) {
                        loadingDialog.dismiss();
                        Toast.makeText(SignInActivity.this, "Login successful", Toast.LENGTH_SHORT).show();
                        Intent intent = new Intent(SignInActivity.this, MainActivity.class);
                        startActivity(intent);
                        finish();
//                    } else {
//                        loadingDialog.dismiss();
//                        Toast.makeText(SignInActivity.this, "Your email-id is not so verified first to login", Toast.LENGTH_SHORT).show();
//                    }
                }
                else
                {
                    loadingDialog.dismiss();
                    Toast.makeText(SignInActivity.this,"Please enter valid email or password", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }

}