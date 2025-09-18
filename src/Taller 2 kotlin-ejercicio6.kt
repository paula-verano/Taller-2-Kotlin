// Definir la interfaz fuera de main
interface Operaciones {
    fun sumar(a: Int, b: Int): Int
    fun restar(a: Int, b: Int): Int
}

// Implementar la interfaz en una clase
class Calculadora : Operaciones {
    override fun sumar(a: Int, b: Int): Int {
        return a + b
    }

    override fun restar(a: Int, b: Int): Int {
        return a - b
    }
}

fun main() {
// Usar la clase
    val calc = Calculadora()
    println("Suma: ${calc.sumar(10, 5)}")
    println("Resta: ${calc.restar(10, 5)}")
}