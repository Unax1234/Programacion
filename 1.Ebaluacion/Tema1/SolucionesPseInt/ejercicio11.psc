Funcion aptoNoApto ( sexo,estatura,peso por valor, contadorChicos Por Referencia , contadorChicas Por Referencia)
	// Variables que sólo se usan en la función
	Definir ESTATURACHICOS,ESTATURACHICAS Como Real
	ESTATURACHICAS= 1.6
	ESTATURACHICOS = 1.7
	Definir PESOCHICAS,PESOCHICOS Como Entero
	PESOCHICAS = 60
	PESOCHICOS = 70
	
	Si sexo = "femenino" o sexo = "FEMENINO" Entonces
		Si estatura > ESTATURACHICAS y peso > PESOCHICAS Entonces
			contadorChicas <- contadorChicas + 1
		Fin Si
	SiNo
		Si estatura > PESOCHICAS y peso > PESOCHICOS Entonces
			contadorChicos <- contadorChicos + 1
		Fin Si
	Fin Si
Fin Funcion

Algoritmo ejercicio11
	// Datos de entrada
	Definir peso,edad Como Entero
	Definir nombre,sexo Como Caracter
	Definir estatura como real
	// Contadores
	Definir contador Como Entero
	contador = 0
	Definir contadorChicos, contadorChicas Como Entero
	contadorChicas = 0
	contadorChicos = 0
	// 30 alumnos. Mejor para
	Repetir
		Escribir "Teclea los datos de un alumno (peso,edad, nombre, sexo y estatura)"
		Leer peso,edad,nombre,sexo,estatura
		aptoNoApto(sexo,estatura,peso,contadorChicos,contadorChicas)
		contador <- contador + 1
	Hasta Que contador = 3 // = 30
	
	Escribir contadorChicos, contadorChicas
FinAlgoritmo

