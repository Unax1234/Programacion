Algoritmo ejercicio15
	Definir num1, num2, num3, contador, repeticiones Como Entero
	num1=1
	num2=1
	Escribir "Cuantas repeticiones quieres?"
	Leer repeticiones
	Para contador<-1 Hasta repeticiones Con Paso 1 Hacer
		num3<- num1 + num2
		num1=num2
		num2=num3
	Fin Para
	Escribir num3
FinAlgoritmo
