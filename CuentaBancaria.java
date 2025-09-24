package Clases;

import java.util.ArrayList;
import java.util.Scanner;


public class CuentaBancaria {
		private double saldo;
		private String titular;
		private int numeroCuenta;
		private ArrayList<CuentaBancaria> numerosCuentas = new ArrayList<>();
		
		
		
		public CuentaBancaria(double saldo,Persona titular, int numeroCuenta) {
			this.saldo = saldo;
			this.titular = titular.getNombre();
			this.numeroCuenta = ((int)(Math.random() * 1000000) + 1);
			this.numerosCuentas = new ArrayList<>();
		} 
		
		
		public double getSaldo() {
			return saldo;
		}


		public double setSaldo(double saldo) {
			return this.saldo = saldo;
		}


		public String getTitular() {
			return titular;
		}


		public void setTitular(String titular) {
			this.titular = titular;
		}


		public int getNumeroCuenta() {
			return numeroCuenta;
		}


		public void setNumeroCuenta(int numeroCuenta) {
			this.numeroCuenta = numeroCuenta;
		}


		public ArrayList<CuentaBancaria> getNumerosCuentas() {
			return numerosCuentas;
		}


		public void setNumerosCuentas(ArrayList<CuentaBancaria> numerosCuentas) {
			this.numerosCuentas = numerosCuentas;
		}
		
		public void saldoActual() {
			System.out.println(this.saldo);
			
		}
		
		public void deposito () {
			Scanner deposito = new Scanner (System.in);
			System.out.println("Ingrese monto a despositar");
			this.saldo = saldo + deposito.nextDouble();
			System.out.println("Felcidades su nuevo saldo es:  " + this.saldo);
			System.out.println();
			
			}
		public void retiro () {
			double deposito = this.saldo;
			Scanner retiro = new Scanner (System.in);
			System.out.println("Ingrese monto a retirar:  ");
			this.saldo = (deposito - retiro.nextDouble());
			System.out.println("¡Retiro exitoso!");
			System.out.println("Su nuevo saldo  es : " + this.saldo);
			
		}
		
		public void despliegaInformacion() {
			 System.out.println("Saldo:  " + this.saldo);
			 System.out.println("titular:  " +  this.titular);
			 System.out.println("numeroCuenta:  " +  this.numeroCuenta);
		 }
		
		public void imprimeInformacionDeTodasLasCuentas() {
			for (CuentaBancaria c : numerosCuentas) {
				c.despliegaInformacion();
			}
		}
		
		public void mostrarNombres() {
		
			
		}
			
		@Override
		 public String toString () {
			return "Saldo= " + saldo + " " +
					", Titular= " + titular + " "+
					", Numero de cuenta = " + numeroCuenta;
					
			
		}
			
		}
