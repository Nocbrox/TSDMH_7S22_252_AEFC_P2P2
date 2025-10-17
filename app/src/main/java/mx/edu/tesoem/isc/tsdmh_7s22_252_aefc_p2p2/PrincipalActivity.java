package mx.edu.tesoem.isc.tsdmh_7s22_252_aefc_p2p2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class PrincipalActivity extends AppCompatActivity {

    RadioGroup[] grupos = new RadioGroup[15];
    int[] respuestasCorrectas = {
            R.id.p1b, R.id.p2a, R.id.p3c, R.id.p4b, R.id.p5b,
            R.id.p6d, R.id.p7a, R.id.p8b, R.id.p9a, R.id.p10a,
            R.id.p11b, R.id.p12d, R.id.p13a, R.id.p14b, R.id.p15b
    };

    Button btnCalificar;
    TextView txtCalificacion;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_principal);


        grupos[0]  = findViewById(R.id.rgP1);
        grupos[1]  = findViewById(R.id.rgP2);
        grupos[2]  = findViewById(R.id.rgP3);
        grupos[3]  = findViewById(R.id.rgP4);
        grupos[4]  = findViewById(R.id.rgP5);
        grupos[5]  = findViewById(R.id.rgP6);
        grupos[6]  = findViewById(R.id.rgP7);
        grupos[7]  = findViewById(R.id.rgP8);
        grupos[8]  = findViewById(R.id.rgP9);
        grupos[9]  = findViewById(R.id.rgP10);
        grupos[10] = findViewById(R.id.rgP11);
        grupos[11] = findViewById(R.id.rgP12);
        grupos[12] = findViewById(R.id.rgP13);
        grupos[13] = findViewById(R.id.rgP14);
        grupos[14] = findViewById(R.id.rgP15);

        btnCalificar = findViewById(R.id.btnCalificar);
        txtCalificacion = findViewById(R.id.txtCalificacion);

        btnCalificar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int correctas = 0;

                for (int i = 0; i < grupos.length; i++) {
                    int idSeleccionado = grupos[i].getCheckedRadioButtonId();
                    if (idSeleccionado == respuestasCorrectas[i]) {
                        correctas++;
                    }
                }

                double calificacion = (correctas / 15.0) * 10;
                txtCalificacion.setText("Calificación: " + String.format("%.1f", calificacion) +
                        " (" + correctas + " correctas de 15)");
            }
        });
    }
}
