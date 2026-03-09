package com.example.galeria

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import kotlinx.coroutines.selects.SelectInstance
import com.example.galeria.databinding.ActivityMainBinding
import com.squareup.picasso.Picasso
import android.view.View

class MainActivity : AppCompatActivity() {
    lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val url1 = "https://m.media-amazon.com/images/I/910j2-AGEiL._AC_UF894,1000_QL80_.jpg"
        Picasso.get().load(url1).into(binding.imgNocheEstrellada)
        binding.imgNocheEstrellada.setOnClickListener {
            Toast.makeText(this, "The Starry Night — Vincent van Gogh (1889)", Toast.LENGTH_SHORT).show()
            binding.layoutGrande.visibility = View.VISIBLE

            Picasso.get().load(url1).into(binding.imgGrande)
        }

        val url2 = "https://content-historia.nationalgeographic.com.es/medio/2021/03/05/01-mona-lisa-marco-gioconda-louvre_92a4d4c2_1280x1691.jpg"
        Picasso.get().load(url2).into(binding.imgMonaLisa)
        binding.imgMonaLisa.setOnClickListener {
            Toast.makeText(this, "Mona Lisa — Leonardo da Vinci (1503)", Toast.LENGTH_SHORT).show()
            binding.layoutGrande.visibility = View.VISIBLE

            Picasso.get().load(url2).into(binding.imgGrande)
        }

        val url3 = "https://cdn.britannica.com/93/240793-138-69567C00/Edvard-Munch-The-Scream.jpg?w=800&h=450&c=crop"
        Picasso.get().load(url3).into(binding.imgTheScream)
        binding.imgTheScream.setOnClickListener {
            Toast.makeText(this, "The Scream — Edvard Munch (1893)", Toast.LENGTH_SHORT).show()
            binding.layoutGrande.visibility = View.VISIBLE

            Picasso.get().load(url3).into(binding.imgGrande)
        }

        val url4 = "https://imgs.search.brave.com/3KbI3jKkoclQScfIs_oE4GLJcRFeFOz0ODoZrREs99g/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly9tLm1l/ZGlhLWFtYXpvbi5j/b20vaW1hZ2VzL0kv/NzFsNHFTUDlPZkwu/anBn"
        Picasso.get().load(url4).into(binding.imgGirlwithaPearlEarring)
        binding.imgGirlwithaPearlEarring.setOnClickListener {
            Toast.makeText(this, "Girl with a Pearl Earring — Johannes Vermeer (1665)", Toast.LENGTH_SHORT).show()
            binding.layoutGrande.visibility = View.VISIBLE

            Picasso.get().load(url4).into(binding.imgGrande)
        }

        val url5 = "https://cdn11.bigcommerce.com/s-yzgoj/images/stencil/1280x1280/products/1122102/1380833/api1cx07i__83955.1626946998.jpg?c=2"
        Picasso.get().load(url5).into(binding.imgTheKiss)
        binding.imgTheKiss.setOnClickListener {
            Toast.makeText(this, "The Kiss — Gustav Klimt (1907–1908)", Toast.LENGTH_SHORT).show()
            binding.layoutGrande.visibility = View.VISIBLE

            Picasso.get().load(url5).into(binding.imgGrande)
        }

        val url6 = "https://m.media-amazon.com/images/I/71WUAIgJ9AL._AC_UF894,1000_QL80_.jpg"
        Picasso.get().load(url6).into(binding.imgGuernica)
        binding.imgGuernica.setOnClickListener {
            Toast.makeText(this, "Guernica — Pablo Picasso (1937)", Toast.LENGTH_SHORT).show()
            binding.layoutGrande.visibility = View.VISIBLE

            Picasso.get().load(url6).into(binding.imgGrande)
        }

