package com.NoamRaovfogel.noamfirstapp;

import static android.view.View.INVISIBLE;
import static android.view.View.VISIBLE;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CompoundButton;
import android.widget.SeekBar;
import android.widget.Switch;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity implements View.OnClickListener, CompoundButton.OnCheckedChangeListener, SeekBar.OnSeekBarChangeListener {
    Switch swNoam;
    SeekBar skNoam;
    Button btnIsrael;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });


btnIsrael = findViewById(R.id.btnIsrael);
btnIsrael.setOnClickListener(this);

swNoam = findViewById(R.id.swNoam);
      swNoam.setOnCheckedChangeListener(this);

      skNoam = findViewById(R.id.skNoam);
        skNoam.setOnSeekBarChangeListener(this);

    }

    @Override
    public void onClick(View view) {
        Toast.makeText(this, "ברוכים הבאים", Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onCheckedChanged(@NonNull CompoundButton compoundButton, boolean b) {

        if(b) {
            btnIsrael.setVisibility(VISIBLE);
            Toast.makeText(this, "true", Toast.LENGTH_SHORT).show();
        }
        else
            btnIsrael.setVisibility(INVISIBLE);
        Toast.makeText(this, "false", Toast.LENGTH_SHORT).show();
        }

    @Override
    public void onProgressChanged(SeekBar seekBar, int i, boolean b) {

    }

    @Override
    public void onStartTrackingTouch(SeekBar seekBar) {

    }

    @Override
    public void onStopTrackingTouch(SeekBar seekBar) {

    }
}
