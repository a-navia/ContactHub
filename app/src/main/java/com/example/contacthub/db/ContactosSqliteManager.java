package com.example.contacthub.db;
import java.util.ArrayList;
import java.util.List;
import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.example.contacthub.modelo.Contacto;
public class ContactosSqliteManager extends SQLiteOpenHelper {

    private static ContactosSqliteManager bdManager;

    private static final String NOMBRE_BD = "contactos.db";
    private static final int VERSION_BD = 1;
    private static final String TABLA_CONTACTOS = "contactos";

    private static final String COLUMNA_ID = "id";
    private static final String COLUMNA_NOMBRE = "nombre";
    private static final String COLUMNA_TELEFONO = "telefono";
    private static final String COLUMNA_EMAIL = "email";
    private static final String COLUMNA_FOTO = "foto";
    private static final String COLUMNA_FAVORITO = "favorito";

    private interface SQLQueries {
        String CREAR_TABLA_CONTACTOS = "CREATE TABLE " + TABLA_CONTACTOS + "("
                + COLUMNA_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + COLUMNA_NOMBRE + " TEXT,"
                + COLUMNA_TELEFONO + " TEXT,"
                + COLUMNA_EMAIL + " TEXT,"
                + COLUMNA_FOTO + " TEXT,"
                + COLUMNA_FAVORITO + " INTEGER" + ")";

        String SELECT_CONTACTOS = "SELECT * FROM " + TABLA_CONTACTOS
                + " ORDER BY " + COLUMNA_NOMBRE + " COLLATE NOCASE ASC";

        String SELECT_BUSQUEDA = "SELECT * FROM " + TABLA_CONTACTOS
                + " WHERE " + COLUMNA_NOMBRE + " LIKE ? OR "
                + COLUMNA_TELEFONO + " LIKE ? OR "
                + COLUMNA_EMAIL + " LIKE ?"
                + " ORDER BY " + COLUMNA_NOMBRE + " COLLATE NOCASE ASC";
    }

    private ContactosSqliteManager(Context context) {
        super(context, NOMBRE_BD, null, VERSION_BD);
    }

    public static ContactosSqliteManager getBdManager(Context context) {
        if (ContactosSqliteManager.bdManager == null) {
            ContactosSqliteManager.bdManager = new ContactosSqliteManager(context.getApplicationContext());
        }
        return ContactosSqliteManager.bdManager;
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(SQLQueries.CREAR_TABLA_CONTACTOS);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLA_CONTACTOS);
        onCreate(db);
    }

    // Anhadir un contacto nuevo
    public void anhadirContacto(Contacto contacto) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMNA_NOMBRE, contacto.getNombre());
        values.put(COLUMNA_TELEFONO, contacto.getTelefono());
        values.put(COLUMNA_EMAIL, contacto.getEmail());
        values.put(COLUMNA_FOTO, contacto.getFotoUri());
        values.put(COLUMNA_FAVORITO, contacto.esFavorito() ? 1 : 0);
        long nuevoId = db.insert(TABLA_CONTACTOS, null, values);
        contacto.setId(nuevoId);
    }

    // Todos los contactos ordenados por nombre
    public List<Contacto> todosLosContactos() {
        List<Contacto> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery(SQLQueries.SELECT_CONTACTOS, null);

        if (cursor.moveToFirst()) {
            do {
                lista.add(contactoDelCursor(cursor));
            } while (cursor.moveToNext());
        }

        cursor.close();
        return lista;
    }

    // Un contacto por su id (null si no existe)
    public Contacto getContacto(long id) {
        Contacto contacto = null;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.query(TABLA_CONTACTOS, null,
                COLUMNA_ID + "=?", new String[]{String.valueOf(id)},
                null, null, null, null);
        if (cursor.moveToFirst()) {
            contacto = contactoDelCursor(cursor);
        }
        cursor.close();
        return contacto;
    }

    // Buscar por nombre, telefono o email
    public List<Contacto> buscarContactos(String texto) {
        List<Contacto> lista = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        String patron = "%" + texto + "%";
        Cursor cursor = db.rawQuery(SQLQueries.SELECT_BUSQUEDA,
                new String[]{patron, patron, patron});

        if (cursor.moveToFirst()) {
            do {
                lista.add(contactoDelCursor(cursor));
            } while (cursor.moveToNext());
        }

        cursor.close();
        return lista;
    }

    public int actualizarContacto(Contacto contacto) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMNA_NOMBRE, contacto.getNombre());
        values.put(COLUMNA_TELEFONO, contacto.getTelefono());
        values.put(COLUMNA_EMAIL, contacto.getEmail());
        values.put(COLUMNA_FOTO, contacto.getFotoUri());
        values.put(COLUMNA_FAVORITO, contacto.esFavorito() ? 1 : 0);

        return db.update(TABLA_CONTACTOS, values, COLUMNA_ID + " = ?",
                new String[]{String.valueOf(contacto.getId())});
    }

    // Borrar un contacto
    public void borrarContacto(long id) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLA_CONTACTOS, COLUMNA_ID + " = ?",
                new String[]{String.valueOf(id)});
    }

    // Convierte la fila actual del cursor en un Contacto
    private Contacto contactoDelCursor(Cursor cursor) {
        return new Contacto(
                cursor.getLong(0),
                cursor.getString(1),
                cursor.getString(2),
                cursor.getString(3),
                cursor.getString(4),
                cursor.getInt(5) == 1);
    }
}