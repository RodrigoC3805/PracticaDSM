import kotlin.math.sqrt
//Autor: Castillo Araujo Rodrigo Orlando
fun sumaSerieNTerminos (n: Int): Double{
    var signo = 1
    var suma = 0.0
    for (i in 1..n){
        suma+=(1/sqrt(((i * 2) - 1).toDouble()))*signo
        signo*=-1
    }
    return suma
}

fun main() {
    val n = 2
    val resultado = sumaSerieNTerminos(n=2)
    println("La suma de la serie para $n términos es: $resultado")
}