package org.example

fun main() {
    val polinomio: Polinomio=Polinomio()
    val cuadratica: Cuadratica=Cuadratica()
    val CuadraticaMejor: CuadraticaMejor=CuadraticaMejor()
    var objeto: Polinomio
    objeto=Cuadratica()
    println(polinomio)
    println(cuadratica)
    println(CuadraticaMejor)
    println(objeto)
    objeto=CuadraticaMejor
    println(objeto)
    println(objeto)
    var lista = ArrayList <Polinomio>()
    lista.add(Cuadratica())
    lista.add(Polinomio())
    for (var p: lista){
        println(p)
    }
}