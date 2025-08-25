package com.view.dicegame;


import android.os.Bundle;
import android.widget.Button;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    private ImageView dice1, dice2;
    private Button rollButton;

    private int[] diceImages = {
            R.drawable.dice1,
            R.drawable.dice2,
            R.drawable.dice3,
            R.drawable.dice4,
            R.drawable.dice5,
            R.drawable.dice6
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dice1 = findViewById(R.id.dice1);
        dice2 = findViewById(R.id.dice2);
        rollButton = findViewById(R.id.rollButton);

        rollButton.setOnClickListener(v -> rollDice());
    }

    private void rollDice() {
        Random random = new Random();
        int roll1 = random.nextInt(6); // 0-5
        int roll2 = random.nextInt(6);

        dice1.setImageResource(diceImages[roll1]);
        dice2.setImageResource(diceImages[roll2]);
    }
}
