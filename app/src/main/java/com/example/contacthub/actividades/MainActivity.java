package com.example.contacthub.actividades;
import java.util.List;

import android.os.Bundle;
import android.util.Log;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import com.example.contacthub.R;
import com.example.contacthub.db.ContactosSqliteManager;
import com.example.contacthub.modelo.Contacto;
import com.example.contacthub.adapters.ContactoAdapter;

public class MainActivity extends AppCompatActivity {
    private ListView lvContactos;
    private TextView tvVacio;
    private ContactosSqliteManager bd;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bd = ContactosSqliteManager.getBdManager(this);
        lvContactos = findViewById(R.id.lvContactos);
        tvVacio = findViewById(R.id.tvVacio);
        lvContactos.setEmptyView(tvVacio);

        // click normal: aqui ira el detalle (lo hacemos luego)
        lvContactos.setOnItemClickListener((padre, vista, posicion, id) -> {
            Contacto contacto = (Contacto) padre.getItemAtPosition(posicion);
            Toast.makeText(this, contacto.getNombre(), Toast.LENGTH_SHORT).show();
        });

        // click largo: borrar
        lvContactos.setOnItemLongClickListener((padre, vista, posicion, id) -> {
            Contacto contacto = (Contacto) padre.getItemAtPosition(posicion);
            preguntarBorrar(contacto);
            return true;
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        cargarLista();
    }

    private void cargarLista() {
        List<Contacto> contactos = bd.todosLosContactos();
        lvContactos.setAdapter(new ContactoAdapter(this, contactos));
    }

    private void preguntarBorrar(Contacto contacto) {
        new AlertDialog.Builder(this)
                .setTitle(R.string.borrarTitulo)
                .setMessage(getString(R.string.borrarMensaje, contacto.getNombre()))
                .setPositiveButton(R.string.si, (dialogo, cual) -> {
                    bd.borrarContacto(contacto.getId());
                    cargarLista();
                })
                .setNegativeButton(R.string.no, null)
                .show();
    }

    // El onClick del boton (esta en el XML)
    public void onBtAnhadir(View vista) {
        // temporal: mete un contacto de prueba hasta que hagamos la pantalla de anhadir
        bd.anhadirContacto(new Contacto(0, "Ana Prueba", "600111222", "ana@mail.com", null, true));
        cargarLista();
    }
}