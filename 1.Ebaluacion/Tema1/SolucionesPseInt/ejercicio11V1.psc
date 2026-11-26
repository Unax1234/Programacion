Algoritmo sin_titulo
	Definir contador, contadorChicos, contadorChicas Como Entero
	// Valores iniciales
	contador = 1
	contadorChicas = 0
	contadorChicos<- 0
	
	// Variables para los datos de entrada
	Definir peso,edad Como Entero
	Definir nombre,sexo como Caracter
	Definir estatura como real
	
	// 30 alumnos
	Mientras contador <= 3 Hacer
		//Escribir contador
		Escribir "Teclea los datos de un alumno (peso,edad, nombre, sexo y estatura)"
		Leer peso,edad,nombre,sexo,estatura
		Si sexo = "femenino" Entonces
			Si estatura > 1.6 y peso > 60 Entonces
				// apta
				contadorChicas <- contadorChicas + 1
			Fin Si
		SiNo
			// Es masculino.
			Si estatura > 1.7 y peso > 70 Entonces
				// apto
				contadorChicos = contadorChicos + 1
			Fin Si
		Fin Si
		contador = contador + 1
	Fin Mientras
	Escribir contadorChicos, " chicos y ", contadorChicas, " chicas"
FinAlgoritmo
