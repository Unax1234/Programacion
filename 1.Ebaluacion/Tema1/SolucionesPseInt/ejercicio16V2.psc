Funcion suma <- calcularCuadrado ( numero) // por valor
	Definir numeroImpar,veces,suma como entero
	
	numeroImpar <- 1
	suma = 0
	
	Para veces<-1 Hasta numero Con Paso 1 Hacer
		suma <- suma + numeroImpar
		numeroImpar <- numeroImpar + 2
	Fin Para
Fin Funcion


Proceso Ejercicio16
	Definir numero Como Entero
	Escribir "Teclea un número y yo te mostraré su cuadrado"
	Leer numero
	
	Escribir " El cuadrado de ", numero, " es ",calcularCuadrado(numero)
FinProceso
