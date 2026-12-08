package com.example.contacthub.actividades;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import com.example.contacthub.R;
import com.example.contacthub.adapters.CampoAdapter;
import com.example.contacthub.db.ContactosSqliteManager;
import com.example.contacthub.modelo.Campo;
import com.example.contacthub.modelo.Contacto;
import com.example.contacthub.utils.DialogosUtils;
import com.example.contacthub.utils.ImageUtils;

import java.util.ArrayList;
import java.util.List;

public class DetalleContactoActivity extends AppCompatActivity {

    private ImageView ivFoto;
    private TextView tvNombre;
    private ListView lvCampos;
    private ContactosSqliteManager bd;

    private long idContacto;
    private Contacto contacto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_detalle_contacto);
        setTitle(R.string.tituloDetalle);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        bd = ContactosSqliteManager.getBdManager(this);
        ivFoto = findViewById(R.id.ivFoto);
        tvNombre = findViewById(R.id.tvNombre);
        lvCampos = findViewById(R.id.lvCampos);

        idContacto = getIntent().getLongExtra("id", -1);
    }

    // se recarga al volver de editar
    @Override
    protected void onResume() {
        super.onResume();
        contacto = bd.getContacto(idContacto);
        if (contacto == null) {
            finish();
            return;
        }
        mostrarContacto();
    }

    private void mostrarContacto() {
        tvNombre.setText(contacto.getNombre());
        ImageUtils.ponerFoto(ivFoto, contacto.getFotoUri());

        List<Campo> campos = new ArrayList<>();
        campos.add(new Campo(getString(R.string.campoTelefono), textoOGuion(contacto.getTelefono())));
        campos.add(new Campo(getString(R.string.campoEmail), textoOGuion(contacto.getEmail())));
        campos.add(new Campo(getString(R.string.campoFavorito),
                getString(contacto.esFavorito() ? R.string.si : R.string.no)));

        lvCampos.setAdapter(new CampoAdapter(this, campos));
    }

    private String textoOGuion(String texto) {
        if (texto == null || texto.isEmpty()) {
            return getString(R.string.sinDato);
        }
        return texto;
    }

    public void onBtEditar(View vista) {
        editar();
    }

    public void onBtBorrar(View vista) {
        preguntarBorrar();
    }

    private void editar() {
        Intent intent = new Intent(this, EditarContactoActivity.class);
        intent.putExtra("id", idContacto);
        startActivity(intent);
    }

    private void preguntarBorrar() {
        new AlertDialog.Builder(this)
                .setTitle(R.string.borrarTitulo)
                .setMessage(getString(R.string.borrarMensaje, contacto.getNombre()))
                .setPositiveButton(R.string.si, (dialogo, cual) -> {
                    bd.borrarContacto(idContacto);
                    Toast.makeText(this, R.string.borrado, Toast.LENGTH_SHORT).show();
                    finish();
                })
                .setNegativeButton(R.string.no, null)
                .show();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_detalle, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.menuEditar) {
            editar();
            return true;
        } else if (id == R.id.menuBorrar) {
            preguntarBorrar();
            return true;
        } else if (id == R.id.menuAcercaDe) {
            DialogosUtils.mostrarAcercaDe(this);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}