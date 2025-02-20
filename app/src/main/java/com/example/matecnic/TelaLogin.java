package com.example.matecnic;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;


import androidx.appcompat.app.AppCompatActivity;


public class TelaLogin extends AppCompatActivity {

    private Button loginbtt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela_login);
        loginbtt = findViewById(R.id.login);
        loginbtt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(TelaLogin.this,TelaPrincipal.class);
                startActivity(intent);
            }
        });

    }


}