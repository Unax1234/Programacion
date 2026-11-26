Proceso ejercicio15
	Definir n1,n2,n3,contador Como Entero
	Definir serie Como Caracter
	
	Escribir "¿ Cuántos números quieres de la serie de Fibonacci?"
	Leer nroFinal
	
	n1<-0
	Escribir n1 // Primer número de la serie
	n2<-1
	Escribir n2	// Segundo número de la serie
	contador<-2
	// serie <- n1 + " " + n2 + " "
	serie <- ConvertirATexto(n1) + " " + ConvertirATexto(n2) + " " // Para sacarlos en la misma línea.
	
	Mientras contador < nroFinal Hacer
		n3 <- n1 + n2
		Escribir n3 // Suma de los dos anteriores
		serie <- serie + ConvertirATexto(n3) + " " 
		contador <- contador + 1
		n1 <- n2 // Actualizar los dos anteriores.
		n2 <- n3
	Fin Mientras
	
	Escribir "El número " , nroFinal , " de la serie es " , n2
	Escribir " Toda la serie " , serie
FinProceso
