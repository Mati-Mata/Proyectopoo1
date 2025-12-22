package com.proyecto;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.proyecto.android.AndroidDemoData;
import com.proyecto.controlador.ControladorAccionSostenible;
import com.proyecto.controlador.ControladorActividad;
import com.proyecto.controlador.ControladorHidratacion;

public class MainActivity extends AppCompatActivity {
    private ControladorActividad controladorActividad;
    private ControladorHidratacion controladorHidratacion;
    private ControladorAccionSostenible controladorSostenible;

    private TextView actividadesText;
    private TextView hidratacionText;
    private TextView sostenibilidadText;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        actividadesText = findViewById(R.id.actividadesText);
        hidratacionText = findViewById(R.id.hidratacionText);
        sostenibilidadText = findViewById(R.id.sostenibilidadText);

        Button addHidratacionButton = findViewById(R.id.addHidratacionButton);
        Button addAccionButton = findViewById(R.id.addAccionButton);

        AndroidDemoData.SampleState state = AndroidDemoData.createSampleState();
        controladorActividad = state.getControladorActividad();
        controladorHidratacion = state.getControladorHidratacion();
        controladorSostenible = state.getControladorSostenible();

        renderData();

        addHidratacionButton.setOnClickListener(view -> {
            AndroidDemoData.agregarIngestaRapida(controladorHidratacion);
            renderData();
        });

        addAccionButton.setOnClickListener(view -> {
            AndroidDemoData.agregarAccionRapida(controladorSostenible);
            renderData();
        });
    }

    private void renderData() {
        actividadesText.setText(AndroidDemoData.formatearActividades(controladorActividad));
        hidratacionText.setText(AndroidDemoData.formatearHidratacion(controladorHidratacion));
        sostenibilidadText.setText(AndroidDemoData.formatearSostenibilidad(controladorSostenible));
    }
}
