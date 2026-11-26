Algoritmo ejercicio12
	Definir contador,nota Como Entero
	contador = 0
	Repetir
		Escribir "Teclea una nota"
		leer nota
		// validar nota
		Si nota >= 6 Entonces
			contador <- contador + 1
		Fin Si
		Escribir "¿ Quieres continuar?"
		leer respuesta
		// Validar respuesta
	Hasta Que respuesta = "no"
	Escribir contador
FinAlgoritmo


