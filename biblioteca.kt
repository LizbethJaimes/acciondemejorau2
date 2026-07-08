package com.example.acciondemejora

/**
 * Project: acciondemejora
 * From: com.example.acciondemejora
 * Created by: jaime
 * On: 07/07/2026
 * All rights reserved: 2026
 */


val titulos = mutableListOf<String>()
val autores = mutableListOf<String>()
val ejemplares = mutableListOf<Int>()

fun main() {
    var opcion: Int
    while (true) {
        mostrarMenu()
        val entrada = readln()
        if (entrada.isEmpty()) continue
        opcion = entrada.toIntOrNull() ?: 0

        if (opcion == 5) {
            println("Gracias por utilizar el Sistema de Biblioteca Escolar... saliendo del sistema...")
            break
        }

        if (opcion == 1) {
            println("\n--- Registrar Nuevo Libro ---")

            println("Ingrese el título del libro:")
            val titulo = readln().trim()
            if (titulo.isEmpty()) {
                println("Error: No se permiten títulos vacíos.")
                continue
            }
            if (buscarIndiceLibro(titulo) != -1) {
                println("Error: El libro ya se encuentra registrado.")
                continue
            }

            println("Ingrese el autor del libro:")
            val autor = readln().trim()
            if (autor.isEmpty()) {
                println("Error: No se permiten autores vacíos.")
                continue
            }

            println("Ingrese la cantidad inicial de ejemplares:")
            val cantidadEntrada = readln()
            val cantidad = cantidadEntrada.toIntOrNull() ?: 0
            if (cantidad <= 0) {
                println("Error: La cantidad inicial debe ser mayor que cero.")
                continue
            }

            titulos.add(titulo)
            autores.add(autor)
            ejemplares.add(cantidad)
            println("¡Libro '$titulo' registrado con éxito!")

        } else if (opcion == 2) {
            println("\n--- Registrar Préstamo ---")
            if (titulos.isEmpty()) {
                println("No hay libros registrados en el sistema.")
                continue
            }

            println("Ingrese el nombre del libro a prestar:")
            val libroBuscar = readln().trim()

            val indice = buscarIndiceLibro(libroBuscar)
            if (indice == -1) {
                println("Error: El libro no existe.")
                continue
            }

            val disponibles = ejemplares[indice]
            println("Ejemplares actualmente disponibles: $disponibles")

            println("Ingrese la cantidad de ejemplares solicitados:")
            val cantidadEntrada = readln()
            val cantidadSolicitada = cantidadEntrada.toIntOrNull() ?: 0

            if (cantidadSolicitada <= 0) {
                println("Error: La cantidad solicitada debe ser mayor que cero.")
                continue
            }
            if (cantidadSolicitada > disponibles) {
                println("Error: No puede prestar más libros de los disponibles ($disponibles).")
                continue
            }

            ejemplares[indice] = disponibles - cantidadSolicitada
            println("Préstamo registrado con éxito. Ejemplares restantes: ${ejemplares[indice]}")

        } else if (opcion == 3) {
            println("\n--- Consultar Libro ---")
            if (titulos.isEmpty()) {
                println("No hay libros registrados en el sistema.")
                continue
            }

            println("Ingrese el título del libro a buscar:")
            val libroBuscar = readln().trim()

            val indice = buscarIndiceLibro(libroBuscar)
            if (indice == -1) {
                println("El libro no se encuentra registrado.")
            } else {
                val stock = ejemplares[indice]
                println("""
                    ========================================
                    Título:                 ${titulos[indice]}
                    Autor:                  ${autores[indice]}
                    Ejemplares disponibles: $stock
                    Estado:                 ${obtenerEstadoTexto(stock)}
                    ========================================
                """.trimIndent())
            }

        } else if (opcion == 4) {
            println("\n--- Estadísticas de la Biblioteca ---")
            val totalLibros = titulos.size

            if (totalLibros == 0) {
                println("No hay datos suficientes para generar estadísticas (Biblioteca vacía).")
                continue
            }

            var totalEjemplares = 0
            var cantidadAgotados = 0
            var cantidadDisponibles = 0

            var maxEjemplares = ejemplares[0]
            var indiceMax = 0

            var minEjemplares = ejemplares[0]
            var indiceMin = 0

            // Ciclo for tradicional para evitar las funciones prohibidas
            for (i in 0 until totalLibros) {
                val stockActual = ejemplares[i]
                totalEjemplares += stockActual

                if (stockActual == 0) {
                    cantidadAgotados++
                } else {
                    cantidadDisponibles++
                }

                if (stockActual > maxEjemplares) {
                    maxEjemplares = stockActual
                    indiceMax = i
                }

                if (stockActual < minEjemplares) {
                    minEjemplares = stockActual
                    indiceMin = i
                }
            }

            val promedio = totalEjemplares.toDouble() / totalLibros

            println("""
                Total de libros registrados:          $totalLibros
                Total de ejemplares disponibles:      $totalEjemplares
                Promedio de ejemplares por libro:     $promedio
                Libro con mayor cantidad de ejemplares: ${titulos[indiceMax]} ($maxEjemplares ejemplares)
                Libro con menor cantidad de ejemplares: ${titulos[indiceMin]} ($minEjemplares ejemplares)
                Cantidad de libros agotados:          $cantidadAgotados
                Cantidad de libros disponibles:       $cantidadDisponibles
            """.trimIndent())

        } else {
            println("Opción no válida. Por favor, intente de nuevo.")
        }
        println()
    }
}

fun mostrarMenu() {
    print("""
        ========= BIBLIOTECA ESCOLAR =========
        1. Registrar libro
        2. Registrar préstamo
        3. Consultar libro
        4. Mostrar estadísticas
        5. Salir
        Seleccione una opción: 
    """.trimIndent() + " ")
}

fun buscarIndiceLibro(tituloBuscar: String): Int {
    for (i in 0 until titulos.size) {
        if (titulos[i].equals(tituloBuscar, ignoreCase = true)) {
            return i
        }
    }
    return -1
}

fun obtenerEstadoTexto(cantidad: Int): String {
    return when {
        cantidad == 0 -> "Agotado"
        cantidad in 1..2 -> "Pocas existencias"
        else -> "Disponible"
    }
}