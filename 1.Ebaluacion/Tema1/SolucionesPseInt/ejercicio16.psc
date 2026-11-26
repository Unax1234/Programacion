Proceso Ejercicio16
	Definir numero Como Entero
	Escribir "Teclea un número y yo te mostraré su cuadrado"
	Leer numero
	
	Definir numeroImpar como entero
	numeroImpar <- 1
	
	Definir suma como entero
	suma = 0
	
	Para veces<-1 Hasta numero Con Paso 1 Hacer
		suma <- suma + numeroImpar
		numeroImpar <- numeroImpar + 2
	Fin Para
	
	Escribir " El cuadrado de ", numero, " es ",suma
	
FinProceso
