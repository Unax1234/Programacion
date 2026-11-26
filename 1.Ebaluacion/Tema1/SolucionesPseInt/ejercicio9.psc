Algoritmo ejercicio9
	Definir n1,n2,n3 Como Entero
	Escribir "Teclea tres números"
	leer n1,n2,n3
	Si n1 > n2 y n1 > n3 Entonces
		Escribir n1, " es el más grande"
		// El más pequeño tiene que ser el dos y el tres
		Si n2 > n3 Entonces
			Escribir n3, " es el más pequeño"
		SiNo
			Escribir n2, " es el más pequeño"
		Fin Si
	SiNo
		// n1 no es el más grande. Será n2 o n3
		Si n2 > n3 Entonces
			Escribir n2, " es el más grande"
			// Si n2 es el más grandes, n1 o n3 será el más pequeño.
			Si n1 > n3 Entonces
				Escribir n3, " es el más pequeño"
			SiNo
				Escribir n1, " es el más pequeño"
			Fin Si
		SiNo
			// El más grande no es n1 ni n2
			Escribir n3, " es el más grande"
			Si n1 > n2 Entonces
				Escribir n2, " es el más pequeño"
			SiNo
				Escribir n1, " es el más pequeño"
			Fin Si
		Fin Si
		
	Fin Si
FinAlgoritmo

