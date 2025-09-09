import kotlin.math.floor
//Autor: Castillo Araujo Rodrigo Orlando
class Alumno (nombre: String, nota1: Int, nota2: Int, nota3: Int) {
    var nombre = "Juan"
    var nota1 = 0
    var nota2 = 0
    var nota3 = 0
    init {
        this.nombre = nombre
        this.nota1 = nota1
        this.nota2 = nota2
        this.nota3 = nota3
    }
    fun getPromedio(): Double{
        return (nota1 + nota2 + nota3)/3.toDouble()
    }
}

fun main() {
    var nombres = arrayOf( "Ana", "Luis", "María", "Carlos", "Elena", "José", "Lucía",
        "Miguel", "Valeria", "Andrés", "Sofía", "Pedro", "Camila", "Fernando", "Isabella",
        "Diego", "Gabriela", "Jorge", "Paola", "Ricardo")
    var estudiantes = arrayListOf<Alumno>()
    var mejorAlumno: Alumno? = null
    var cantidadDesaprobados = 0
    //Creación de Alumnos
    for (i in 0..19){
        estudiantes.add(Alumno(nombre = nombres[i],
            nota1 = floor(5 + 15 * Math.random()).toInt(),
            nota2 = floor(5+15*Math.random()).toInt(),
            nota3 = floor(5+15*Math.random()).toInt()
        ))
    }
    mejorAlumno = estudiantes[0]
    //Listado de alumnos y cálculos
    for (e in estudiantes){
        println("Nombre: ${e.nombre}, Nota1: ${e.nota1}, Nota2: ${e.nota2}, Nota3: ${e.nota3}, Promedio: ${"%.1f".format(e.getPromedio())}")
        if (e.getPromedio()>mejorAlumno!!.getPromedio())
            mejorAlumno = e
        if (e.getPromedio()<12)
            cantidadDesaprobados++
    }
    println("El mejor alumno es: ${mejorAlumno.nombre} con promedio de ${mejorAlumno.getPromedio()}")
    println("El número de desaprobados es: $cantidadDesaprobados")
}