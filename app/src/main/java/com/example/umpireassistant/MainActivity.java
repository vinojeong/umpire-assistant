package com.example.umpireassistant;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import com.example.umpireassistant.R;

public class MainActivity extends AppCompatActivity {

    Button btnStart, btnOneSet, btnThreeSet, btnGlossary;
    EditText txtPlayer1, txtPlayer2;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnStart = findViewById(R.id.btnStart);
        btnOneSet = findViewById(R.id.btnOneSet);
        btnThreeSet = findViewById(R.id.btnThreeSet);
        txtPlayer1 = findViewById(R.id.txtPlayer1);
        txtPlayer2 = findViewById(R.id.txtPlayer2);

        btnGlossary = findViewById(R.id.btnGlossary);
        btnGlossary.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, GlossaryActivity.class);
                startActivity(intent);
            }
        });

        btnStart.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(MainActivity.this, SetupActivity.class);
                startActivity(intent);
            }

        });

    }



//    public void launchIntent(EditText p1, EditText p2) {
//        Intent intent = new Intent(MainActivity.this, SecondActivity.class);
//        intent.putExtra("player1Name", p1.getText().toString());
//        intent.putExtra("player2Name", p2.getText().toString());
//        startActivity(intent);
//    }

//    private void sendDialogDataToActivity(String data)
//    {
//        Intent intent = new Intent(MainActivity.this, SecondActivity.class);
//        startActivity(intent);
//    }

//    public void toOneSet(View view) {
//        Intent intent = new Intent(MainActivity.this, SecondActivity.class);
//        intent.putExtra("player1Name", txtPlayer1.getText().toString());
//        intent.putExtra("player2Name", txtPlayer2.getText().toString());
//        startActivity(intent);
//    }

//    public void toThreeSet(View view) {
//        Intent intent = new Intent(MainActivity.this, SecondActivity.class);
//        startActivity(intent);
//    }


}