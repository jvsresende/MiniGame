package br.com.joao.minigame;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MenuActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu);
        TelaUtil.ajustarBordas(findViewById(R.id.raiz));

        Button btnJogar = findViewById(R.id.btnJogar);
        Button btnFases = findViewById(R.id.btnFases);
        Button btnRanking = findViewById(R.id.btnRanking);
        Button btnSair = findViewById(R.id.btnSair);

        btnJogar.setOnClickListener(v -> iniciarJogo(1));
        btnFases.setOnClickListener(v ->
                Toast.makeText(this, "Em breve", Toast.LENGTH_SHORT).show());   // Etapa 12
        btnRanking.setOnClickListener(v ->
                Toast.makeText(this, "Em breve", Toast.LENGTH_SHORT).show());   // Etapa 13
        btnSair.setOnClickListener(v -> finish());
    }

    private void iniciarJogo(int fase) {
        Intent intent = new Intent(this, GameActivity.class);
        intent.putExtra(GameActivity.EXTRA_FASE, fase);
        intent.putExtra(GameActivity.EXTRA_PONTOS, 0);
        startActivity(intent);
    }
}