Funcion resultado <- multiplicar ( exponente Por Valor,base por valor )
	definir veces,resultado Como Entero
	resultado = 1
	Para veces = 1 Hasta exponente Con Paso 1 Hacer
		resultado = resultado * base
	Fin Para
Fin Funcion

Funcion nro <- leerNumero ( mensaje )
	Repetir
		Escribir mensaje
		Leer nro
	Hasta que nro >=0
Fin Funcion



Algoritmo ejercicio17
	Definir base,exponente,resultado Como Entero
	
	base = leerNumero("Teclea la base")
	exponente = leerNumero("Teclea el sistema")

	resultado = multiplicar(exponente,base)
	
	Escribir base, " al ", exponente, " es igual a ", resultado
	
FinAlgoritmo
