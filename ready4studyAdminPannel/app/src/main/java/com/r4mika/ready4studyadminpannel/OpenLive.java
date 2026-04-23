package com.r4mika.ready4studyadminpannel;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.textfield.TextInputEditText;

import java.util.Random;
import java.util.UUID;

public class OpenLive extends AppCompatActivity {

    Button goLiveBtn;
    TextInputEditText nameInput;
    String liveId, name, userID;
    SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_open_live);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        sharedPreferences = getSharedPreferences("name_pref", Context.MODE_PRIVATE);

        goLiveBtn = findViewById(R.id.go_live_btn);
        nameInput = findViewById(R.id.live_name_input);

        // previously saved name
        nameInput.setText(sharedPreferences.getString("name", ""));

        goLiveBtn.setOnClickListener(v -> {

            name = nameInput.getText().toString().trim();

            if (name.isEmpty()) {
                nameInput.setError("Name is required");
                nameInput.requestFocus();
                return;
            }

            startMeeting();
        });
    }

    void startMeeting() {

        sharedPreferences.edit().putString("name", name).apply();

        boolean isHost = true;

        // 🔥 Auto generate live ID
        liveId = generateLiveID();

        userID = UUID.randomUUID().toString();

        // 🔥 Show ID to admin
        Toast.makeText(this, "Live Started! ID: " + liveId, Toast.LENGTH_LONG).show();

        Intent intent = new Intent(OpenLive.this, LiveActivity.class);
        intent.putExtra("user_id", userID);
        intent.putExtra("name", name);
        intent.putExtra("live_id", liveId);
        intent.putExtra("host", isHost);
        startActivity(intent);
    }

    // 🔥 Better ID generator (always 5 digit)
    String generateLiveID() {
        return String.valueOf(10000 + new Random().nextInt(90000));
    }
}