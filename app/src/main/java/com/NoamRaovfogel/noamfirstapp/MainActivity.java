
package com.NoamRaovfogel.noamfirstapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.ImageView;
import android.graphics.Color;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    Button btnNewGame;
    Button btnCheck;
    EditText etGuess;
    TextView tvCounter;
    TextView tvMessage;

    Button btnMinus10;
    Button btnPlus10;

    ImageView trophy;

    int secretnumber;
    int counter = 0;
    boolean gameover = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnCheck = findViewById(R.id.btnCheck);
        btnCheck.setOnClickListener(this);

        btnNewGame = findViewById(R.id.btnNewGame);
        btnNewGame.setOnClickListener(this);

        etGuess = findViewById(R.id.etGuess);
        tvMessage = findViewById(R.id.tvMessage);
        tvCounter = findViewById(R.id.tvCounter);

        btnMinus10 = findViewById(R.id.btnMinus10);
        btnMinus10.setOnClickListener(this);

        btnPlus10 = findViewById(R.id.btnPlus10);
        btnPlus10.setOnClickListener(this);

        trophy = findViewById(R.id.ivTrophy);

        newgame();
    }

    @Override
    public void onClick(View view) {

        if (view == btnCheck) {

            if (gameover)
                return;

            String input = etGuess.getText().toString();

            if (input.isEmpty()) {
                tvMessage.setText("הכנס מספר בבקשה");
                return;
            }

            int guess = Integer.parseInt(input);

            if (guess < 1 || guess > 100) {
                tvMessage.setText("הכנס מספר בין 1 ל-100");
                return;
            }

            counter++;

            tvCounter.setText("מספר ניסיונות: " + counter);

            // בדיקה אם המשתמש הצליח
            if (guess == secretnumber) {

                tvMessage.setTextColor(Color.GREEN);

                tvMessage.setText("כל הכבוד! גילית את המספר הנכון ב-"
                        + counter + " ניסיונות!");

                gameover = true;

                trophy.setVisibility(View.VISIBLE);

                btnCheck.setEnabled(false);
                btnMinus10.setEnabled(false);
                btnPlus10.setEnabled(false);
            }

            // אם הניחוש שגוי
            else {

                int distance = Math.abs(guess - secretnumber);

                String hint = "";

                if (distance >= 1 && distance <= 5) {
                    hint = "🔥 רותח";
                }
                else if (distance <= 10) {
                    hint = "☀️ חם";
                }
                else if (distance <= 20) {
                    hint = "💧 קר";
                }
                else {
                    hint = "❄️ קפוא";
                }

                if (guess > secretnumber) {
                    tvMessage.setText("המספר גדול מדי! ⬇️ " + hint);
                }
                else {
                    tvMessage.setText("המספר קטן מדי! ⬆️ " + hint);
                }

                tvMessage.setTextColor(Color.RED);

                // בדיקה אם נגמרו 10 הניסיונות
                if (counter == 10) {

                    tvMessage.setText("הפסדת! המספר שהוגרל היה: "
                            + secretnumber);

                    gameover = true;

                    btnCheck.setEnabled(false);
                    btnMinus10.setEnabled(false);
                    btnPlus10.setEnabled(false);
                }
            }
        }

        if (view == btnNewGame) {
            newgame();
        }

        if (view == btnMinus10) {

            String input = etGuess.getText().toString();

            if (!input.isEmpty()) {

                int number = Integer.parseInt(input);

                if (number >= 11 && number <= 100) {
                    number = number - 10;
                    etGuess.setText(String.valueOf(number));
                }
            }
        }

        if (view == btnPlus10) {

            String input = etGuess.getText().toString();

            if (!input.isEmpty()) {

                int number = Integer.parseInt(input);

                if (number >= 1 && number <= 90) {
                    number = number + 10;
                    etGuess.setText(String.valueOf(number));
                }
            }
        }
    }

    public void newgame() {

        secretnumber = (int)(Math.random() * 100) + 1;

        counter = 0;
        gameover = false;

        etGuess.setText("");

        tvCounter.setText("מספר ניסיונות: 0");

        tvMessage.setText("בהצלחה! נסה לנחש");
        tvMessage.setTextColor(Color.WHITE);

        btnCheck.setEnabled(true);
        btnMinus10.setEnabled(true);
        btnPlus10.setEnabled(true);

        trophy.setVisibility(View.GONE);
    }
}
