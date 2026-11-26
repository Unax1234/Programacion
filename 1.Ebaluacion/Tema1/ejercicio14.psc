Algoritmo ejercicio14
	Definir nombre, nombremax, nombremin Como Caracter
	Definir nota, contador, maximo, minimo Como Real
	Escribir "Teclea la calificacion y el nombre de un alumno"
	Leer nota, nombre
	maximo<- calificacion
	minimo<-calificacion
	nombremax<-nombre
	nombremin<-nombre
	Para contador<-2 Hasta 10 Con Paso 1 Hacer
		Escribir "Teclea la calificacion y el nombre de un alumno"
		Leer nota, nombre
		Si nota> maximo Entonces
			maximo<- nota
			nombremax<-nombre
		SiNo
			Si calificacion< minimo Entonces
				minimo<- nota
				nombremin<- nombre
			FinSi
			
		Fin Si
	Fin Para
	
FinAlgoritmo
