# UTEQ News (Android, Kotlin)

App con ListView + adaptadores personalizados, Glide y SDK de Supabase.

## Abrir
1. Android Studio -> File -> Open -> carpeta `UTEQNews`.
2. Esperar el Gradle Sync (acepta instalar el SDK 35 si lo pide).
3. Run en emulador o celular.

## Pantallas
- Inicio: logo + feed (Noticias, Videos, Revista InGenio). Cada seccion tiene "Ver todo".
- NoticiasActivity, VideosActivity, RevistasActivity: las 3 interfaces de la tarea.

## Supabase
URL y publishable key en `SupabaseProvider.kt`. Tablas: `noticias`, `videos_youtube`, `revistas`.
