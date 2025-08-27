package ex05

// Funções de alta ordem
fun processaInteiro(i: Int, f: (Int) -> Int): Int{
    return f(i)
}
fun processaInteiros(i: Int, j: Int, f: (Int, Int) -> Int): Int{
    return f(i, j)
}
// Funções
fun soma(i: Int, j: Int): Int{
    return i + j
}
fun multiplica(i: Int, j: Int): Int{
    return i * j
}
fun raizQuadrada(numero: Int): Int {
    for (n in 1..numero) {
        if (n * n == numero)
            return n
    }
    return -1
}
// Main
fun main() {
    println("Saída: ")
// 1. Chamadas do primeiro passo
    println(processaInteiros(5, 3, ::soma))
    println(processaInteiros(5, 3, ::multiplica))
    println(processaInteiro(25, ::raizQuadrada))
// 2. Chamadas do segundo passo
    println(processaInteiros(5, 3) { a, b -> a + b })
    println(processaInteiros(5, 3) { a, b -> a * b })
    println(processaInteiro(25) { numero ->
        for (n in 1..numero) {
            if (n * n == numero) return@processaInteiro n
        }
        -1
    })
}