package com.r4mika.e_learning;

import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.ismaeldivita.chipnavigation.ChipNavigationBar;
import com.r4mika.e_learning.Fragment.ChatFragment;
import com.r4mika.e_learning.Fragment.HomeFragment;
import com.r4mika.e_learning.Fragment.LiveFragment;
import com.r4mika.e_learning.Fragment.ProfileFragment;
import com.r4mika.e_learning.Fragment.QuizFragment;
import com.r4mika.e_learning.Fragment.reelFragment;
import com.r4mika.e_learning.databinding.ActivityMainBinding;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;


public class MainActivity extends AppCompatActivity {

    ActivityMainBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        binding=ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Window window=this.getWindow();
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
       window.setStatusBarColor(getResources().getColor(R.color.white));

        binding.chipNavigationBar.setItemSelected(R.layout.fragment_home,true);
        getSupportFragmentManager().beginTransaction().replace(R.id.container,new HomeFragment()).commit();

        //for notification button
        binding.notification.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                fetchNotifications();
            }
        });

        // for menu button
        binding.menuBtn.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                binding.toolbarTittle.setText("Profile");
                loadFragment(new ProfileFragment());
                binding.chipNavigationBar.setItemSelected(R.id.profile, true); // Optional: Highlight profile in bottom navigation
            }
        });

        //for fragment name change
        binding.chipNavigationBar.setOnItemSelectedListener(new ChipNavigationBar.OnItemSelectedListener() {
            @Override
            public void onItemSelected(int i) {

                if(i==R.id.home)
                {
                    binding.toolbarTittle.setText("Skill Share");
                    loadFragment(new HomeFragment());
                }
                else if(i==R.id.live)
                {
                    binding.toolbarTittle.setText("Live");
                    loadFragment(new LiveFragment());
                }
                else if(i==R.id.quiz)
                {
                    binding.toolbarTittle.setText("Quiz");
                    loadFragment(new QuizFragment());
                }
                else if(i==R.id.reel)
                {
                    binding.toolbarTittle.setText("Reels");
                    loadFragment(new reelFragment());
                }
                else if(i==R.id.chat)
                {
                    binding.toolbarTittle.setText("Chat");
                    loadFragment(new ChatFragment());
                }
                else if(i==R.id.profile)
                {
                    binding.toolbarTittle.setText("Profile");
                    loadFragment(new ProfileFragment());
                }
            }
        });
    }

    //load and show fragment
    private void loadFragment(Fragment fragment) {

        FragmentManager fragmentManager=getSupportFragmentManager();
        FragmentTransaction fragmentTransaction=fragmentManager.beginTransaction();
        fragmentTransaction.replace(R.id.container,fragment);
        fragmentTransaction.commit();
     }
     private void fetchNotifications() {
        DatabaseReference notificationRef = FirebaseDatabase.getInstance().getReference("Notifications");

        notificationRef.addListenerForSingleValueEvent(new ValueEventListener() {
            @Override
            public void onDataChange(DataSnapshot dataSnapshot) {
                StringBuilder notifications = new StringBuilder();

                if (dataSnapshot.exists()) {
                    for (DataSnapshot snapshot : dataSnapshot.getChildren()) {
                        String message = snapshot.child("message").getValue(String.class);
                        String timestamp = snapshot.child("timestamp").getValue(String.class);

                        if (message != null && timestamp != null) {
                            notifications.append("🟢 ").append(message).append("\n📅 ").append(timestamp).append("\n\n");
                        }
                    }
                    showNotificationDialog(notifications.toString());
                } else {
                    showNotificationDialog("No notifications available");
                }
            }

            @Override
            public void onCancelled(DatabaseError databaseError) {
                showNotificationDialog("Failed to fetch notifications");
            }
        });
    }

    private void showNotificationDialog(String message) {
        new androidx.appcompat.app.AlertDialog.Builder(this)
                .setTitle("Notifications")
                .setMessage(message)
                .setPositiveButton("OK", null)
                .show();
    }
}