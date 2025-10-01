package com.example.coin_flip_app;

import androidx.appcompat.app.AppCompatActivity;
import java.util.Random;
import android.os.Bundle;
import android.view.View;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.view.animation.DecelerateInterpolator;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    public static final Random RANDOM = new Random();
    private ImageView coin;
    private Button btn_flip;
    private Button btn_head;
    private Button btn_tails;
    public TextView score;

    public int score_num = 0;
    private boolean result = true;
    private boolean predict =true;

    @Override
    protected void onCreate(Bundle saveInstanceState) {
        super.onCreate(saveInstanceState);
        setContentView(R.layout.activity_main);
        coin = (ImageView) findViewById(R.id.coinH);
        score = (TextView) findViewById(R.id.score_txt);
        score.setText("Score:0");

        btn_head = (Button) findViewById(R.id.Head_btn);
        btn_head.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view){
                predict = true;
            }
        });
        btn_tails = (Button) findViewById(R.id.Tails_btn);
        btn_tails.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view){
                predict = false;
            }
        });

        btn_flip = (Button) findViewById(R.id.btn1);
        btn_flip.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                flipCoin();
            }

        });
    }

    private void flipCoin() {
        Animation fadeOut = new AlphaAnimation(1, 0);
        fadeOut.setInterpolator(new AccelerateInterpolator());
        fadeOut.setDuration(1000);
        fadeOut.setFillAfter(true);
        fadeOut.setAnimationListener(new Animation.AnimationListener() {
            @Override
            public void onAnimationStart(Animation animation) {

            }

            @Override
            public void onAnimationEnd(Animation animation) {
            //    coin.setImageResource(RANDOM.nextFloat() > 0.5f ? R.drawable.pound_tails : R.drawable.pound_heads);

                if(RANDOM.nextFloat() >0.5f){
                    coin.setImageResource(R.drawable.pound_tails);
                    result = false;
                }else{
                    coin.setImageResource(R.drawable.pound_heads);
                    result = true;
                }

                if(predict == result){
                    score_num++;
                }

                Animation fadeIn = new AlphaAnimation(0, 1);
                fadeIn.setInterpolator(new DecelerateInterpolator());
                fadeIn.setDuration(3000);
                fadeIn.setFillAfter(true);
                coin.startAnimation(fadeIn);

            }

            @Override
            public void onAnimationRepeat(Animation animation) {

            }

        });
        coin.startAnimation(fadeOut);
        score.setText("Score: " + Integer.toString(score_num));
    }
}











