
Algoritmo ejercicio7
	Definir nota Como Entero
	Escribir "Introduce la nota (0 al 10)"
	Leer nota
	Si nota >= 0 y nota <= 10 Entonces
		Si nota < 5 Entonces
			// suspendido
			Si nota < 4 Entonces
				Escribir "Muy deficiente"
			SiNo
				Escribir "Insuficiente"
			Fin Si
		SiNo
			// Aprobado
			Si nota < 7 Entonces
				Si nota < 6 Entonces
					Escribir "Suficiente"
				SiNo
					Escribir "Bien"
				Fin Si
			SiNo
				Si nota <= 8 Entonces
					Escribir "Notable"
				SiNo
					Escribir "Sobresaliente"
				Fin Si
			Fin Si
		Fin Si
	SiNo
		Escribir "La nota introducida no es correcta"
	Fin Si
FinAlgoritmo



