package rubengarcia.practicaejerciciospinner;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class NumeroActivity extends AppCompatActivity {

    private TextView lblTotal;
    private Button btnVolver;
    private double resultado = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_numero);

        inicializarVistas();

        double precio = getIntent().getDoubleExtra("precio",0.0);
        String opcionSeleccionada = getIntent().getStringExtra("spinner");

        if (opcionSeleccionada.equalsIgnoreCase("Jamon")){
            resultado = precio * 0.2;
        } else if (opcionSeleccionada.equalsIgnoreCase("Queso")) {
            resultado = precio * 2;
        }else if (opcionSeleccionada.equalsIgnoreCase("Mortadela")){
            resultado = precio * 10;
        }

        lblTotal.setText("Total " + resultado);

        btnVolver.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent();
                intent.putExtra("resultado", resultado);  // <- esto faltaba
                intent.putExtra("mensaje", "¡Esfera detectada en el planeta Namek!");
                setResult(RESULT_OK, intent);
                finish();
            }
        });





    }

    private void inicializarVistas() {
        lblTotal = findViewById(R.id.lblPrecioTotalNumero);
        btnVolver = findViewById(R.id.btnVolverNumero);
    }


}