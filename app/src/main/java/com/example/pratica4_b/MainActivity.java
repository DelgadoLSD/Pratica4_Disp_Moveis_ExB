package com.example.pratica4_b;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    TextView texto;
    private float valorLuz;
    private float valorProx;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        texto = findViewById(R.id.txtTeste);

        Intent it = getIntent();
        if (it.hasExtra("VALOR_LUZ") && it.hasExtra("VALOR_PROXIMIDADE")) {
            valorLuz = it.getFloatExtra("VALOR_LUZ", -1f);
            valorProx = it.getFloatExtra("VALOR_PROXIMIDADE", -1f);
            texto.setText("Integração Realizada!\nLuz: " + valorLuz + "\nProx: " + valorProx);
        } else {
            texto.setText("Aplicativo aberto manualmente pelo menu.");
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void devolve_classif(View v) {

        boolean ligaLanterna = false;
        boolean ligaVibr = false;

        if (valorLuz < 20.0f) {
            ligaLanterna = true;
        }

        if (valorProx > 3.0f) {
            ligaVibr = true;
        }

        Intent it = new Intent();
        it.putExtra("LIGA_LANTERNA", ligaLanterna);
        it.putExtra("LIGA_VIBR", ligaVibr);

        setResult(RESULT_OK, it);

        finish();

    }


}