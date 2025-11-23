package rubengarcia.practicaejerciciospinner;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText txtPrecio;
    private Spinner spSpinner;

    private Button btnEnviar;

    private TextView lblResultadoTotal;

    private ActivityResultLauncher<Intent> launcherConvertir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        inicializarVistas();
        inializarLauncher();


        btnEnviar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                double precio = Double.parseDouble(txtPrecio.getText().toString());
                String opcionSeleccionada = spSpinner.getSelectedItem().toString();

                Intent intent = new Intent(MainActivity.this, NumeroActivity.class);
                intent.putExtra("precio", precio);
                intent.putExtra("spinner", opcionSeleccionada);
                launcherConvertir.launch(intent);

            }
        });



    }

    private void inializarLauncher() {
        launcherConvertir =registerForActivityResult(new ActivityResultContracts.StartActivityForResult(), new ActivityResultCallback<ActivityResult>() {
            @Override
            public void onActivityResult(ActivityResult o) {

                if(o.getResultCode() == RESULT_OK){

                    if (o.getData() != null){

                        Intent intent = o.getData();

                        double resultado = intent.getDoubleExtra("resultado", 0.0);
                        String mensaje = intent.getStringExtra("mensaje");

                        lblResultadoTotal.setText("Resultado: " + resultado + "\n" + mensaje);

                    }else {
                        Toast.makeText(MainActivity.this, "NO HAY DATOS", Toast.LENGTH_SHORT).show();

                    }

                }else {
                    Toast.makeText(MainActivity.this, "VENTANA CANCELADA", Toast.LENGTH_SHORT).show();
                }

            }
        });


    }

    private void inicializarVistas() {
        txtPrecio = findViewById(R.id.txtPrecioMain);
        spSpinner = findViewById(R.id.spSpinner);
        btnEnviar = findViewById(R.id.btnEnviarMain);
        lblResultadoTotal = findViewById(R.id.lblResultadoMain);
    }
}