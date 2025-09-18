// Clase que representa una tarea
data class Tarea(val descripcion: String, var completada: Boolean = false)

// Clase Gestor de Tareas
class GestorTareas {
    private val tareas = mutableListOf<Tarea>()

    // Agregar tarea
    fun agregarTarea(descripcion: String) {
        tareas.add(Tarea(descripcion))
        println("✅ Tarea agregada: $descripcion")
    }

    // Ver todas las tareas
    fun verTareas() {
        if (tareas.isEmpty()) {
            println("�� No hay tareas registradas.")
        } else {
            println("�� Lista de tareas:")
            tareas.forEachIndexed { index, tarea ->

                val estado = if (tarea.completada) "✔️ Completada" else "❌ Pendiente"
                println("${index + 1}.${tarea.descripcion} - $estado")
            }
        }
    }

    // Marcar tarea como completada
    fun completarTarea(indice: Int) {
        if (indice in 1..tareas.size) {
            tareas[indice - 1].completada = true
            println("👀Tarea '${tareas[indice - 1].descripcion}' marcada como completada.")
        } else {
            println("⚠️ Número de tarea inválido.")
        }
    }
}

fun main() {
    val gestor = GestorTareas()

    while (true) {
        println("\n=== MENÚ DE TAREAS ===")
        println("1. Agregar tarea")
        println("2. Ver tareas")
        println("3. Completar tarea")
        println("4. Salir")
        print("Selecciona una opción: ")

        when (readLine()?.toIntOrNull()) {
            1 -> {
                print("Descripción de la tarea: ")
                val desc = readLine() ?: ""
                gestor.agregarTarea(desc)
            }
            2 -> gestor.verTareas()
            3 -> {
                print("Número de la tarea a completar: ")
                val num = readLine()?.toIntOrNull() ?: -1
                gestor.completarTarea(num)
            }
            4 -> {
                println("�� Saliendo de la app. ¡Éxitos con tus estudios!")
                break
            }
            else -> println("⚠️ Opción inválida, intenta de nuevo.")
        }
    }
}