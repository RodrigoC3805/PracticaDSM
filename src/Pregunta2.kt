//Autor: Castillo Araujo Rodrigo Orlando
fun sumaNConsecutivos(n: Int): Int {
    if (n <= 1) return 1
    return n+sumaNConsecutivos(n-1)
}

fun main() {
    val n = 100
    val resultado = sumaNConsecutivos(n=100)
    println("La suma de los $n primeros numeros consecutivos es: $resultado")
}
