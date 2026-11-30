# AndroidListView — Consulta de contenidos UTEQ desde Supabase

Aplicación Android nativa (**Kotlin + XML**) que consulta la base de datos
**Supabase** de la Universidad Tecnológica Equinoccial (UTEQ) y muestra tres
listados usando **ListView con adaptadores personalizados**.

## Objetivo

Mostrar en pantalla la información publicada por la UTEQ directamente desde
Supabase, sin datos simulados ni almacenamiento local:

1. **Noticias** — últimas 10 noticias ordenadas por `fecha_publicacion` (desc).
2. **Videos** — últimos 10 videos de YouTube ordenados por `fecha_publicacion` (desc).
3. **Revistas** — últimas 10 revistas mensuales ordenadas por `anio` (desc) y `mes` (desc).

Cada fila permite abrir el contenido original con `Intent.ACTION_VIEW`.

## Componentes

| Componente | Tecnología / archivo |
|---|---|
| Consulta a Supabase (PostgREST) | SDK oficial `io.github.jan-tennert.supabase` (BOM 3.9.0) — `datos/ConsultasSupabase.kt` |
| Cliente Supabase | `datos/SupabaseCliente.kt` (URL + clave publicable) |
| Modelos de datos | `modelos/Noticia.kt`, `modelos/Video.kt`, `modelos/Revista.kt` (kotlinx.serialization) |
| Hilos de ejecución | Corrutinas (`lifecycleScope` + `suspend`) |
| Listados | `ListView` + `adaptadores/NoticiasAdapter.kt`, `VideosAdapter.kt`, `RevistasAdapter.kt` |
| Imágenes | Glide 4.16.0 |
| Apertura de enlaces | `Intent.ACTION_VIEW` |
| Colores institucionales | `res/values/colors.xml` (azul UTEQ, verde, naranja) |
| Pie de pantalla | «UTEQ 2025» en las tres pantallas |
| Permiso | `android.permission.INTERNET` |

## Tablas consultadas

Proyecto Supabase: `lrqfzcaqndhuibtywyqy.supabase.co` (solo lectura, RLS público).

| Tabla | Columnas | Orden | Límite |
|---|---|---|---|
| `noticias` | `id, titulo, categoria, fecha_publicacion, url, imagen` | `fecha_publicacion` DESC | 10 |
| `videos_youtube` | `id, titulo, fecha_publicacion, url, imagen` | `fecha_publicacion` DESC | 10 |
| `revistas` | `id, titulo, anio, mes, url, imagen` | `anio` DESC, `mes` DESC | 10 |

El ordenamiento y el límite se aplican en la consulta (PostgreSQL/PostgREST),
no en el dispositivo.

## Pantallas

Navegación simple desde `MainActivity` mediante tres botones:

1. **Noticias** (`NoticiasActivity`) — categoría a color, título en negrita,
   imagen de la noticia, fecha «Publicada el: …» y enlace subrayado.
2. **Videos** (`VideosActivity`) — cabecera con escudo UTEQ + logotipo
   «UTEQ Noticias», miniatura del video, fecha y enlace de YouTube.
3. **Revistas** (`RevistasActivity`) — cabecera UTEQ, portada de la revista a
   la izquierda y título/fecha («Año: … Mes …») + enlace PDF a la derecha.

## Capturas de pantalla

### Noticias
![Noticias](docs/capturas/pantalla_noticias.png)

### Videos
![Videos](docs/capturas/pantalla_videos.png)

### Revistas
![Revistas](docs/capturas/pantalla_revistas.png)

## Compilar y ejecutar

```bash
./gradlew assembleDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

Requisitos: JDK 11+, Android SDK con `compileSdk 37`, `minSdk 26`.

## Notas

- Las capturas se tomaron en un emulador `Medium_Phone_API_37` con datos
  reales de Supabase; el contenido puede variar según lo publicado en la BD.
- No contiene login, CRUD, búsqueda, filtros, notificaciones, bases de datos
  locales ni claves secretas.
