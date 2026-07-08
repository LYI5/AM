package com.example.variables93

/**
 * Project: Variables93
 * From: com.example.variables93
 * Created by: luisescalante
 * On: 07/07/26
 * All rights reserved: 2026
 */

val titulos = mutableListOf<String>()
val autores = mutableListOf<String>()
val cantidades = mutableListOf<Int>()

fun main() {
    while (true) {
        mostrarMenu1()
        val opcion: Int = readln().toInt()

        when (opcion) {
            1 -> {
                println("Ingrese el titulo del libro")
                var tituloLibro = readln().trim()

                while (tituloLibro.isEmpty() || existeLibro(tituloLibro)) {
                    if (tituloLibro.isEmpty()) {
                        println("Titulo vacio ingrese titulo valido")
                    } else {
                        println("Libro ya registrado, ingrese otro")
                    }
                    tituloLibro = readln().trim()
                }

                println("Ingrese el autor")
                var autorLibro = readln().trim()

                while (autorLibro.isEmpty()) {
                    println("El nombre del autor esta vacio ingrese uno valido")
                    autorLibro = readln().trim()
                }

                println("Ingrese cantidad de ejemplares")
                var cantidadLibro = readln().toInt()

                while (cantidadLibro <= 0) {
                    println("La cantidad no puede ser menor a 0, ingrese la cantidad")
                    cantidadLibro = readln().toInt()
                }

                titulos.add(tituloLibro)
                autores.add(autorLibro)
                cantidades.add(cantidadLibro)

                println("Libro registrado")
            }
            2 -> {
                do {
                    var tituloLibro: String? = null
                    var cantidadSolicitada: Int = 0

                    println("""
                        Libros registrados:
                        $titulos
                        Ingrese el titulo del libro a prestar
                    """.trimIndent())
                    tituloLibro = readln()
                    val index = buscarLibro(tituloLibro)

                    if (index == -1) {
                        println("Libro no existente")
                        continue
                    }

                    println("Ingrese la cantidad de ejemplares a prestar")
                    cantidadSolicitada = readln().toInt()

                    if (cantidadSolicitada <= 0) {
                        println("la cantidad debe ser mayor a 0")
                        continue
                    }

                    if (cantidadSolicitada > cantidades[index]) {
                        println("Prestamo no valido solo hay ${cantidades[index]} ejemplares disponibles")
                        continue
                    }

                    cantidades[index] = cantidades[index] - cantidadSolicitada
                    println("Prestamo realizado")
                    println("Ejemplares disponibles ahora: ${cantidades[index]}")
                } while (tituloLibro.isEmpty() || cantidadSolicitada <= 0)
            }

            3 -> {
                var tituloLibro: String? = null

                println("Ingrese el titulo del libro a consultar")
                tituloLibro = readln()
                val index = buscarLibro(tituloLibro)

                if (index == -1) {
                    println("El libro no existe, regresando al menu principal")
                    continue
                }

                val estado = obtenerEstado(cantidades[index])

                println("""
                    Titulo: ${titulos[index]}
                    Autor: ${autores[index]}
                    Ejemplares disponibles: ${cantidades[index]}
                    Estado: $estado
                """.trimIndent())
            }

            4 -> {
                if (titulos.isEmpty()) {
                    println("No hay libros registrados")
                    continue
                }

                var totalEjemplares = 0
                var indiceMayor = 0
                var indiceMenor = 0
                var agotados = 0
                var disponibles = 0

                for (i in titulos.indices) {
                    totalEjemplares = totalEjemplares + cantidades[i]

                    if (cantidades[i] > cantidades[indiceMayor]) {
                        indiceMayor = i
                    }
                    if (cantidades[i] < cantidades[indiceMenor]) {
                        indiceMenor = i
                    }
                    if (cantidades[i] == 0) {
                        agotados++
                    }
                    if (cantidades[i] >= 3) {
                        disponibles++
                    }
                }

                val totalLibros = titulos.size
                val promedio = totalEjemplares.toDouble() / totalLibros

                println("""
                    ===== ESTADISTICAS =====

                    Total de libros registrados: $totalLibros
                    Total de ejemplares disponibles: $totalEjemplares
                    Promedio de ejemplares por libro: $promedio
                    --------------------------------
                    Libro con mayor cantidad: ${titulos[indiceMayor]} (${cantidades[indiceMayor]})
                    Libro con menor cantidad: ${titulos[indiceMenor]} (${cantidades[indiceMenor]})
                    --------------------------------
                    Cantidad de libros agotados: $agotados
                    Cantidad de libros disponibles: $disponibles
                """.trimIndent())
            }

            5 -> {
                println("¿Estas seguro de salir? (S/N)")
                val confirmacion: Char = readln().uppercase().first()

                if (confirmacion == 'S') {
                    return
                } else if (confirmacion == 'N') {
                    continue
                } else {
                    println("Opcion no existente, regresando al menu principal...")
                }
            }

            else -> println("Opcion no existente, ingrese una opcion del menu (1, 2, 3, 4, 5)")
        }
    }
}

fun mostrarMenu1() {
    println("""
            ========= BIBLIOTECA ESCOLAR =========

            1. Registrar libro
            2. Registrar prestamo
            3. Consultar libro
            4. Mostrar estadisticas
            5. Salir

            Seleccione una opcion:
        """.trimIndent())
}

fun buscarLibro(titulo: String): Int {
    var index = -1
    for (i in titulos.indices) {
        if (titulos[i] == titulo) {
            index = i
        }
    }
    return index
}

fun existeLibro(titulo: String): Boolean {
    var existe = false
    for (t in titulos) {
        if (t == titulo) {
            existe = true
        }
    }
    return existe
}

fun obtenerEstado(cantidad: Int): String {
    val estado: String

    if (cantidad == 0) {
        estado = "Agotado"
    } else if (cantidad in 1..2) {
        estado = "Pocas existencias"
    } else {
        estado = "Disponible"
    }

    return estado
}