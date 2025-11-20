package com.example.my_listview

import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.EditText
import android.widget.ListView
import android.widget.Spinner
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val spinner: Spinner = findViewById(R.id.spinner)
        val titleTextEdit: EditText = findViewById(R.id.tytul)
        val descTextEdit: EditText = findViewById(R.id.opis)
        val button: Button = findViewById(R.id.button)

        val listView: ListView = findViewById(R.id.ListView)

        val images = listOf<Int>(
            R.drawable.bird,
            R.drawable.cat,
            R.drawable.dog,
            R.drawable.fish,
            R.drawable.fox,
            R.drawable.frog,
            R.drawable.horse,
            R.drawable.lion,
            R.drawable.panda
        )

        val listViewImages = mutableListOf<Int>(

        )

        val titles = listOf<String>(
            getString(R.string.title_bird),
            getString(R.string.title_cat),
            getString(R.string.title_dog),
            getString(R.string.title_fish),
            getString(R.string.title_fox),
            getString(R.string.title_frog),
            getString(R.string.title_horse),
            getString(R.string.title_lion),
            getString(R.string.title_panda)
        )

        val listViewTitles = mutableListOf<String>(

        )


        val descriptions = listOf<String>(
            getString(R.string.descrip_bird),
            getString(R.string.descrip_cat),
            getString(R.string.descrip_dog),
            getString(R.string.descrip_fish),
            getString(R.string.descrip_fox),
            getString(R.string.descrip_frog),
            getString(R.string.descrip_horse),
            getString(R.string.descrip_lion),
            getString(R.string.descrip_panda)
        )

        val listViewDescriptions = mutableListOf<String>(

        )

        val spinnerAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            titles
        )

        spinner.adapter = spinnerAdapter

        listView.adapter = ItemAdapter(this, images, titles, descriptions)

        button.setOnClickListener {
            val selected = spinner.selectedItem
            val selectedPos = spinner.selectedItemPosition

            listViewImages.add(images[selectedPos])
            listViewTitles.add(selected.toString())
            listViewDescriptions.add(descriptions[selectedPos])
        }
    }
}

