package com.example.contacthub.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.example.contacthub.R;
import com.example.contacthub.modelo.Campo;

import java.util.List;

public class CampoAdapter extends ArrayAdapter<Campo> {

    public CampoAdapter(Context context, List<Campo> campos) {
        super(context, 0, campos);
    }

    @Override
    public View getView(int posicion, View vista, ViewGroup padre) {
        if (vista == null) {
            vista = LayoutInflater.from(getContext()).inflate(R.layout.item_campo, padre, false);
        }

        Campo campo = getItem(posicion);

        TextView tvEtiqueta = vista.findViewById(R.id.tvEtiqueta);
        TextView tvValor = vista.findViewById(R.id.tvValor);

        tvEtiqueta.setText(campo.getEtiqueta());
        tvValor.setText(campo.getValor());

        return vista;
    }
}