package mx.edu.itesca.operaciones

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        // Instanciar Objetos
        val lado1=findViewById<EditText>(R.id.editTextNumber4)
        val lado2=findViewById<EditText>(R.id.editTextNumber5)
        val lado3=findViewById<EditText>(R.id.editTextNumber6)
        val tipo=findViewById<TextView>(R.id.tvTipoTriangulo)
        val verificar=findViewById<Button>(R.id.btnCalcular)
        //Programar el evento click del botón
        verificar.setOnClickListener {
            val A=lado1.text.toString().toDoubleOrNull()
            val B=lado2.text.toString().toDoubleOrNull()
            val C=lado3.text.toString().toDoubleOrNull()
            //Validar vacío o nulo
            if(A==null||B==null||C==null){
                tipo.text="Ingrese valores válidos"
                return@setOnClickListener
            }
            // Llamar a la función y mostrar resultado
            val resultado = tipoTriangulo(A, B, C)
            tipo.text = resultado
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}

// Crear funciones
fun tipoTriangulo(a: Double, b: Double, c: Double):String {

    // Validar lados positivos
    if (a <= 0 || b <= 0 || c <= 0) {
        return "Los lados deben ser mayores que cero"
    }

    // Validar si forman un triángulo
    if (a + b <= c || a + c <= b || b + c <= a) {
        return "Los valores NO forman un triángulo"
    }

    // Clasificación del triángulo
    return when {
        a == b && b == c -> "Es un triángulo equilátero"
        a == b || a == c || b == c -> "Es un triángulo isósceles"
        else -> "Es un triángulo escaleno"
    }
}
