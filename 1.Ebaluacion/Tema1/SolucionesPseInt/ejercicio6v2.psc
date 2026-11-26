Algoritmo ejercicio6
	Definir nota Como Entero
	Escribir "Introduce la nota (0 al 10)"
	Leer nota
	Si nota >= 0 y nota <= 10 Entonces
		// Nota correcta
		Si nota < 5 Entonces
			Escribir "Suspendido"
		SiNo
			// Mayor o igual que 5
			Escribir "Aprobado"
		Fin Si
	SiNo
		Escribir "La nota introducida no es correcta"
	Fin Si
FinAlgoritmo
