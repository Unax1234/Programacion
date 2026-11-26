Algoritmo ejercicio11
	Definir nombre, sexo Como Caracter
	Definir edad, peso, estatura, aptas, aptos, aptes Como Real
	aptas = 0
	aptos = 0
	aptes<- 0
	Repetir
		Escribir "Introduce tu nombre"
		Leer nombre
		Escribir "Introduce tu sexo"
		Leer sexo
		Escribir "Introduce tu edad"
		Leer edad
		Escribir "Introduce tu peso"
		Leer peso
		Escribir "Introduce tu estatura"
		Leer estatura
		Si sexo = "mujer" Entonces
			Si peso > 60 y estatura > 1.60 Entonces
				aptas= aptas  + 1
			FinSi
		SiNo
				Si peso> 70 y estatura> 1.70 Entonces
					aptos= aptos +1
				FinSi
		Fin Si
		aptes = aptes + 1
	Hasta Que aptes = 3
	Escribir aptos, " chicos aptos ", aptas, " chicas aptas"
	
	
FinAlgoritmo
