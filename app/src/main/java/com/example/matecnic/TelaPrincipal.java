package com.example.matecnic;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;


import androidx.appcompat.app.AppCompatActivity;


public class TelaPrincipal extends AppCompatActivity {

    private ImageButton logoutBtt;
    private Button picagembtt;
    private Button feriasbtt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela_principal);
        logoutBtt = findViewById(R.id.logout);
        picagembtt = findViewById(R.id.picagem);
        feriasbtt = findViewById(R.id.ferias);


        logoutBtt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(TelaPrincipal.this,MainActivity.class);
                startActivity(intent);
            }
        });


        picagembtt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(TelaPrincipal.this,TelaPicagem.class);
                startActivity(intent);
            }
        });


        feriasbtt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(TelaPrincipal.this,TelaFerias.class);
                startActivity(intent);
            }
        });



    }
}
