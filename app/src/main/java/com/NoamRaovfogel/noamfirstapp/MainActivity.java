
package com.NoamRaovfogel.noamfirstapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    Button btnNewGame;
    Button btnCheck;
    EditText etGuess;
    TextView tvCounter;
    TextView tvMessage;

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

            if (guess > secretnumber) {
                tvMessage.setText("המספר גדול מדי, נסה מספר קטן יותר ⬇️");
            }
            else if (guess < secretnumber) {
                tvMessage.setText("המספר קטן מדי, נסה מספר גדול יותר ⬆️");
            }
            else {
                tvMessage.setText("כל הכבוד! גילית את המספר הנכון ב-"
                        + counter + " ניסיונות!");
                gameover = true;
            }
        }

        if (view == btnNewGame) {
            newgame();
        }
    }

    public void newgame() {

        secretnumber = (int)(Math.random() * 100) + 1;

        counter = 0;
        gameover = false;

        etGuess.setText("");
        tvCounter.setText("מספר ניסיונות: 0");
        tvMessage.setText("בהצלחה! נסה לנחש ");
    }
}
