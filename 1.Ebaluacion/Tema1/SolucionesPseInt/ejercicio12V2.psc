Algoritmo ejercicio12
	Definir contador,nota Como Entero
	contador = 0
	Repetir
		Repetir
			Escribir "Teclea una nota"
			leer nota
			// Sin mensaje de error
		Hasta Que nota >= 0 y nota <= 10
		
		Si nota >= 6 Entonces
			contador <- contador + 1
		Fin Si
		
		Repetir
			Escribir "¿ Quieres continuar?"
			leer respuesta
			// Con mensaje de error
			si respuesta <> "si" y respuesta <> "no" entonces
				Escribir "Responde si o no"
			FinSi
		Hasta que respuesta = "no" o respuesta = "si"
		
	Hasta Que respuesta = "no"
	Escribir contador

FinAlgoritmo
