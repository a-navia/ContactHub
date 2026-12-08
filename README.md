# ContactHub

# ContactHub
Directorio de contactos para Android, hecho para la práctica de Programación Dirigida por Eventos.

## Descarga
APK instalable: 

## Funcionalidades
- Lista de contactos con foto, nombre y teléfono, ordenada alfabéticamente.
- Añadir contactos nuevos con foto (elegida de la galería), nombre, teléfono, email y marca de favorito.
- Ver el detalle de un contacto con su foto y sus datos en una lista.
- Editar cualquier contacto.
- Borrar contactos con diálogo de confirmación (desde la lista con pulsación larga, o desde el detalle).
- Búsqueda en tiempo real por nombre, teléfono o email.
- Menú en la barra superior de cada pantalla, con diálogo de "Acerca de".
- Los datos y las fotos se conservan al cerrar la aplicación.

## Modo de uso
1. **Añadir:** pulsa el botón `+` de la barra superior o el botón "Añadir contacto". Rellena los datos (el nombre es obligatorio), elige una foto si quieres y pulsa "Guardar".
2. **Ver detalle:** toca un contacto de la lista.
3. **Editar:** en el detalle, pulsa "Editar" (botón o menú).
4. **Borrar:** mantén pulsado un contacto en la lista, o usa "Borrar" en el detalle. Confirma en el diálogo.
5. **Buscar:** pulsa la lupa de la barra superior y escribe.
6. **Acerca de:** menú de tres puntos → "Acerca de".

## Requisitos técnicos
- Lenguaje: Java
- Compilación: Gradle
- SDK mínimo: API 24 (Android 7.0)
- Base de datos: SQLite (`SQLiteOpenHelper`)
- Fotos: copiadas al almacenamiento interno de la app.

## Estructura del proyecto
```
com.example.contacthub
├── actividades   MainActivity, EditarContactoActivity, DetalleContactoActivity
├── adapters      ContactoAdapter (lista principal), CampoAdapter (lista del detalle)
├── db            ContactosSqliteManager
├── modelo        Contacto, Campo
└── utils         ImageUtils, DialogosUtils
```

## Posibles mejoras
- Llamar o enviar email directamente desde el detalle.
- Importar contactos del teléfono y exportar a un archivo.
- Filtrar solo los favoritos.
- Agrupar la lista por letras.
- Hacer la foto con la cámara además de elegirla de la galería.
- Migrar a Room y a RecyclerView.
- Modo oscuro completo.

## Autor
Anamaria Navia - 2026