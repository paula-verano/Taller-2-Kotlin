fun main() {
    // Definición de la clase Persona
    class Persona(val nombre: String, val edad: Int) {
        fun mostrarInfo() {
            println("Nombre: $nombre, Edad: $edad años")
        }
    }

// Crear objetos de la clase Persona
    val persona1 = Persona("Ana", 25)
    val persona2 = Persona("Carlos", 30)

// Usar el metodo para mostrar informacion
    persona1.mostrarInfo()
    persona2.mostrarInfo()
}