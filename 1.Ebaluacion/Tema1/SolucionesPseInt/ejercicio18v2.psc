Algoritmo sin_titulo
	Definir numero Como entero
	numero <- Aleatorio(0,100)
	//Escribir numero
	
	Definir dato Como Caracter
	
	
	Repetir
		Escribir "Teclea un número o fin si deseas dejar de jugar"
		Leer dato
		si (dato  <> "fin") entonces
				Si ConvertirANumero(dato) = numero Entonces // no coinciden los tipos
					Escribir "Enhorabuena has ganado"
					dato <- "fin" // para acabar
				Sino
					si ConvertirANumero(dato) < numero Entonces
						Escribir " Prueba otra vez con un número más grande"
					Sino
						Escribir " Prueba otra vez con un número más pequeño"
					FinSi
				FinSi
		
		FinSi
	Hasta que dato = "fin"
FinAlgoritmo
