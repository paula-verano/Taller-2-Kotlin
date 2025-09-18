fun main() {
// Lista de números
    val numeros = listOf(1, 2, 3, 4, 5, 6, 7, 8, 9, 10)

// Lambda para filtrar números pares
    val pares = numeros.filter { it % 2 == 0 }

// Imprimir resultado
    println("Números originales: $numeros")
    println("Números pares: $pares")
}