package com.r4mika.ready4studyadminpannel;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import com.r4mika.ready4studyadminpannel.Quiz.QuizMaintainActivity;
import com.r4mika.ready4studyadminpannel.Video.VideoMaintainActivity;
public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Find buttons by ID
        findViewById(R.id.quiz_maintain).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start the QuizMaintainActivity
                Intent intent = new Intent(MainActivity.this, QuizMaintainActivity.class);
                startActivity(intent);
            }
        });

        //for video maintenance
        findViewById(R.id.video_maintain).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Start the VideoMaintainActivity
                Intent intent = new Intent(MainActivity.this, VideoMaintainActivity.class);
                startActivity(intent);
            }
        });

        findViewById(R.id.reel_maintain).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, ReelsActivity.class);
                startActivity(intent);
            }
        });

        findViewById(R.id.uploadnotes).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, UploadNotesActivity.class);
                startActivity(intent);
            }
        });
        findViewById(R.id.notification).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, SendNotificationActivity.class);
                startActivity(intent);
            }
        });

        findViewById(R.id.liveclass).setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, OpenLive.class);
                startActivity(intent);
            }
        });


    }
}
