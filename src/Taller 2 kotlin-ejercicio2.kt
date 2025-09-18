fun main() {
// Lambda para calcular el promedio de una lista
    val promedio: (List<Int>) -> Double = { lista ->
        if (lista.isNotEmpty()) lista.sum().toDouble() / lista.size else 0.0
    }

// Pedir números al usuario separados por espacio
    println("Ingresa una lista de números separados por espacio:")
    val numeros = readLine()!!
        .split(" ") // separar por espacio
        .map { it.toInt() } // convertir a Int

// Imprimir el resultado
    println("El promedio es: ${promedio(numeros)}")
}