package org.example

fun main() {
    println("Escreve sua operação")

    val operacao = readln().replace(" ", "")

    if (operacao.length >3) {
        println("Digite apenas um número, um operador, um número. Exemplo: 8-5")
    }

    if (operacao.contains("+")) {
        val partes = operacao.split("+")
        return println(partes[0].toInt() + partes[1].toInt())
    } else if (operacao.contains("-")){
        val partes = operacao.split("-")
        return println(partes[0].toInt() - partes[1].toInt())
    } else if (operacao.contains("*")) {
        val partes = operacao.split("*")
        return println(partes[0].toInt() * partes[1].toInt())
    } else if (operacao.contains("/")) {
        val partes = operacao.split("/")
        return println(partes[0].toInt() / partes[1].toInt())
    } else {
        return println("coloque um operador valido")
    }
}