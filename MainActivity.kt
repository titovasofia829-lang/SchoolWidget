package com.schoolwidget

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.schoolwidget.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.title.text = "School Widget"
        binding.subtitle.text = "Расписание уроков + виджет на домашний экран"

        // Здесь можно добавить RecyclerView со списком уроков и кнопку "Добавить урок"
        binding.addButton.setOnClickListener {
            // TODO: открыть диалог добавления урока
        }
    }
}
