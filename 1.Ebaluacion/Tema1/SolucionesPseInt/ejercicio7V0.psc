Algoritmo ejercicio7
Definir nota Como Entero
Escribir "Introduce la nota (0 al 10)"
Leer nota
Si nota >= 0 y nota <= 10 Entonces
	Si nota < 4 Entonces
		Escribir "Muy deficiente"
	SiNo
		Si nota < 5 entonces
			Escribir "Insuficiente"
		SiNo
			si nota < 6 Entonces
				Escribir "Suficiente"
			SiNo
				Si nota < 7 Entonces
					Escribir "Bien"
				SiNo
					Si nota <= 8 Entonces
						Escribir "Notable"
					Sino 
						Escribir "Sobresaliente"
					FinSi
				FinSi
			FinSi
		FinSi
	FinSi
SiNo
	Escribir "La nota introducida no es correcta"
Fin Si
FinAlgoritmo




