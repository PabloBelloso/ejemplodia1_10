package com.example.dia1octubre

import android.annotation.SuppressLint
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import android.widget.Toast // importar el toast para que me funcione

class MainActivity : AppCompatActivity() {

    // Este es el contador que mantiene el número de pulsaciones
    private var contadorBoton: Int = 0 // para trabajar con variables externas ponerlo dentro dle main y fuera del fun onCreate.
    private lateinit var contador : TextView // con lateinit puedo inicializar más tarde.
    private lateinit var btnContador: Button
    private lateinit var btnReset: Button


    @SuppressLint("MissingInflatedId")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        contador = findViewById(R.id.contador) // porocura poner nombres descriptivos de su tipo diferentes a los del xml de la interfaz
        btnContador = findViewById(R.id.btnContador)
        btnReset = findViewById(R.id.bntReset)

        //Ejercicio 1: Contar pulsaciones

        btnContador.setOnClickListener{
            contadorBoton++
            contador.text = "Contador: $contadorBoton"
        }

        // Ejercicio 3: Pulsacion prolongada
        btnContador.setOnLongClickListener{
            Toast.makeText(this@MainActivity,"!Qué daño me has hecho¡",Toast.LENGTH_SHORT).show()
            true
        }

        // Ejercicio 4: Resetear contador
        btnReset.setOnClickListener {
            contadorBoton = 0
            contador.text = "Contador: 0"
        }

        /*
        Ejercicio 2: Usar onClick del XML
        fun sumarPulsacion(view: android.view.View) {
            contadorBoton++
            txtContador.text = "Contador: $contador"
        }
        */

        // EJercicio 2: Usar onClick del XML
        btnContador.setOnClickListener{
            contadorBoton++
            contador.text = "Contador: $contadorBoton"
        }
    }
}