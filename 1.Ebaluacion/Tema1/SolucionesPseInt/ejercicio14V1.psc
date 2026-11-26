Algoritmo  ejercicio14
	Definir calificacion,contador,maximo,minimo Como Entero
	Definir nombre,nombreMax,nombreMin Como Caracter
	
	// inicializaciones con los datos del primer alumno.
	Escribir "Teclea la calificación y el nombre de un alumno"
	Leer calificacion, nombre
	maximo <- calificacion
	minimo <- calificacion
	nombreMax <- nombre
	nombreMin <- nombre
	
	Para contador<-2 Hasta 10 Con Paso 1 hacer
		
		Si calificacion > maximo Entonces
			maximo <- calificacion
			nombreMax <- nombre
		Sino
			Si calificacion < minimo Entonces
				minimo <- calificacion
				nombreMin <- nombre
			Fin si
			
		Fin Si
		
	Fin Para
	
	Escribir nombreMax, " es el alumno con la califación más alta ",maximo
	Escribir nombreMin, " es el alumno con la calificación más baja ", minimo
FinAlgoritmo