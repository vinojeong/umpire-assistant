package com.example.umpireassistant;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.umpireassistant.R;

public class GameActivity extends AppCompatActivity {

    Intent intent;
    TextView txtPlayer1Name, txtPlayer2Name,
            txtPlayer1Score, txtPlayer2Score,
            txtPlayer1Name2, txtPlayer2Name2,
            txtPlayer1GameScore, txtPlayer2GameScore,
            txtTiebreaker, txtWinnerName, txtFinal;
    Button btnAddPoint1, btnAddPoint2;

    final Object[] GAME_SCORE = {0, 15, 30, 40, "ADV"};

    public int player1GameScore, player2GameScore = 0;
    public int player1SetScore, player2SetScore = 0;
    public boolean isDeuce = false;
    public boolean isTiebreaker = false;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_game);

        txtPlayer1Name = findViewById(R.id.txtPlayer1Name);
        txtPlayer2Name = findViewById(R.id.txtPlayer2Name);
        txtWinnerName = findViewById(R.id.txtWinnerName);
        txtTiebreaker = findViewById(R.id.txtTiebreaker);
        txtFinal = findViewById(R.id.txtFinal);

        intent = getIntent();

        txtPlayer1Name.setText(intent.getExtras().getString("player1Name"));
        txtPlayer2Name.setText(intent.getExtras().getString("player2Name"));

        txtPlayer1Name2 = findViewById(R.id.txtPlayer1Name2);
        txtPlayer2Name2 = findViewById(R.id.txtPlayer2Name2);

        txtPlayer1Name2.setText(intent.getExtras().getString("player1Name"));
        txtPlayer2Name2.setText(intent.getExtras().getString("player2Name"));

        txtPlayer1Score = findViewById(R.id.txtPlayer1Score);
        txtPlayer2Score = findViewById(R.id.txtPlayer2Score);

        txtPlayer1GameScore = findViewById(R.id.txtPlayer1GameScore);
        txtPlayer2GameScore = findViewById(R.id.txtPlayer2GameScore);

        btnAddPoint1 = findViewById(R.id.btnAddPoint1);
        //PLAYER 1
        btnAddPoint1.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View view) {

                if(!isTiebreaker) {
                    if (!isDeuce) {
                        player1GameScore++;
                        if (player1GameScore == 3 && player2GameScore == 3) {
                            deuce();
                        }
                        if (player1GameScore > 3 && (Math.abs(player2GameScore - player1GameScore) >= 2)) {
                            //alert set win, push score to set table
                            updateScore(1);
                        } else {
                            txtPlayer1GameScore.setText(Integer.toString((Integer) (GAME_SCORE[player1GameScore])));
                        }
                    } else { //IF DEUCE, Add/drop advantage
                        if (player2GameScore == 4) {
                            player2GameScore--;
                            txtPlayer2GameScore.setText(Integer.toString((Integer) (GAME_SCORE[player2GameScore])));
                            deuce();
                        } else {
                            player1GameScore++;
                            if (player1GameScore > 4) {
                                //alert game win, push score to set table
                                updateScore(1);
                            } else {
                                txtPlayer1GameScore.setText(GAME_SCORE[player1GameScore].toString());
                            }

                        }

                    }
                }   else    {//IF TIEBREAKER
                    player1GameScore++;
                    txtPlayer1GameScore.setText(Integer.toString(player1GameScore));
                    if(player1GameScore == 7 && (Math.abs(player1GameScore - player2GameScore) > 1)) {
                        updateScore(1);
                    } else if (player1GameScore >= 6 && player2GameScore >= 6)  {
                        if(Math.abs(player1GameScore - player2GameScore) > 1)    {
                            updateScore(1);
                        }
                    }
                }
            }


        });

        btnAddPoint2 = findViewById(R.id.btnAddPoint2);
        //PLAYER 2
        btnAddPoint2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(!isTiebreaker){
                    if(!isDeuce){
                        player2GameScore++;
                        if(player1GameScore == 3 && player2GameScore == 3) {
                            deuce();
                        }
                        if (player2GameScore > 3 && ( Math.abs(player2GameScore-player1GameScore) >= 2) )   {
                            //alert game win, push score to set table
                            updateScore(2);
                        } else  {
                            txtPlayer2GameScore.setText(Integer.toString((Integer)GAME_SCORE[player2GameScore]));

                        }
                    } else { //IF DEUCE, Add/drop advantage
                        if(player1GameScore == 4) {
                            player1GameScore--;
                            txtPlayer1GameScore.setText(Integer.toString((Integer)(GAME_SCORE[player1GameScore])));
                            deuce();
                        } else  {
                            player2GameScore++;
                            if(player2GameScore > 4)    {
                                //alert game win, push score to set table
                                updateScore(2);
                            } else {
                                txtPlayer2GameScore.setText(GAME_SCORE[player2GameScore].toString());
                            }

                        }

                    }
                } else    {//IF TIEBREAKER
                    player2GameScore++;
                    txtPlayer2GameScore.setText(Integer.toString(player2GameScore));
                    if(player2GameScore == 7 && (Math.abs(player1GameScore - player2GameScore) > 1)) {
                        updateScore(2);
                    } else if (player1GameScore >= 6 && player2GameScore >= 6)  {
                        if(Math.abs(player1GameScore - player2GameScore) > 1)    {
                            updateScore(2);
                        }
                    }
                }

            }
        });

        gameStart();
    }
    
    public void gameStart() {
        Toast.makeText(this, "Game Started", Toast.LENGTH_LONG).show();

    }

    public void deuce(){
        Toast.makeText(this, "Deuce", Toast.LENGTH_LONG).show();
        isDeuce = true;
    }

    public void updateScore(int player) {
        Toast.makeText(this, "Game Finished", Toast.LENGTH_SHORT).show();
        resetGameScore();
        isDeuce = false;
        isTiebreaker = false;
        if(player == 1) {
            player1SetScore++;
            txtPlayer1Score.setText(Integer.toString(player1SetScore));
        } else if(player == 2)  {
            player2SetScore++;
            txtPlayer2Score.setText(Integer.toString(player2SetScore));
        }
        closeMatch();
    }

    public void resetGameScore() {
        player1GameScore = 0;
        player2GameScore = 0;
        txtPlayer1GameScore.setText(GAME_SCORE[player1GameScore].toString());
        txtPlayer2GameScore.setText(GAME_SCORE[player2GameScore].toString());
    }

    public void closeMatch()    {
        if(player1SetScore == 7)    {
            displayMatchEnd();
        } else if (player2SetScore == 7) {
            displayMatchEnd();
        }
        //Ignore tiebreaker:
        if( (player1SetScore >= 6 || player2SetScore >= 6 ) && (Math.abs(player1SetScore-player2SetScore) > 1) ) {
            displayMatchEnd();
        } else if (player1SetScore == 6 && player2SetScore == 6)    {
            //Tiebreaker
            Toast.makeText(this, "Tiebreaker", Toast.LENGTH_LONG).show();
            isTiebreaker = true;
            txtTiebreaker.setText("tiebreaker");
        }
    }

    public void displayMatchEnd()   {
        AlertDialog.Builder builder = new AlertDialog.Builder(this);
        builder.setTitle("Match Finished");

        final View endMatchLayout
                = getLayoutInflater()
                .inflate(
                        R.layout.end_match_layout, null);
        builder.setView(endMatchLayout);

        txtWinnerName = endMatchLayout.findViewById(R.id.txtWinnerName);
        txtFinal = endMatchLayout.findViewById(R.id.txtFinal);

        builder.setPositiveButton("OK", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                Intent intent = new Intent(GameActivity.this, MainActivity.class);
                startActivity(intent);
            }
        });

//        if(player1SetScore >=6 )    {
//            txtWinnerName.setText(txtPlayer1Name.getText().toString());
//        } else if (player2SetScore >= 6 )   {
//            txtWinnerName.setText(txtPlayer2Name.getText().toString());
//        }

        if(player1SetScore > player2SetScore)   {
            txtWinnerName.setText(txtPlayer1Name.getText().toString());
            String score = Integer.toString(player1SetScore) + " - " + Integer.toString(player2SetScore);
            txtFinal.setText(score);
        } else if (player2SetScore > player1GameScore)  {
            txtWinnerName.setText(txtPlayer2Name.getText().toString());
            txtFinal.setText(Integer.toString(player2SetScore) + " - " + Integer.toString(player1SetScore));
        }


        AlertDialog dialog = builder.create();
        dialog.show();
    }
//    public void tiebreaker()    {
//
//    }


}