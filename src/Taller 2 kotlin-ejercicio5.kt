fun main() {
    // Clase base Persona
    open class Persona(val nombre: String, val edad: Int) {
        open fun mostrarInfo() {
            println("Nombre: $nombre, Edad: $edad años")
        }
    }

    // Clase derivada Estudiante
    class Estudiante(nombre: String, edad: Int, val calificacion: Double) :
        Persona(nombre, edad) {
        override fun mostrarInfo() {
            println("Nombre: $nombre, Edad: $edad años, Calificación: $calificacion")
        }
    }

// Crear objetos
    val persona = Persona("Laura", 28)
    val estudiante = Estudiante("David", 20, 4.5)

// Mostrar información
    persona.mostrarInfo()
    estudiante.mostrarInfo()
}