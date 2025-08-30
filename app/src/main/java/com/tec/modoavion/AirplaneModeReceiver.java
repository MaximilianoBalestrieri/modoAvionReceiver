package com.tec.modoavion;


import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.widget.TextView;
import android.widget.Toast;

public class AirplaneModeReceiver extends BroadcastReceiver {

    private TextView tvEstado;

    // 👇 Constructor que recibe el TextView desde MainActivity
    public AirplaneModeReceiver(TextView tvEstado) {
        this.tvEstado = tvEstado;
    }

    @Override
    public void onReceive(Context context, Intent intent) {
        if (Intent.ACTION_AIRPLANE_MODE_CHANGED.equals(intent.getAction())) {
            boolean state = intent.getBooleanExtra("state", false);

            if (state) {
                // ACTIVADO
                Toast.makeText(context, "Modo Avión Activado", Toast.LENGTH_SHORT).show();
                tvEstado.setText("Modo Avión ACTIVADO");

                // Intent implícito para abrir app de llamadas
                Intent callIntent = new Intent(Intent.ACTION_DIAL);
                callIntent.setData(Uri.parse("tel:2664553747"));
                callIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(callIntent);

            } else {
                // DESACTIVADO
                Toast.makeText(context, "Modo Avión Desactivado", Toast.LENGTH_SHORT).show();
                tvEstado.setText("Modo Avión DESACTIVADO");
            }
        }
    }
}