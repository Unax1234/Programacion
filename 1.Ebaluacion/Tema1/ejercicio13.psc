Algoritmo ejercicio13
	Definir edad Como Entero
	Definir continuar Como Caracter
	Definir promedio, promediof, repeticiones Como Real
	promedio=0
	promediof=0
	repeticiones=0
	Repetir
		Escribir "Introduce tu edad"
		Leer edad
		promedio=promedio+edad
		repeticiones=repeticiones+ 1
		Escribir "quiere meter otra edad ?"
		Leer continuar
	Hasta Que continuar= "no"
	promediof=promedio/repeticiones
	Escribir promediof "es el promedio"
	
FinAlgoritmo
