package com.example.contacthub.utils;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;

import androidx.appcompat.app.AlertDialog;

import com.example.contacthub.R;

public class DialogosUtils {

    public static void mostrarAcercaDe(Context context) {
        View vista = LayoutInflater.from(context).inflate(R.layout.dialog_acerca_de, null);
        new AlertDialog.Builder(context)
                .setView(vista)
                .setPositiveButton(R.string.cerrar, null)
                .show();
    }
}