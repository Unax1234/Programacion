Algoritmo ejercicio12
	Definir nombre, continuar Como Caracter
	Definir nota, aprobados Como Real
	aprobados=0 
	Repetir
		Escribir "Introduce tu nombre y tu nota"
		Leer nombre, nota
		Si nota>= 6 Entonces
			aprobados=aprobados+1
		Fin Si
		Escribir "Quieres seguir ?"
		Leer continuar
		
	Hasta Que continuar = "no"
	Escribir aprobados, " son los aprobados"
FinAlgoritmo
