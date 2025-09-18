fun main() {
// Lambda para calcular el factorial
    val factorial: (Int) -> Int = { n ->
        var resultado = 1
        for (i in 1..n) {
            resultado *= i
        }
        resultado
    }
// Pedir número al usuario
    println("Ingresa un número:")
    val numero = readLine()!!.toInt()

// Imprimir el resultado
    println("El factorial de $numero es: ${factorial(numero)}")
}