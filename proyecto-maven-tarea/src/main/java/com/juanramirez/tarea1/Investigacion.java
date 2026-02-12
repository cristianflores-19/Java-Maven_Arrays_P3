package com.juanramirez.tarea1;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/**
 * Tarea 1 Parte 4 
 * Responder preguntas de Arrays
 */
public class Investigacion {

public static void EjecutarInvestigacion() {
	
	System.out.println("INVESTIGACION: Arreglos en JAVA");
	
	parte4_1_Declaracion();
	parte4_2_MetodosUtiles();
	parte4_3_Recorridos();
	parte4_4_DiferenciasArrayList();
	
}
/**
 * ¿Como se declara un arreglo en java?
 * Respuesta: Se puede declarar definiendo el tamaño o asignando valores directamente
 */
public static void parte4_1_Declaracion() {
	/**
	 * Forma 1: con tamaño definido
	 */
	
	int[] numeros= new int [5];
	System.out.println("Forma 1 (new int [5]): " + Arrays.toString(numeros));
	/**
	 * Forma 2: Declaracion e inicializacion explicita
	 */
	int[] valores = {1 ,2 ,3 ,4 , 5};
	System.out.println("Forma 2 (valores explicitos)" + Arrays.toString(valores));
}
/**
 * Metodos y utilidades principales de java
 */
public static void parte4_2_MetodosUtiles(){
	int[] data = {9, 3, 2, 1, 2};
	
	// 1. Arrays tostring: convierte el arreglo en una cadena legible 
	System.out.println("Original" + Arrays.toString(data));
	
	//2. Arrays.sort Ordena el arreglo 
	Arrays.sort(data);
	System.out.println("ordenando el arreglo" + Arrays.toString(data));
	
	//3. Arrays.binarySearch: Busca un elemento en un arreglo ordenado 
	// Devuelve el indice si lo encuentra o negativo si no
	int indice = Arrays.binarySearch(data, 3);
	System.out.println("Buscando el numero 3 en el arreglo" + indice);
	
	//4. Arrays.fill: rellena todo el arreglo con un valor
	int[] relleno = new int[5];
	Arrays.fill(relleno, 99);
	System.out.println("Rellenando con 99" + Arrays.toString(relleno));
	
	//5. Arrays.copyOf: copia el arreglo 
	int[] copia = Arrays.copyOf(data, 3);
	System.out.println("copiando" + Arrays.toString(copia));
}
/**
 * Como se reccoren los arreglos en java?
 */
 private static void parte4_3_Recorridos() {
	 String[] frutas = {"Manzana", "Banana", "cereza"};
	 
	 //1. For (tradicional)
	 System.out.println("For Tradicional: ");
	 for(int i=0; i<frutas.length; i++) {
		 System.out.println(frutas[i] + " ");
	 }
	 System.out.println();

     // 2. For-each (Más limpio)
     System.out.print("For-Each: ");
     for (String fruta : frutas) {
         System.out.print(fruta + " ");
     }
     System.out.println();

     // 3. Streams (Funcional, ideal para filtrar o transformar)
     System.out.print("Streams: ");
     Arrays.stream(frutas).forEach(f -> System.out.print(f + " "));
     System.out.println();
 }
 
 /**
  * 4.4 Diferencias entre Arreglos (Arrays) y ArrayList
  */
 
 private static void parte4_4_DiferenciasArrayList() {
	 /*
      * TEORÍA:
      * 1. TAMAÑO:
      * - Array: Fijo (length). No se puede cambiar una vez creado.
      * - ArrayList: Dinámico (size()). Crece automáticamente.
      * 2. TIPOS:
      * - Array: Primitivos (int) y Objetos.
      * - ArrayList: Solo Objetos (Integer, String). Usa "Autoboxing" para primitivos.
      * 3. RENDIMIENTO:
      * - Array: Más rápido y ligero en memoria.
      * - ArrayList: Ligeramente más lento por la gestión dinámica.
      */
	// Ejemplo Práctico
     // ARRAY: Tamaño fijo
     int[] arregloFijo = new int[2];
     arregloFijo[0] = 10;
     arregloFijo[1] = 20;
     // arregloFijo[2] = 30; // ESTO DARÍA ERROR (ArrayIndexOutOfBoundsException)
     System.out.println("Array (Fijo): Tamaño es " + arregloFijo.length);

     // ARRAYLIST: Tamaño dinámico
     List<Integer> listaDinamica = new ArrayList<>();
     listaDinamica.add(10); // Autoboxing (int -> Integer)
     listaDinamica.add(20);
     listaDinamica.add(30); // Se expande automáticamente
     listaDinamica.remove(0); // Método útil 'remove' no existe en Array simple
     
     System.out.println("ArrayList (Dinámico): Tamaño actual es " + listaDinamica.size());
     System.out.println("Contenido ArrayList: " + listaDinamica);
 }
}
