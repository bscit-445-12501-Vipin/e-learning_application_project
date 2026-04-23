package com.r4mika.e_learning.Fragment;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.fragment.app.Fragment;

import com.google.android.material.textfield.TextInputEditText;
import com.r4mika.e_learning.LiveActivity;
import com.r4mika.e_learning.R;

import java.util.UUID;

public class LiveFragment extends Fragment {

    Button goLiveBtn;
    TextInputEditText liveIdInput, nameInput;
    String liveId, name, userID;
    SharedPreferences sharedPreferences;

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_live, container, false);

        sharedPreferences = getContext().getSharedPreferences("name_pref", Context.MODE_PRIVATE);

        goLiveBtn = view.findViewById(R.id.go_live_btn);
        liveIdInput = view.findViewById(R.id.live_id_input);
        nameInput = view.findViewById(R.id.live_name_input);

        // Set saved name
        nameInput.setText(sharedPreferences.getString("name", ""));

        // Button text fix
        goLiveBtn.setText("Join Live");

        goLiveBtn.setOnClickListener(v -> {

            name = nameInput.getText().toString().trim();
            liveId = liveIdInput.getText().toString().trim();

            // ✅ Name validation
            if (TextUtils.isEmpty(name)) {
                nameInput.setError("Name is required");
                nameInput.requestFocus();
                return;
            }

            // ✅ Live ID validation (IMPORTANT)
            if (TextUtils.isEmpty(liveId) || liveId.length() != 5) {
                liveIdInput.setError("Enter valid 5 digit Live ID");
                liveIdInput.requestFocus();
                return;
            }

            startMeeting();
        });

        return view;
    }

    void startMeeting() {

        sharedPreferences.edit().putString("name", name).apply();

        // ❌ USER NEVER HOST
        boolean isHost = false;

        userID = UUID.randomUUID().toString();

        Intent intent = new Intent(getActivity(), LiveActivity.class);
        intent.putExtra("user_id", userID);
        intent.putExtra("name", name);
        intent.putExtra("live_id", liveId);
        intent.putExtra("host", isHost);
        startActivity(intent);
    }
}