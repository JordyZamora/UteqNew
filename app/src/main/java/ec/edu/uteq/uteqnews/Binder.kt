package ec.edu.uteq.uteqnews

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.view.View
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import com.bumptech.glide.Glide
import java.text.SimpleDateFormat
import java.util.Locale

/** Rellena las vistas de cada tipo de fila (se reutiliza en el feed y en las pantallas completas). */
object Binder {

    fun abrir(ctx: Context, url: String) {
        try {
            ctx.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
        } catch (e: Exception) {
            Toast.makeText(ctx, "No se pudo abrir el enlace", Toast.LENGTH_SHORT).show()
        }
    }

    fun fecha(iso: String): String = try {
        val entrada = SimpleDateFormat("yyyy-MM-dd", Locale.US).parse(iso.take(10))
        SimpleDateFormat("dd MMM yyyy", Locale("es", "EC")).format(entrada!!)
    } catch (e: Exception) {
        iso
    }

    fun noticia(v: View, n: Noticia) {
        v.findViewById<TextView>(R.id.tvCategoria).text = n.categoria
        v.findViewById<TextView>(R.id.tvTitular).text = n.titulo
        v.findViewById<TextView>(R.id.tvFechaNoticia).text = fecha(n.fecha)
        val img = v.findViewById<ImageView>(R.id.imgNoticia)
        Glide.with(v.context).load(n.imagenUrl).into(img)
        val click = View.OnClickListener { abrir(v.context, n.enlace) }
        v.setOnClickListener(click)
        v.findViewById<TextView>(R.id.tvLeer).setOnClickListener(click)
    }

    fun video(v: View, vd: VideoYt) {
        v.findViewById<TextView>(R.id.tvTituloVideo).text = vd.titulo
        v.findViewById<TextView>(R.id.tvFechaVideo).text = fecha(vd.fecha)
        val img = v.findViewById<ImageView>(R.id.imgVideo)
        Glide.with(v.context).load(vd.imagenUrl).into(img)
        val click = View.OnClickListener { abrir(v.context, vd.enlace) }
        v.setOnClickListener(click)
        img.setOnClickListener(click)
        v.findViewById<TextView>(R.id.tvVer).setOnClickListener(click)
    }

    fun revista(v: View, r: Revista) {
        v.findViewById<TextView>(R.id.tvTitulo).text = r.titulo
        v.findViewById<TextView>(R.id.tvFecha).text = "Año: ${r.anio} · Mes ${r.mes}"
        val img = v.findViewById<ImageView>(R.id.imgPortada)
        Glide.with(v.context).load(r.imagenUrl).into(img)
        val click = View.OnClickListener { abrir(v.context, r.enlace) }
        img.setOnClickListener(click)
        v.findViewById<TextView>(R.id.tvEnlace).setOnClickListener(click)
    }
}
