Funcion primo <- EsPrimo(numero)
    primo <- Verdadero
	
    Para divisor <- 2 Hasta numero - 1 Hacer
        Si EsDivisible(numero, divisor) Entonces
            primo <- Falso
        FinSi
    FinPara
FinFuncion
Funcion divisible <- EsDivisible(numero, divisor)
    resto <- numero
	
    Mientras resto >= divisor Hacer
        resto <- resto - divisor
    FinMientras
	
    Si resto = 0 Entonces
        divisible <- Verdadero
    SiNo
        divisible <- Falso
    FinSi
FinFuncion

Algoritmo Ejercicio20
		Escribir "Introduce un número:"
		Leer n
		
		Para i <- 2 Hasta n Hacer
			Si EsPrimo(i) Entonces
				Escribir i
			FinSi
		FinPara
FinAlgoritmo







	

