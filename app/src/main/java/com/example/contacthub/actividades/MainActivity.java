package com.example.contacthub.actividades;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ListView;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.SearchView;

import com.example.contacthub.R;
import com.example.contacthub.adapters.ContactoAdapter;
import com.example.contacthub.db.ContactosSqliteManager;
import com.example.contacthub.modelo.Contacto;
import com.example.contacthub.utils.DialogosUtils;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView lvContactos;
    private TextView tvVacio;
    private ContactosSqliteManager bd;

    private String textoBusqueda = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        bd = ContactosSqliteManager.getBdManager(this);
        lvContactos = findViewById(R.id.lvContactos);
        tvVacio = findViewById(R.id.tvVacio);
        lvContactos.setEmptyView(tvVacio);

        // click normal: abre el detalle
        lvContactos.setOnItemClickListener((padre, vista, posicion, id) -> {
            Contacto contacto = (Contacto) padre.getItemAtPosition(posicion);
            Intent intent = new Intent(this, DetalleContactoActivity.class);
            intent.putExtra("id", contacto.getId());
            startActivity(intent);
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
        List<Contacto> contactos;
        if (textoBusqueda.isEmpty()) {
            contactos = bd.todosLosContactos();
        } else {
            contactos = bd.buscarContactos(textoBusqueda);
        }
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

    private void abrirEditar() {
        startActivity(new Intent(this, EditarContactoActivity.class));
    }

    // El onClick del boton (esta en el XML)
    public void onBtAnhadir(View vista) {
        abrirEditar();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);

        SearchView buscador = (SearchView) menu.findItem(R.id.menuBuscar).getActionView();
        buscador.setQueryHint(getString(R.string.buscarHint));
        buscador.setOnQueryTextListener(new SearchView.OnQueryTextListener() {
            @Override
            public boolean onQueryTextSubmit(String texto) {
                return false;
            }

            @Override
            public boolean onQueryTextChange(String texto) {
                textoBusqueda = texto.trim();
                cargarLista();
                return true;
            }
        });
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == R.id.menuAnhadir) {
            abrirEditar();
            return true;
        } else if (id == R.id.menuAcercaDe) {
            DialogosUtils.mostrarAcercaDe(this);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}