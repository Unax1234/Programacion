Algoritmo  ejercicio14
	Definir calificacion,contador,maximo,minimo Como Entero
	Definir nombre,nombreMax,nombreMin Como Caracter
	
	// inicializaciones
	maximo <- -1
	minimo <- 11
	
	Para contador<-1 Hasta 10 Con Paso 1 hacer
		Escribir "Teclea la calificación y el nombre de un alumno"
		Leer calificacion, nombre
		Si calificacion > maximo Entonces
			maximo <- calificacion
			nombreMax <- nombre
		Fin si
		Si calificacion < minimo Entonces
			minimo <- calificacion
			nombreMin <- nombre
		Fin si
	Fin Para
	
	Escribir nombreMax, " es el alumno con la califación más alta ",maximo
	Escribir nombreMin, " es el alumno con la calificación más baja ", minimo
FinAlgoritmo

