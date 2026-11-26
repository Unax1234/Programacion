Algoritmo ejercicio18
	Definir numero Como entero
	numero <- Aleatorio(0,100)
	//Escribir numero
	
	Definir dato Como Caracter
	Escribir "Teclea un número o fin si deseas dejar de jugar"
	Leer dato
	
	Mientras dato <> "fin"
		Si ConvertirANumero(dato) = numero Entonces // no coinciden los tipos
			Escribir "Enhorabuena has ganado"
			dato <- "fin" // para acabar
		Sino
			si ConvertirANumero(dato) < numero Entonces
				Escribir " Prueba otra vez con un número más grande"
			Sino
				Escribir " Prueba otra vez con un número más pequeño"
			FinSi
			Escribir "Teclea un número o fin si deseas dejar de jugar"
			Leer dato
		FinSi
	Fin mientras
FinAlgoritmo

