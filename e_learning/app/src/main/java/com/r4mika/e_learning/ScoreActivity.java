package com.r4mika.e_learning;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.r4mika.e_learning.databinding.ActivityScoreBinding;
import java.util.concurrent.TimeUnit;

public class ScoreActivity extends AppCompatActivity {

    ActivityScoreBinding binding;
    private long timeTaken;

    private int totalQuestions,correctAnsw,wrongAnsw,skipQuestion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding=ActivityScoreBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        Window window=this.getWindow();
        window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
        window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
        window.setStatusBarColor(getResources().getColor(R.color.white));


        totalQuestions=getIntent().getIntExtra("total_questions",0);
        correctAnsw=getIntent().getIntExtra("correct",0);
        wrongAnsw=getIntent().getIntExtra("wrong",0);

        String remainingTime = String.format("%02d:%02d min",
                TimeUnit.MILLISECONDS.toMinutes(timeTaken),
                TimeUnit.MILLISECONDS.toSeconds(timeTaken) -
                        TimeUnit.MINUTES.toSeconds(TimeUnit.MILLISECONDS.toMinutes(timeTaken)));



        binding.timeTaken.setText(remainingTime);

        skipQuestion=(totalQuestions-(correctAnsw+wrongAnsw));

        binding.question.setText(totalQuestions+"");
        binding.txtCorrect.setText(correctAnsw+"");
        binding.txtWrong.setText(wrongAnsw+"");
        binding.txtSkip.setText(skipQuestion+"");
        binding.score.setText(correctAnsw+"");

        binding.btnReAttempt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                onBackPressed();
            }
        });
        binding.btnExit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent=new Intent(ScoreActivity.this,Quiz.class);
                intent.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP);
                startActivity(intent);
            }
        });

    }
}