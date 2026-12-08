package com.example.contacthub.adapters;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.contacthub.R;
import com.example.contacthub.modelo.Contacto;

import java.util.List;

public class ContactoAdapter extends ArrayAdapter<Contacto> {

    public ContactoAdapter(Context context, List<Contacto> contactos) {
        super(context, 0, contactos);
    }

    @Override
    public View getView(int posicion, View vista, ViewGroup padre) {
        if (vista == null) {
            vista = LayoutInflater.from(getContext()).inflate(R.layout.item_contacto, padre, false);
        }

        Contacto contacto = getItem(posicion);

        ImageView ivFoto = vista.findViewById(R.id.ivFoto);
        TextView tvNombre = vista.findViewById(R.id.tvNombre);
        TextView tvTelefono = vista.findViewById(R.id.tvTelefono);
        TextView tvFavorito = vista.findViewById(R.id.tvFavorito);

        tvNombre.setText(contacto.getNombre());
        tvTelefono.setText(contacto.getTelefono());
        tvFavorito.setVisibility(contacto.esFavorito() ? View.VISIBLE : View.GONE);

        if (contacto.getFotoUri() != null && !contacto.getFotoUri().isEmpty()) {
            ivFoto.setImageURI(Uri.parse(contacto.getFotoUri()));
        } else {
            ivFoto.setImageResource(R.drawable.ic_avatar);
        }

        return vista;
    }
}