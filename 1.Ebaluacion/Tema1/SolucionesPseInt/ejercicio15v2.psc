Funcion generarN3 ( n1 por referencia,n2 por referencia,serie Por Referencia )
	Definir n3 Como Entero
	n3 <- n1 + n2
	Escribir n3 
	serie <- serie + ConvertirATexto(n3) + " "
	n1 <- n2
	n2 <- n3
Fin Funcion

Funcion nroFinal <- solicitarNumero
	Definir nroFinal Como Entero
	Repetir
		Escribir "¿ Cuántos números quieres de la serie de Fibonacci?"
		Leer nroFinal
	hasta que nroFinal >= 0
Fin Funcion




Proceso ejercicio15
	Definir n1,n2,n3,contador,nroFinal Como Entero
	Definir serie Como Caracter
	
	nroFinal = solicitarNumero
	
	
	n1<-1
	Escribir n1
	n2<-1
	Escribir n2
	contador<-2
	serie <- ConvertirATexto(n1) + " " + ConvertirATexto(n2) + " "
	
	Mientras contador < nroFinal Hacer
		generarN3(n1,n2,serie)
		contador <- contador + 1
	Fin Mientras
	Escribir serie
FinProceso