        val url7 = "https://imgs.search.brave.com/Kqfot0O1SEP-eKhHRMmy4QGRQBr23kQaqpwKiw3mik8/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly9pbXBy/ZXNzaW9uaXN0YXJ0/cy5jb20vc3RhdGlj/L2ZmNjZhODI3MzAx/ODUyMjkzY2VmZTNi/N2Q1ZjE1NzdiLzE0/YjQyL2NsYXVkZS1t/b25ldC1pbXByZXNz/aW9uLXN1bnJpc2Uu/anBn"
        Picasso.get().load(url7).into(binding.imgImpressionSunrise)
        binding.imgImpressionSunrise.setOnClickListener {
            Toast.makeText(this, "Impression, Sunrise — Claude Monet (1872)", Toast.LENGTH_SHORT).show()
            binding.layoutGrande.visibility = View.VISIBLE

            Picasso.get().load(url7).into(binding.imgGrande)
        }

        val url8 = "https://imgs.search.brave.com/cDHfwEHgF7N1DcyolV_rzlFuG29nf8Spv2IkX14ITGs/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly93d3cu/dGhlaGlzdG9yeW9m/YXJ0Lm9yZy9taWNo/ZWxhbmdlbG8vQ3Jl/YXRpb24lMjBvZiUy/MEFkYW0lMjBQYWlu/dGluZyUyME1pY2hl/bGFuZ2Vsby5qcGc"
        Picasso.get().load(url8).into(binding.imgTheCreationofAdam)
        binding.imgTheCreationofAdam.setOnClickListener {
            Toast.makeText(this, "The Creation of Adam — Michelangelo (1508–1512)", Toast.LENGTH_SHORT).show()
            binding.layoutGrande.visibility = View.VISIBLE

            Picasso.get().load(url8).into(binding.imgGrande)
        }

        val url9 = "https://imgs.search.brave.com/PAlOBa33UmIc2aNXdem9qlLUGcMYDeXYGbixWWWp1B8/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly9teW1v/ZGVybm1ldC5jb20v/d3Avd3AtY29udGVu/dC91cGxvYWRzLzIw/MTcvMDYvdGhlLXBl/cnNpc3RlbmNlLW9m/LW1lbW9yeS1zYWx2/YWRvci1kYWxpLXRo/dW1ibmFpbC1zbWFs/bC5qcGc"
        Picasso.get().load(url9).into(binding.imgThePersistenceofMemory)
        binding.imgThePersistenceofMemory.setOnClickListener {
            Toast.makeText(this, "The Persistence of Memory – Salvador Dalí (1931)", Toast.LENGTH_SHORT).show()
            binding.layoutGrande.visibility = View.VISIBLE

            Picasso.get().load(url9).into(binding.imgGrande)
        }

        val url10 = "https://imgs.search.brave.com/VMvkmXEqGwK7Uf_FEQazg0mwMLz7T5clx2TNcj_JNUw/rs:fit:860:0:0:0/g:ce/aHR0cHM6Ly9jdWx0/dXJlenZvdXMuY29t/L3dwLWNvbnRlbnQv/dXBsb2Fkcy8yMDIx/LzA0L2FtZXJpY2Fu/LWdvdGhpYy1ncmFu/dC13b29kLWNhZHJl/LTEtOTE2eDEwMjQu/anBn"
        Picasso.get().load(url10).into(binding.imgAmericanGothic)
        binding.imgAmericanGothic.setOnClickListener {
            Toast.makeText(this, "American Gothic – Grant Wood (1930)", Toast.LENGTH_SHORT).show()
            binding.layoutGrande.visibility = View.VISIBLE

            Picasso.get().load(url10).into(binding.imgGrande)
        }

        binding.imgGrande.setOnClickListener {
            binding.layoutGrande.visibility = View.GONE
        }
    }
//    override fun onCreate(savedInstanceState: Bundle?) {
//        super.onCreate(savedInstanceState)
//        enableEdgeToEdge()
//        setContentView(R.layout.activity_main)
//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
//    }
}