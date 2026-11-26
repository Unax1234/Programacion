Algoritmo ejercicio10
	Definir consumo Como Entero
	// Constantes para los limites y para los precios
	Definir PRIMERTRAMO,SEGUNDOTRAMO,TERCERTRAMO Como Entero
	PRIMERTRAMO = 300
	SEGUNDOTRAMO = 500
	TERCERTRAMO = 800
	Definir PRIMERPRECIO,SEGUNDOPRECIO,TERCERPRECIO Como Real
	PRIMERPRECIO = 0.04
	SEGUNDOPRECIO = 0.03
	TERCERPRECIO = 0.02
	Definir DESCUENTO como real
	DESCUENTO = 1.25/100
	Escribir "Teclea el consumo mensual"
	Leer consumo
	Si consumo > PRIMERTRAMO Entonces
		Si consumo > SEGUNDOTRAMO Entonces
			importe <- PRIMERTRAMO * SEGUNDOPRECIO + (consumo - PRIMERTRAMO) * TERCERPRECIO
			Si consumo > TERCERTRAMO Entonces
				importe <- importe - importe * DESCUENTO		
			Fin Si
		SiNo
			//Entre 300 y 500
			importe <- consumo * SEGUNDOPRECIO
		Fin Si
	SiNo
		// <= 300
		importe <- consumo * PRIMERPRECIO
	Fin Si
	Escribir importe
FinAlgoritmo
	
