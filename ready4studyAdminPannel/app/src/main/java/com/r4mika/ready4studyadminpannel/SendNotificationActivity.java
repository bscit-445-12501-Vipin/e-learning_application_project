package com.r4mika.ready4studyadminpannel;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

public class SendNotificationActivity extends AppCompatActivity {

    private EditText editTextNotification;
    private Button sendNotificationButton;
    private RecyclerView notificationRecyclerView;
    private NotificationAdapter notificationAdapter;
    private List<Notification> notificationList;
    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_send_notification);

        editTextNotification = findViewById(R.id.editTextNotification);
        sendNotificationButton = findViewById(R.id.sendNotificationButton);
        notificationRecyclerView = findViewById(R.id.notificationRecyclerView);

        databaseReference = FirebaseDatabase.getInstance().getReference("Notifications");

        notificationRecyclerView.setLayoutManager(new LinearLayoutManager(this));
        notificationList = new ArrayList<>();
//        notificationAdapter = new NotificationAdapter(notificationList);
        notificationAdapter = new NotificationAdapter(this, notificationList);
        notificationRecyclerView.setAdapter(notificationAdapter);

        sendNotificationButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                sendNotification();
            }
        });

        fetchNotifications();
    }

    private void sendNotification() {
        String message = editTextNotification.getText().toString().trim();
        if (message.isEmpty()) {
            Toast.makeText(this, "Please enter a notification message", Toast.LENGTH_SHORT).show();
            return;
        }

        String notificationId = databaseReference.push().getKey();
        String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());

        HashMap<String, Object> notificationData = new HashMap<>();
        notificationData.put("id", notificationId);
        notificationData.put("message", message);
        notificationData.put("timestamp", timestamp);

        databaseReference.child(notificationId).setValue(notificationData)
                .addOnSuccessListener(aVoid -> {
                    Toast.makeText(SendNotificationActivity.this, "Notification sent", Toast.LENGTH_SHORT).show();
                    editTextNotification.setText(""); // Clear input after sending
                })
                .addOnFailureListener(e -> Toast.makeText(SendNotificationActivity.this, "Failed to send notification", Toast.LENGTH_SHORT).show());
    }

    private void fetchNotifications() {
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                notificationList.clear();
                for (DataSnapshot dataSnapshot : snapshot.getChildren()) {
                    Notification notification = dataSnapshot.getValue(Notification.class);
                    notificationList.add(notification);
                }
                notificationAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(SendNotificationActivity.this, "Failed to load notifications", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
