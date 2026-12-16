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

    EditText etMin;
    EditText etMax;
    ImageView trophy;

    int secretnumber;
    int counter = 0;
    int min;
    int max;

    boolean gameover = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initVies();
        setListeners();

        // בתחילת האפליקציה עדיין אין משחק פעיל
        etMin.setEnabled(true);
        etMax.setEnabled(true);

        btnCheck.setEnabled(false);
        btnMinus10.setEnabled(false);
        btnPlus10.setEnabled(false);
    }

    private void initVies() {

        btnCheck = findViewById(R.id.btnCheck);
        btnNewGame = findViewById(R.id.btnNewGame);

        etGuess = findViewById(R.id.etGuess);

        tvMessage = findViewById(R.id.tvMessage);
        tvCounter = findViewById(R.id.tvCounter);

        btnMinus10 = findViewById(R.id.btnMinus10);
        btnPlus10 = findViewById(R.id.btnPlus10);

        trophy = findViewById(R.id.ivTrophy);

        etMin = findViewById(R.id.etMin);
        etMax = findViewById(R.id.etMax);
    }

    private void setListeners() {

        btnCheck.setOnClickListener(this);
        btnNewGame.setOnClickListener(this);
        btnMinus10.setOnClickListener(this);
        btnPlus10.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {

        // בדיקת ניחוש
        if (view == btnCheck) {

            if (gameover)
                return;

            String input = etGuess.getText().toString();

            if (input.isEmpty()) {
                tvMessage.setText("הכנס מספר בבקשה");
                return;
            }

            int guess;

            try {
                guess = Integer.parseInt(input);
            } catch (NumberFormatException e) {
                tvMessage.setText("הכנס מספר תקין");
                return;
            }

            if (guess < min || guess > max) {
                tvMessage.setText("הכנס מספר בין " + min + " ל-" + max);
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

                // פתיחת שדות הטווח לאחר סיום המשחק
                etMin.setEnabled(true);
                etMax.setEnabled(true);
            }

            // אם הניחוש שגוי
            else {

                int distance = Math.abs(guess - secretnumber);

                String hint;

                if (distance <= 5) {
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

                    // פתיחת שדות הטווח לאחר סיום המשחק
                    etMin.setEnabled(true);
                    etMax.setEnabled(true);
                }
            }
        }

        // התחלת משחק חדש
        if (view == btnNewGame) {
            newgame();
        }

        // הורדת 10
        if (view == btnMinus10 && !gameover) {

            String input = etGuess.getText().toString();

            if (!input.isEmpty()) {

                try {
                    int number = Integer.parseInt(input);

                    if (number - 10 >= min) {
                        number = number - 10;
                        etGuess.setText(String.valueOf(number));
                    }

                } catch (NumberFormatException e) {
                    tvMessage.setText("הכנס מספר תקין");
                }
            }
        }

        // הוספת 10
        if (view == btnPlus10 && !gameover) {

            String input = etGuess.getText().toString();

            if (!input.isEmpty()) {

                try {
                    int number = Integer.parseInt(input);

                    if (number + 10 <= max) {
                        number = number + 10;
                        etGuess.setText(String.valueOf(number));
                    }

                } catch (NumberFormatException e) {
                    tvMessage.setText("הכנס מספר תקין");
                }
            }
        }
    }

    public void newgame() {

        String minInput = etMin.getText().toString().trim();
        String maxInput = etMax.getText().toString().trim();

        // בדיקה שהמשתמש הכניס את שני המספרים
        if (minInput.isEmpty() || maxInput.isEmpty()) {

            tvMessage.setText("הכנס מספר מינימום ומקסימום");
            return;
        }

        try {

            min = Integer.parseInt(minInput);
            max = Integer.parseInt(maxInput);

        } catch (NumberFormatException e) {

            tvMessage.setText("הכנס מספרים תקינים");
            return;
        }

        // בדיקה שהמינימום קטן מהמקסימום
        if (min >= max) {

            tvMessage.setText("המינימום חייב להיות קטן מהמקסימום");
            return;
        }

        // הגרלת מספר אקראי בתחום שהמשתמש בחר
        secretnumber = (int) (Math.random() * ((long) max - min + 1)) + min;

        // איפוס המשחק
        counter = 0;
        gameover = false;

        // הצגת הממוצע בין המינימום למקסימום
        int average = (int) (((long) min + max) / 2);

        etGuess.setText(String.valueOf(average));

        tvCounter.setText("מספר ניסיונות: 0");

        tvMessage.setText("בהצלחה! נסה לנחש");
        tvMessage.setTextColor(Color.WHITE);

        // נעילת שדות המינימום והמקסימום
        etMin.setEnabled(false);
        etMax.setEnabled(false);

        // הפעלת הכפתורים
        btnCheck.setEnabled(true);
        btnMinus10.setEnabled(true);
        btnPlus10.setEnabled(true);

        // הסתרת הגביע
        trophy.setVisibility(View.GONE);
    }
}
