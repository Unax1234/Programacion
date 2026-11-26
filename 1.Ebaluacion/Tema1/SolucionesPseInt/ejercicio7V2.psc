Algoritmo ejercicio7
	Definir nota como entero
	Escribir "Introduce la nota (0 al 10)"
	Leer nota
	// Quito la validación de nota.
	Segun nota Hacer
		0,1,2,3:
			Escribir "Muy Deficiente"
		4:
			Escribir "Insuficiente"
		5:
			Escribir "Suficiente"
		6:
			Escribir "Bien"
		7,8:
			Escribir "Notable"
		9,10:
			Escribir "Sobresaliente"
			// Si valido la nota no hace falta
		De Otro Modo:
			Escribir "La nota introducida no es correcta"
	Fin Segun
	// Si la nota es un número real no sirve esta solución.
FinAlgoritmo



