Funcion numeroaleatorio <- GenerarNumero
	numeroaleatorio <- Aleatorio(0,100)
Fin Funcion


Algoritmo ejercicio18
	Definir numeroaleatorio, num Como Entero
	numeroaleatorio<- GenerarNumero
	Escribir "adivina el numero entre 0 y 100"
	Leer num
	Mientras num <> numeroaleatorio Hacer
		Si num< numeroaleatorio Entonces
			Escribir "El numero es mayor"
		SiNo
			Escribir "El numero es menor"
		Fin Si
		Escribir "Intentalo de nuevo"
		Leer num
	Fin Mientras
	Escribir "Correcto el numero era ", numeroaleatorio
FinAlgoritmo
