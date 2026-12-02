package ec.edu.uteq.uteqnews

import android.os.Bundle
import android.widget.ListView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import kotlinx.coroutines.launch

class NoticiasActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_lista)
        findViewById<TextView>(R.id.tvTituloPantalla).text = "Noticias UTEQ"

        val lista = findViewById<ListView>(R.id.lista)
        lifecycleScope.launch {
            try {
                lista.adapter = NoticiaAdapter(Repo.noticias())
            } catch (e: Exception) {
                Toast.makeText(this@NoticiasActivity, "Error: ${e.message}", Toast.LENGTH_LONG).show()
            }
        }
    }
}
