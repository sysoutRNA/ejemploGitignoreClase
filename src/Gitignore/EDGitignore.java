package Gitignore;

import java.text.DecimalFormat;
import java.util.Random;
import java.util.Scanner;

public class EDGitignore {

	public static void main(String[] args) {
		ejercicio4(2,10,15,30,40);
	}
/*
 * Ejercicio 1 (1,5 puntos) Escribe una función que muestre por pantalla el resultado de aplicar la siguiente fórmula a 
 * todos los números enteros desde 500 hasta 100 (en ese orden):

	Deben mostrarse todos los números en una misma línea separados por dos guiones (--).

 */
	public static void ejercicio1() {
		double resultado=0;
		for(int x=500;x>=100;x--) {	
			resultado=Math.cbrt(Math.PI*Math.pow(x, 4)); //en una linea
			System.out.print(resultado+"--");
		}
	}
	public static void ejercicio1v2() {
		double resultado=0,aux;
		for(int x=500;x>=100;x--) {	
			aux=Math.PI*Math.pow(x, 4);
			resultado=Math.cbrt(aux); //divido la operación en dos operaciones independientes.
			System.out.print(resultado+"--");
		}
	}
	//Versión con bucle while
	public static void ejercicio1v3() {
		double resultado=0;
		int x=500;
		while(x>=100) {
			resultado=Math.cbrt(Math.PI*Math.pow(x, 4)); //en una linea
			System.out.print(resultado+"--");
			x--;
		}
	}
	/*
	 * Ejercicio 2 (1 punto) Crea una función que calcule y devuelva el volumen de una pirámide de base cuadrada.
	 *  La función tendrá como parámetros de entrada la longitud del lado y la altura, ambos decimales. La función 
	 *  tendrá como salida (decimal) el volumen calculado de acuerdo a la siguiente expresión:
		V=L^2*h/3
		Desde el método main(), llama a la función que acabas de crear e imprime el volumen calculado con exactamente dos
		 cifras decimales.
	 */
	public static double ejercicio2(double lado, double altura) {
		return (lado*lado*altura)/3;
	}
	public static double ejercicio2v2(double lado, double altura) {
		double volumen=(lado*lado*altura)/3;
		return volumen;
	}
	
	/*
	 * Ejercicio 3 (1,5 puntos) Desarrolla un programa para entrenar el cálculo mental de las operaciones combinadas. 
	 * El programa le mostrará al usuario una operación combinada formada por tres números enteros generados de forma 
	 * aleatoria con el siguiente formato
					a+bc
		Donde a es un número entero aleatorio entre 2 y 200 y b y c son números enteros aleatorios entre 2 y 12. 
		El programa le pedirá al usuario que introduzca la solución a la operación combinada planteada usando el 
		siguiente formato de ejemplo:
						18+7x6=
		El programa continuará mostrando operaciones combinadas al usuario de forma ininterrumpida hasta que el usuario 
		cometa un error. Una vez el usuario cometa un error, le mostrará cuál era el resultado correcto de esta última 
		operación y le indicará cuántas operaciones correctas ha realizado.*/
	
	public static void ejercicio3() {
		Scanner teclado=new Scanner(System.in);
		Random generador=new Random();
		int a=0,b=0,c=0,resultado=0,respuesta=0,correctas=0;
		do {
			//genero la operación:
			a=generador.nextInt(2,201);
			b=generador.nextInt(2,13);
			c=generador.nextInt(2,13);
			resultado=a+b*c; //calculo el resultado, que deberé comparar con el introducido por el usuario
			System.out.println(a+"+"+b+"x"+c); //a+bxc
			respuesta=teclado.nextInt(); //pido la respuesta al usuario
			correctas++; //suponemos que la respuesta es correcta
		}while(resultado==respuesta); //El bucle while indica siempre la condición de mantenimiento, no de salida.
		correctas--; //le quito la última respuesta, ya que fue incorrecta.
		System.out.println("El resultado de la última operación era "+a+"+"+b+"x"+c+"="+resultado);
		System.out.println("Total respuestas correctas: "+correctas);
	}
	
	/*
	 * Ejercicio 4 (2 puntos) Crea una función con cinco parámetros de entrada denominados a,b,c,d y e,  
	 * todos de tipo entero. La función generará 50 números enteros aleatorios entre a y e y calculará cuántos números de éstos están en los siguientes 5 rangos:
		[a,b)
		[b,c)
		[c,d)
		[d,e]
		La función mostrará por pantalla cuántos números hay en cada rango mediante un mensaje en pantalla. 

	 */
	public static void ejercicio4(int a,int b,int c,int d,int e) {
		Random generador=new Random();
		int rangoAB=0,rangoBC=0,rangoCD=0,rangoDE=0,numero;
		for(int i=0;i<50;i++) {
			numero=generador.nextInt(a,e+1); //Genero números entre a y e+1
			if(numero>=a&&numero<b) {
				rangoAB++;
			}else if(numero>=b&&numero<c) {
				rangoBC++;
			}else if(numero>=c&&numero<d) {
				rangoCD++;
			}else if(numero>=d&&numero<=e) {
				rangoDE++;
			}
		}
		System.out.println("Cántidad de números en rango ["+a+","+b+")="+rangoAB);
		System.out.println("Cántidad de números en rango ["+b+","+c+")="+rangoBC);
		System.out.println("Cántidad de números en rango ["+c+","+d+")="+rangoCD);
		System.out.println("Cántidad de números en rango ["+d+","+e+"]="+rangoDE);
	}
	
