fun main() {
// Lambda para generar los primeros 20 números de Fibonacci
    val fibonacci: (Int) -> List<Long> = { n ->
        val lista = mutableListOf<Long>(0, 1)
        for (i in 2 until n) {
            lista.add(lista[i - 1] + lista[i - 2])
        }
        lista
    }

// Generar los primeros 20 números
    val secuencia = fibonacci(20)

// Imprimir resultado
    println("Los primeros 20 números de Fibonacci son:")
    println(secuencia.joinToString(", "))
}