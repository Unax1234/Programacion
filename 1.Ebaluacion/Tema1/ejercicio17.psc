Algoritmo ejercicio17
	Definir  base, exponente, potencia, i Como Entero
	Escribir "Ingresa la base (positiva):"
	Leer  base
	Escribir "Ingresa el exponente (positivo):"
	Leer exponente
	potencia<-1
	Para i<-1 Hasta exponente Hacer
		potencia<- potencia*base
	Fin Para
	Escribir "La potencia es : ", potencia
FinAlgoritmo
