package com.example.contacthub.actividades;

import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import com.example.contacthub.R;
import com.example.contacthub.db.ContactosSqliteManager;
import com.example.contacthub.modelo.Contacto;
import com.example.contacthub.utils.DialogosUtils;
import com.example.contacthub.utils.ImageUtils;

public class EditarContactoActivity extends AppCompatActivity {

    private ImageView ivFoto;
    private EditText etNombre, etTelefono, etEmail;
    private CheckBox cbFavorito;
    private ContactosSqliteManager bd;

    private long idContacto = -1;   // -1 = contacto nuevo
    private String fotoUri = null;

    // selector de galeria (no hace falta pedir permisos)
    private final ActivityResultLauncher<String> selectorFoto = registerForActivityResult(
            new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    String ruta = ImageUtils.guardarFoto(this, uri);
                    if (ruta != null) {
                        fotoUri = ruta;
                        ImageUtils.ponerFoto(ivFoto, fotoUri);
                    } else {
                        Toast.makeText(this, R.string.errorFoto, Toast.LENGTH_SHORT).show();
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_editar_contacto);

        bd = ContactosSqliteManager.getBdManager(this);
        ivFoto = findViewById(R.id.ivFoto);
        etNombre = findViewById(R.id.etNombre);
        etTelefono = findViewById(R.id.etTelefono);
        etEmail = findViewById(R.id.etEmail);
        cbFavorito = findViewById(R.id.cbFavorito);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        idContacto = getIntent().getLongExtra("id", -1);

        if (idContacto != -1) {
            setTitle(R.string.tituloEditar);
            Contacto contacto = bd.getContacto(idContacto);
            if (contacto != null && savedInstanceState == null) {
                etNombre.setText(contacto.getNombre());
                etTelefono.setText(contacto.getTelefono());
                etEmail.setText(contacto.getEmail());
                cbFavorito.setChecked(contacto.esFavorito());
                fotoUri = contacto.getFotoUri();
                ImageUtils.ponerFoto(ivFoto, fotoUri);
            }
        } else {
            setTitle(R.string.tituloAnhadir);
        }
    }

    @Override
    protected void onSaveInstanceState(Bundle salida) {
        super.onSaveInstanceState(salida);
        salida.putString("fotoUri", fotoUri);
    }

    @Override
    protected void onRestoreInstanceState(Bundle entrada) {
        super.onRestoreInstanceState(entrada);
        fotoUri = entrada.getString("fotoUri");
        ImageUtils.ponerFoto(ivFoto, fotoUri);
    }

    public void onBtFoto(View vista) {
        selectorFoto.launch("image/*");
    }

    public void onBtGuardar(View vista) {
        guardar();
    }

    private void guardar() {
        String nombre = etNombre.getText().toString().trim();
        if (nombre.isEmpty()) {
            etNombre.setError(getString(R.string.errorNombre));
            return;
        }

        String telefono = etTelefono.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        boolean favorito = cbFavorito.isChecked();

        if (idContacto == -1) {
            bd.anhadirContacto(new Contacto(0, nombre, telefono, email, fotoUri, favorito));
        } else {
            bd.actualizarContacto(new Contacto(idContacto, nombre, telefono, email, fotoUri, favorito));
        }

        Toast.makeText(this, R.string.guardado, Toast.LENGTH_SHORT).show();
        finish();
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_editar, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int id = item.getItemId();
        if (id == android.R.id.home) {
            finish();
            return true;
        } else if (id == R.id.menuGuardar) {
            guardar();
            return true;
        } else if (id == R.id.menuAcercaDe) {
            DialogosUtils.mostrarAcercaDe(this);
            return true;
        }
        return super.onOptionsItemSelected(item);
    }
}