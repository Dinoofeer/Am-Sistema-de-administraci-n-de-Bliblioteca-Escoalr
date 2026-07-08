package com.example.intro93


val titulos = mutableListOf<String>()
val autores = mutableListOf<String>()
val ejemplares = mutableListOf<Int>()

val categoriasEstados = arrayOf(
    "Agotado",
    "Pocas existencias",
    "Disponible"
)


fun menuInicial() {
    println("""
        
        ========= BIBLIOTECA ESCOLAR =========
        1. Registrar libro
        2. Registrar prestamo
        3. Consultar Libro
        4. Mostrar estadisticas
        5. Salir
        Seleccione una opcion:
    """.trimIndent())
}

fun existeLibro(titulo: String): Boolean {
    return titulo.lowercase() in titulos.map { it.lowercase() }
}

fun obtenerIndiceLibro(tituloBuscado: String): Int {
    for (i in 0 until titulos.size) {
        if (titulos[i].lowercase() == tituloBuscado.lowercase()) {
            return i
        }
    }
    return -1
}

fun main() {
    var opcion: Int
    while (true) {
        menuInicial()
        val campo = readln()
        if (campo.isEmpty()) continue
        opcion = campo.toIntOrNull() ?: 0


        if (opcion == 1) {
            println("\n--- Registra un Libro ---")
            print("Escribe el titulo del libro: ")
            val titulo = readln().trim()
            if (titulo.isEmpty()) {
                println("El titulo es obligatorio.")
                continue }

            if (existeLibro(titulo)) {
                println(" El libro ya se encuentra disponible.")
                continue
            }

            print("Escribe el autor del libro: ")
            val autor = readln().trim()
            if (autor.isEmpty()) {
                println("El autor es obligatorio.")
                continue
            }

            print("Cantidad de ejemplares disponibles: ")
            val cantInput = readln().toIntOrNull() ?: 0
            if (cantInput <= 0) {
                println("La cantidad inicial debe ser mayor que uno.")
                continue
            }
            titulos.add(titulo)
            autores.add(autor)
            ejemplares.add(cantInput)
            println("El libro '$titulo' se ha registrado .")
        }
        else if (opcion == 2) {
            if (titulos.isEmpty()) {
                println("Sin libros registrados en la biblioteca.")
                continue
            }
            print("Ingresa el titulo del libro para prestamo: ")
            val libroA_Prestar = readln().trim()

            val indice = obtenerIndiceLibro(libroA_Prestar)
            if (indice != -1) {
                print("Cantidad de ejemplares solicitados: ")
                val solicitados = readln().toIntOrNull() ?: 0

                if (solicitados <= 0) {
                    println("Debes pedir minimo 1 libro.")
                    continue
                }
                val disponibles = ejemplares[indice]
                if (solicitados > disponibles) {
                    println("No se pueden prestar esa cantidad de  libros porque solo quedan $disponibles stock.")
                    continue
                }
                ejemplares[indice] = disponibles - solicitados
                println("Prestamo registrado con exito. Quedan ${ejemplares[indice]} ejemplares.")
            } else {
                println("El libro '$libroA_Prestar' no existe.")
            }
        }

        else if (opcion == 3) {
            if (titulos.isEmpty()) {
                println("Sin libros registrados.")
                continue
            }

            print("Ingresa el título del libro a consultar: ")
            val buscarTitulo = readln().trim()

            val indice = obtenerIndiceLibro(buscarTitulo)
            if (indice != -1) {
                val cant = ejemplares[indice]
                var estado = ""
                if (cant == 0) {
                    estado = categoriasEstados[0]
                } else if (cant in 1..2) {
                    estado = categoriasEstados[1]
                } else {
                    estado = categoriasEstados[2]
                }

                println("\n>> informacion <<")
                println("Titulo: ${titulos[indice]}")
                println("Autor: ${autores[indice]}")
                println("Ejemplares disponibles: $cant")
                println("Estado: $estado")
            } else {
                println("El libro no se encuentra en el sistema.")
            }
        }
        else if (opcion == 4) {
            val totalLibros = titulos.size
            if (totalLibros == 0) {
                println("No hay estadisticas disponibles todavia.")
                continue
            }

            var totalEjemplares = 0
            var indiceMayor = 0
            var indiceMenor = 0
            var agotados = 0
            var disponibles = 0

            for (i in 0 until totalLibros) {
                val cantActual = ejemplares[i]
                totalEjemplares += cantActual

                if (cantActual > ejemplares[indiceMayor]) indiceMayor = i
                if (cantActual < ejemplares[indiceMenor]) indiceMenor = i

                if (cantActual == 0) {
                    agotados++
                }
                if (cantActual >= 3) {
                    disponibles++
                }
            }

            val promedio = totalEjemplares.toDouble() / totalLibros

            println("\n====== ESTADISTICAS DE LA BIBLIOTECA ======")
            println("Total de libros diferentes registrados: $totalLibros")
            println("Total de ejemplares fís disponibles: $totalEjemplares")
            println("Promedio de ejemplares: $promedio")
            println("Libro con mayor ejemplares : ${titulos[indiceMayor]} (${ejemplares[indiceMayor]})")
            println("Libro con menos ejemplares: ${titulos[indiceMenor]} (${ejemplares[indiceMenor]})")
            println("Cantidad de libros agotados: $agotados")
            println("Cantidad de libros disponibles : $disponibles")
        }
        else if (opcion == 5) {
            println("Vuelve cuando quieras")
            break
        }
    }
}