funcion esPrimo ( nro por valor )
	definir resto,divisor Como Entero
	divisor <- nro - 1
	
	Repetir
		resto <- nro % divisor
		divisor <- divisor - 1
	Hasta Que resto = 0 o divisor = 1
	
	Si resto = 0 Entonces
		Escribir " El número " , nro , " no es primo"
	Sino
		Escribir " El número " , nro , " es primo"
	FinSi
Finfuncion

Algoritmo ejercicio19
	Escribir "Teclea un número mayor que cero y yo te diré si es primo o no"
	leer nro
	Si nro > 0 entonces
		// Dato correcto
		si nro <= 3 entonces
			Si nro = 1 entonces
				Escribir " El número " , nro , " no es primo"
			Sino
				// 2 o 3
				Escribir " El número " , nro , " es primo"
			Fin si
		Sino
			esPrimo(nro)
		FinSi
	FinSi
FinAlgoritmo