	/*
	 * Ejercicio 5 (2 puntos) Se desea crear una aplicación que calcule en qué categoría están los futbolistas en 
	 * función de su edad. El programa pedirá la edad del futbolista, que será un número entero entre 5 y 18 (incluidos). 
	 * Cada vez que el usuario vaya a introducir un nuevo futbolista se le debe indicar en el mensaje el índice de ese jugador, 
	 * comenzando desde 0. Si el usuario introduce una edad no válida se le notificará mediante un mensaje en pantalla. Cuando 
	 * el usuario introduzca un -1 el programa dejará de pedir edades y le mostrará cuántos jugadores de fútbol hay en cada
	 * categoría,de acuerdo a la siguiente tabla:
		Edad
		Categoría
		Prebenjamín De 5 a 7 años
		Benjamín De 8 a 9 años
		Alevin De 10 a 11 años
		Infantil De 12 a 13 años
		Cadete De 14 a 15 años
		Juvenil De 16 a 18 años
		Además, el programa mostrará la media de edad de todos los futbolistas y cuántos futbolistas 
		se han introducido en total.
	 */
	public static void ejercicio5() {
		int indiceJugador=0,prebenjamines=0,benjamines=0,alevines=0,infantiles=0,cadetes=0,juveniles=0;
		int edad=0;
		double media,acumuladoEdades=0;
		Scanner teclado=new Scanner(System.in);
		do {
			System.out.println("Introduce la edad del jugador "+indiceJugador);
			edad=teclado.nextInt(); //leemos la edad del jugador
			//Calculamos en qué categoría está:
			//Lo puedo hacer con un switch
			switch(edad) {
				case 5,6,7:
					prebenjamines++;
					acumuladoEdades+=edad;
					indiceJugador++;
					break;
				case 8,9:
					benjamines++;
					acumuladoEdades+=edad;
					indiceJugador++;
					break;
				case 10,11:
					alevines++;
					acumuladoEdades+=edad;
					indiceJugador++;
					break;
				case 12,13:
					infantiles++;
					acumuladoEdades+=edad;
					indiceJugador++;
					break;
				case 14,15:
					cadetes++;
					acumuladoEdades+=edad;
					indiceJugador++;
					break;
				case 16,17,18:
					juveniles++;
					acumuladoEdades+=edad;
					indiceJugador++;
					break;
				case -1:
					break; //el caso de que sea -1 este switch no hace nada
				default:
					System.out.println("Edad no válida");
			}
			//o con una structura de if
			if(edad==5||edad==6||edad==7) {
				prebenjamines++;
				acumuladoEdades+=edad;
				indiceJugador++;
			}else if(edad==8||edad==9) {
				benjamines++;
				acumuladoEdades+=edad;
				indiceJugador++;
			}else if(edad==10||edad==11) {
				alevines++;
				acumuladoEdades+=edad;
				indiceJugador++;
			}else if(edad==12||edad==13) {
				infantiles++;
				acumuladoEdades+=edad;
				indiceJugador++;
			}else if(edad==14||edad==15) {
				cadetes++;
				acumuladoEdades+=edad;
				indiceJugador++;
			}else if(edad==16||edad==17||edad==18) {
				juveniles++;
				acumuladoEdades+=edad;
				indiceJugador++;
			}else if((edad>18||edad<5)&&edad!=-1) { //-1 no cuenta como edad, es valor de salida.
				System.out.println("Edad no válida");
			}
		}while(edad!=-1); //el programa continuará hasta que el usuario introduzca un -1
		media=acumuladoEdades/indiceJugador;
		System.out.println("Hay "+indiceJugador+" jugadores en total");
		System.out.println("Distribución por categorías:\r\n"
						  +"Prebenjamines:"+prebenjamines+"\r\n"+
						  "Benjamines: "+benjamines+"\r\n"
						  +"Alevines: "+alevines+"\r\n"
						  +"Infantiles: "+infantiles+"\r\n"
						  +"Cadetes: "+cadetes+"\r\n"
						  +"Juveniles: "+juveniles);
	}
	
	
	/*Ejercicio 6 (1 punto) Crea una función que reciba como parámetro de entrada dos números enteros y una variable de tipo 
	 *lógico (boolean). La función calculará y devolverá:
	  -Si la variable boolean es true, calculará la suma de todos los números enteros entre los dos pasados como parámetros 
	  (incluidos). Por ejemplo, si se le pasa un 2 y un 10 calcularía 2+3+4+5+6+7+8+9+10=54
      -Si la variable boolean es false, calculará el producto de todos los números enteros entre los dos pasados 
      como parámetros (incluidos). Por ejemplo, si se le pasa un 2 y un 7, calcularía 2·3·4·5·6·7=5040
	  
	  La función deberá retornar el valor calculado.*/

	public static int ejercicio6(int a,int b,boolean opcion) {
		int valor=0; //Es el valor que calculamos con la operación suma o la operación multiplicación según el valor de opcion
		if(opcion) {
			//si opción es true...
			for(int i=a;i<=b;i++) {
				valor+=i; //es lo mismo que valor=valor+i;
			}
		}else {
			//si opción es false...multiplico. Lo hago con un bucle while por cambiar
			valor=1;//pongo valor a 1 ya que voy a multiplicar y no puedo multiplicar por 0
			int i=a; //inicializo la variable auxiliar i al valor inicial a
			while(i<=b) {
				valor*=i;//Es lo mismo que valor=valor*i;
				i++;
			}
			
		}

		
		return valor;
	}
}