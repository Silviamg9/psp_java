package com;

import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.*;
public class Ej1_Basico {

	public static void main (String [] args) throws Exception{
		
		Utils.imprimeArgs(args);
		
		Process proceso = new ProcessBuilder(Utils.sh(String.join(" ", args))).start();
		
		/**
		 * INPUT STREAM :: Flujo de entrada de bytes (0's y 1's) en byte[]
		 */
		
		InputStream flujo_entrada_de_datos = proceso.getInputStream();
		InputStreamReader lector_de_flujo = new InputStreamReader(flujo_entrada_de_datos);
		
		
		/**
		 * BUFFERED READER se utiliza para leer el flujo de entra de proceso para devolver (String linea)
		 */
		
		BufferedReader br = new BufferedReader(lector_de_flujo);
		String linea;
		// Bucle para leer todas las lineas que vengan del proceso hijo
		while ((linea = br.readLine()) != null) {
			System.out.println(linea);
		}
		br.close();
		
		
		
		//Espera que finalice el proceso
		int return_code = proceso.waitFor();
		
		if (return_code == 0) {
			System.out.println("El proceso ha finalizado correctamente");
		} else {
			System.out.println("El proceso ha finalizado con errores");
		}
		System.out.println(return_code);

	}
}
