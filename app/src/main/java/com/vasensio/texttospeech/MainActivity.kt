package com.vasensio.texttospeech

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.speech.tts.TextToSpeech
import android.view.View
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import java.util.Locale
class MainActivity : AppCompatActivity() {

    private var t1: TextToSpeech? = null

    private lateinit var ed1: EditText
    private lateinit var b1: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ed1 = findViewById(R.id.editText)
        b1 = findViewById(R.id.button)

        t1 = TextToSpeech(applicationContext) { status ->
            if (status != TextToSpeech.ERROR) {
                // En Kotlin usamos asignación directa de propiedades (.language en vez de setLanguage)
                t1?.language = Locale.UK
            }
        }

        b1.setOnClickListener {
            // Acceso a propiedades: .text en vez de .getText()
            val toSpeak = ed1.text.toString()
            Toast.makeText(applicationContext, toSpeak, Toast.LENGTH_SHORT).show()

            // Llamada segura (?.)
            // Nota: Se usa 'null' para el último parámetro (Bundle/HashMap) para mantener compatibilidad con tu código original
            t1?.speak(toSpeak, TextToSpeech.QUEUE_FLUSH, null, null)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
    override fun onPause() {
        // El operador '?.' reemplaza al "if (t1 != null)"
        t1?.stop()
        t1?.shutdown()
        super.onPause()
    }
}