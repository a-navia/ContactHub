package com.example.contacthub.utils;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.widget.ImageView;

import com.example.contacthub.R;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

public class ImageUtils {

    // Copia la foto de la galeria a la carpeta de la app y devuelve su ruta (null si falla)
    public static String guardarFoto(Context context, Uri origen) {
        try {
            // primero solo miramos el tamanho
            BitmapFactory.Options opciones = new BitmapFactory.Options();
            opciones.inJustDecodeBounds = true;
            InputStream entrada = context.getContentResolver().openInputStream(origen);
            BitmapFactory.decodeStream(entrada, null, opciones);
            entrada.close();

            // la reducimos si es enorme
            int muestra = 1;
            while (opciones.outWidth / muestra > 1000 || opciones.outHeight / muestra > 1000) {
                muestra *= 2;
            }

            opciones = new BitmapFactory.Options();
            opciones.inSampleSize = muestra;
            entrada = context.getContentResolver().openInputStream(origen);
            Bitmap bitmap = BitmapFactory.decodeStream(entrada, null, opciones);
            entrada.close();

            File carpeta = new File(context.getFilesDir(), "fotos");
            carpeta.mkdirs();
            File archivo = new File(carpeta, "foto_" + System.currentTimeMillis() + ".jpg");

            FileOutputStream salida = new FileOutputStream(archivo);
            bitmap.compress(Bitmap.CompressFormat.JPEG, 90, salida);
            salida.close();

            return Uri.fromFile(archivo).toString();
        } catch (Exception e) {
            return null;
        }
    }

    // Pone la foto en el ImageView, o el avatar si no hay
    public static void ponerFoto(ImageView imagen, String fotoUri) {
        if (fotoUri != null && !fotoUri.isEmpty()) {
            imagen.setImageURI(Uri.parse(fotoUri));
        } else {
            imagen.setImageResource(R.drawable.ic_avatar);
        }
    }
}