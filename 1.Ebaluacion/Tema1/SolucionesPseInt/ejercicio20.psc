Funcion esPrimo ( nro por valor )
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
FinFuncion


Algoritmo  ejercicio20
	Escribir "Teclea un número mayor que cero"
	leer nro
	Si nro > 0 entonces
		Para contador <- nro hasta 1 con Paso -1 hacer
				si contador <= 3 entonces
					Si contador = 1 entonces
						Escribir " El número " , contador, " no es primo"
					Sino
						// 2 o 3
						Escribir " El número " , contador , " es primo"
					Fin si
				Sino
					esPrimo(contador)
				FinSi
		Fin para
	FinSi
	
			
FinAlgoritmo

