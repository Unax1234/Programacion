Algoritmo ejercicio10
	Definir consumo Como Entero
	Escribir "Teclea el consumo mensual"
	Leer consumo
	Si consumo > 300 Entonces
		Si consumo > 500 Entonces
			importe <- 300 * 0.03 + (consumo - 300) * 0.02
			Si consumo > 800 Entonces
				importe <- importe - importe * 1.25/100
			Fin Si
		SiNo
			//Entre 300 y 500
			importe <- consumo * 0.03
		Fin Si
	SiNo
		// <= 300
		importe <- consumo * 0.04
	Fin Si
	Escribir importe
FinAlgoritmo

