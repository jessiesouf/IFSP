package ex04

fun soma(a: Int, b: Int): Int {
    return a + b
}

fun cat(a: String, b: String): String {
    return a + b
}

fun <T> xpto(a: T, b: T, func: (T, T) -> T): T {
    return func(a, b)

}


fun main() {
    println("Saída:")
    println(xpto(2, 3, ::soma))
    println(xpto("Jo", "ão", ::cat))
}
