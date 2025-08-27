package ex01

fun main() {

    val listaCursos: MutableList<String> = mutableListOf(
        "Sistemas para Dispositivos Móveis",
        "Análise e Desenvolvimento de Sistemas"
    )

    listaCursos.add("Técnico em Informática para Internet")
    listaCursos.add("Manutenção de Aeronaves")
    listaCursos.add("Técnico em Células")
    listaCursos.add("Processos Gerenciais")

    val cursosDeSistemas = mutableListOf<String>()


    for (curso in listaCursos) {

        if (curso.contains("Sistemas", ignoreCase = true)) {

            cursosDeSistemas.add(curso)
        }
    }

    println("Saída:")
    cursosDeSistemas.forEachIndexed { index, curso ->
        println("$index - $curso")

    }
}