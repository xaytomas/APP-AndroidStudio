package com.example.matecnic;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import android.view.View;
import android.widget.Button;
import android.widget.ImageButton;


public class TelaPicagem extends AppCompatActivity {

    private ImageButton logout3btt;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tela_picagem);
        logout3btt = findViewById(R.id.logout3);

        logout3btt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(TelaPicagem.this,MainActivity.class);
                startActivity(intent);
            }
        });

    }

}