package Clases;

import java.util.ArrayList;
import java.util.Scanner;
/**
 * La clase {@code Aplicacion} simula un sistema bancario básico
 * que permite gestionar varias cuentas bancarias.
 * 
 * <p>Ofrece un menú interactivo en consola donde el usuario puede:</p>
 * <ul>
 *   <li>Mostrar información de todas las cuentas.</li>
 *   <li>Realizar depósitos en cuentas específicas.</li>
 *   <li>Realizar retiros en cuentas específicas.</li>
 *   <li>Salir del programa.</li>
 * </ul>
 * 
 * <p>Esta clase hace uso de las clases {@code Persona} y {@code CuentaBancaria}
 * para representar a los titulares y sus cuentas.</p>
 * 
 * @author Ronnie
 * @version 1.0
 */
public class Aplicacion {
	  /**
     * Método principal que ejecuta la aplicación bancaria.
     * Crea una lista de cuentas bancarias asociadas a diferentes titulares
     * y despliega un menú de opciones para interactuar con ellas.
     * 
     * @param args Argumentos de línea de comandos (no se utilizan en este programa).
     */
	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		int opcion;
		// TODO Auto-generated method stub
		Persona titular1 = new Persona ("Johnatan" , 35);
		Persona titular2 = new Persona ("Roger" , 32);
		Persona titular3 = new Persona ("Eduardo", 38);
		
		
		CuentaBancaria cuenta1 = new CuentaBancaria (0, titular1, 0);
		CuentaBancaria cuenta2 = new CuentaBancaria (0, titular2, 0);
		CuentaBancaria cuenta3 = new CuentaBancaria (0, titular3, 0);
		
		ArrayList<CuentaBancaria> listaDeCuentas = new ArrayList<>();
		listaDeCuentas.add(cuenta1);
		listaDeCuentas.add(cuenta2);
		listaDeCuentas.add(cuenta3);
		
		do {
			System.out.println("=====APLICACION BANCARIA=====");
			System.out.println("1.Mostrar Informacion de todas las cuentas");
			System.out.println("2.Depositar");
			System.out.println("3.Retirar");
			System.out.println("0.Salir");
			System.out.println("Ingrese una opcion:  ");
			//System.out.println("Informacion");
			opcion = sc.nextInt();
			
			switch (opcion) {
			
			case 1: {
			     /**
                 * Muestra la cantidad total de cuentas y la información
                 * de cada una de ellas usando el método toString().
                 */
				System.out.print("Cantidad de cuentas :" + listaDeCuentas.size());
				System.out.println();
				for (CuentaBancaria cuenta : listaDeCuentas) {
					System.out.println(cuenta);
				}
				
				System.out.println();
				 
			} break;
			
			case 2: {
			    /**
                 * Permite al usuario seleccionar una cuenta existente
                 * e ingresar un monto a depositar.
                 */
					System.out.println("=====DEPOSITOS=====");
					System.out.println("Haz ingresado a la seccion de depositos");
					System.out.println("Ingrese cuenta a depositar");
					for (int i = 0; i < listaDeCuentas.size(); i++) {
						System.out.println("Cuenta: " + (i+1) + " "+  listaDeCuentas.get(i).getTitular());
					} System.out.println();
					
								int cuenta;
								cuenta = sc.nextInt();
									if(cuenta <1 || cuenta > listaDeCuentas.size()) {
										System.out.println("❌ Cuenta no existe.");
										break;
									}
									
									CuentaBancaria cuentaSeleccionada = listaDeCuentas.get(cuenta - 1);
									System.out.println("Haz seleccionado la cuenta de: " + cuentaSeleccionada.getTitular());
								    cuentaSeleccionada.deposito();
								    System.out.println();
								    break;
					
					} 
			
			
			case 3: {
				   /**
                 * Permite al usuario seleccionar una cuenta existente
                 * e ingresar un monto a retirar.
                 */
				System.out.println("=====RETIROS=====");
				System.out.println("Haz ingresado a la seccion de retiros");
				System.out.println("Ingrese cuenta para realizar retiro: ");
				for (int i = 0; i < listaDeCuentas.size(); i++) {
					System.out.println("Cuenta: " + (i+1) + " "+  listaDeCuentas.get(i).getTitular());
				} System.out.println();
				
							int cuenta;
							cuenta = sc.nextInt();
								if(cuenta <1 || cuenta > listaDeCuentas.size()) {
									System.out.println("❌ Cuenta no existe.");
									break;
								}
								
								CuentaBancaria cuentaSeleccionada = listaDeCuentas.get(cuenta - 1);
								System.out.println("Haz seleccionado la cuenta de: " + cuentaSeleccionada.getTitular());
							    cuentaSeleccionada.retiro();
							    System.out.println();
							    break;
				
				} 
		
				
				
			} 
			
		
		} while(opcion != 0);
			System.out.println("¡Gracias por usar nuestra app!");
		
		

	}

}