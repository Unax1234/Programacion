Proceso ejercicio11
	// Variables para contar. Con contador de 1 a 30. Con contadorChicas las chicas que pueden jugar y lo mismo con contadorChicos
	
	Definir contador, contadorChicos, contadorChicas Como Entero
	// Valores iniciales
	contador = 0
	contadorChicas = 0
	contadorChicos<- 0
	
	// Variables para los datos de entrada
	Definir peso,edad Como Entero
	Definir nombre,sexo como Caracter
	Definir estatura como real
	
	// 30 alumnos
	Para contador=1 Hasta 3 Con Paso 1 Hacer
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
	Fin Para
	Escribir contadorChicos, " chicos y ", contadorChicas, " chicas"
FinProceso
