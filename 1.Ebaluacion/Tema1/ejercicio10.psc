Algoritmo ejercicio10
	Definir mins, h Como Real
	Escribir "Introduce los minutos "
	Leer mins
	Si mins<=300 Entonces
		h<- mins * 0.04
		Escribir h 
	SiNo
		Si mins >300 y mins <500 Entonces
			h<- mins * 0.03
			Escribir h
		SiNo
			Si mins>= 500 Entonces
				h<- 300*0.03 + (mins -300 )*0.02
				Escribir h
			FinSi
		FinSi
	Fin Si
	
FinAlgoritmo
