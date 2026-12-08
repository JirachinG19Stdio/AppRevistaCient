# AppRevistaCient

Aplicación Android en Kotlin que consulta el servicio web de revistas científicas de la UTEQ (`https://revistas.uteq.edu.ec/ws/`) y muestra revistas, ediciones y artículos con sus enlaces a PDF y HTML.

**Práctica:** Taller guiado · API REST en Kotlin (Aplicaciones Móviles, Unidad 2)
**Estudiante:** Fred Adrián Beltrán Montiel
**Asignatura:** Aplicaciones Móviles · 6to Software "A" · UTEQ

## Funcionamiento

1. **Revistas** (pantalla principal): consulta `journals.php` y muestra una tarjeta por revista. Al tocarla se envía su `journal_id`.
2. **Ediciones**: consulta `issues.php?j_id=…` con el ID recibido y muestra volumen, número, año, fecha y DOI.
3. **Artículos**: consulta `pubs.php?i_id=…`. Cada tarjeta tiene botones **PDF** (descarga) y **HTML** (visor interno). Al tocar la tarjeta se muestra el resumen.

Los botones **‹ Volver** e **Inicio** permiten moverse entre pantallas. El botón Atrás del celular también funciona. En el visor HTML, Atrás retrocede dentro de la página.

## Estructura

```
app/src/main/
├─ AndroidManifest.xml
├─ java/com/uteq/software/apprevistacient/
│  ├─ RevistaActivity.kt      # Pantalla 1: revistas
│  ├─ IssueActivity.kt        # Pantalla 2: ediciones
│  ├─ PubsActivity.kt         # Pantalla 3: artículos
│  ├─ HtmlActivity.kt         # Visor HTML (WebView)
│  ├─ adapters/               # RevistaAdapter, IssueAdapter, PublicacionAdapter
│  ├─ models/                 # Revista, Issue, Publicacion
│  ├─ api/Api.kt              # Peticiones GET con Volley y mensajes de error
│  └─ utils/                  # Pantalla.kt (lista común), Enlace.kt (validación y descargas)
└─ res/
   ├─ layout/                 # activity_lista, activity_html, item_revista, item_issue, item_pub
   └─ values/                 # styles.xml (tema institucional)
```

## Tecnologías

- Kotlin, Android Studio
- Volley 1.2.1 (peticiones HTTP)
- Glide 4.16.0 (portadas)
- RecyclerView y Material Components
- DownloadManager (descarga de PDF)
- WebView (visor HTML, con JavaScript desactivado)

## Seguridad

- Solo se abren enlaces `https` del dominio `revistas.uteq.edu.ec` (`Enlace.seguro()`).
- El visor HTML no sigue enlaces hacia otros dominios.
- No se usan claves ni credenciales.

## Capturas

| Revistas | Ediciones | Artículos | Visor HTML |
|---|---|---|---|
| ![Revistas](capturas/revistas.png) | ![Ediciones](capturas/ediciones.png) | ![Artículos](capturas/articulos.png) | ![HTML](capturas/html.png) |

## Configuración

1. Clonar el repositorio y abrirlo en Android Studio.
2. Sincronizar Gradle.
3. Ejecutar en un emulador o dispositivo con conexión a Internet.
