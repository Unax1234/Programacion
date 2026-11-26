Algoritmo ejercicio13
	Definir contador,nota,sumaNotas Como Entero
	contador = 0
	sumaNotas = 0
	Repetir
		Escribir "Teclea una nota"
		leer nota
		// Validar nota
		contador = contador + 1
		sumaNotas = sumaNotas + nota
		Escribir "¿ Quieres continuar?"
		leer respuesta
		// Validar respuesta
	Hasta Que respuesta = "no"
	Escribir sumaNotas / contador
	
FinAlgoritmo
