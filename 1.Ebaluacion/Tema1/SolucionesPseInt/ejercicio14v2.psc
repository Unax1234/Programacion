Funcion calcularMaxMin(calificacion por valor, nombre por valor,maximo Por Referencia, minimo Por Referencia,nombreMax Por Referencia, nombreMin Por Referencia)
	Si calificacion > maximo Entonces
		maximo <- calificacion
		nombreMax <- nombre
	SiNo
		si calificacion < minimo Entonces
		minimo <- calificacion
		nombreMin <- nombre
		Fin si
	Fin si
Fin Funcion

Proceso ejercicio14
	Definir calificacion,contador,maximo,minimo Como Entero
	Definir nombre, nombreMax,nombreMin Como Caracter
	// Primeros datos fuera de la repetitiva para usarlos en la inicialización.
	Escribir "Teclea la calificación y el nombre de un alumno"
	Leer calificacion, nombre
	maximo = calificacion
	minimo = calificacion
	nombreMax = nombre
	nombreMin = nombre

	Para contador<-1 Hasta 9 Con Paso 1 hacer
		Escribir "Teclea la calificación y el nombre de un alumno"
		Leer calificacion, nombre
		calcularMaxMin(calificacion,nombre,maximo,minimo,nombreMax,nombreMin)
	Fin Para
	
	Escribir nombreMax, " es el alumno con la califación más alta ",maximo
	Escribir nombreMin, " es el alumno con la calificación más baja ", minimo
FinProceso
