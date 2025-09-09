//Autor: Castillo Araujo Rodrigo Orlando
fun tiempoEncuentro (v1: Int, v2: Int, distancia: Int): Double{
    return distancia/(v1+v2).toDouble()
}
fun main(){
    val velTrenA = 80
    val velTrenB = 70
    val distanciaEstaciones = 400
    val resultado = tiempoEncuentro(velTrenA, velTrenB, distanciaEstaciones)

    println("Tren A con velocidad de $velTrenA km/h y tren B de $velTrenB km/h")
    println("A una distancia de $distanciaEstaciones km se encontrarán en $resultado horas")
}