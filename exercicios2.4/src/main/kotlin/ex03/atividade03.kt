package ex03

// Funções dadas no problema
fun soma(i: Int, j: Int): Int = i + j
fun cat(i: String, j: String): String = "$i$j"

fun foo(a: Int, b: Int, operacao: (Int, Int) -> Int): Int {
    return operacao(a, b)
}

fun bar(a: String, b: String, operacao: (String, String) -> String): String {
    return operacao(a, b)
}

fun main() {
    println("Saída:")
    println(foo(10, 20, ::soma))
    println(bar("Ped", "ro", ::cat))
}