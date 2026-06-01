package com.example.umpireassistant;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import com.example.umpireassistant.R;

public class SetupActivity extends AppCompatActivity {

    EditText txtPlayer1, txtPlayer2;
    Button btnOneSet, btnThreeSet;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_setup);

        txtPlayer1 = findViewById(R.id.txtPlayer1);
        txtPlayer2 = findViewById(R.id.txtPlayer2);

        btnOneSet = findViewById(R.id.btnOneSet);
        btnOneSet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(SetupActivity.this, GameActivity.class);
                intent.putExtra("player1Name", txtPlayer1.getText().toString());
                intent.putExtra("player2Name", txtPlayer2.getText().toString());
                startActivity(intent);
            }
        });

        btnThreeSet = findViewById(R.id.btnThreeSet);
        btnThreeSet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
//                Intent intent = new Intent(SetupActivity.this, GameActivity2.class);
//                intent.putExtra("player1Name", txtPlayer1.getText().toString());
//                intent.putExtra("player2Name", txtPlayer2.getText().toString());
//                startActivity(intent);
            }
        });

    }
}