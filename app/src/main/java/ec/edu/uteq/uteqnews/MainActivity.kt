package ec.edu.uteq.uteqnews

import android.os.Bundle
import android.widget.ListView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val lista = findViewById<ListView>(R.id.lista)
        lista.addHeaderView(layoutInflater.inflate(R.layout.header_feed, lista, false), null, false)
        lista.adapter = FeedAdapter(emptyList())

        lifecycleScope.launch {
            try {
                val noticias = Repo.noticias()
                val videos = Repo.videos()
                val revistas = Repo.revistas()

                val feed = mutableListOf<FeedItem>()
                feed += FeedItem.Seccion("Noticias UTEQ", NoticiasActivity::class.java)
                feed += noticias.map { FeedItem.NoticiaItem(it) }
                feed += FeedItem.Seccion("Videos", VideosActivity::class.java)
                feed += videos.map { FeedItem.VideoItem(it) }
                feed += FeedItem.Seccion("Revista InGenio", RevistasActivity::class.java)
                feed += revistas.map { FeedItem.RevistaItem(it) }

                lista.adapter = FeedAdapter(feed)
            } catch (e: Exception) {
                Toast.makeText(this@MainActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}
