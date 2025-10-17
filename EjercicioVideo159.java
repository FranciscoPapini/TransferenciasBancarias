package threads;

import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Lock;

public class EjercicioVideo159 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Banco banco = new Banco("Banco Macro");
					
		for(int i=0; i<100; i++) {
		
		Runnable r = new RealizarTransferencias(banco);
		
		Thread t = new Thread(r);
		
		t.start();
		
		}
		
	}

}


class Banco {
	
	private String nombreBanco;
	
	private CuentaBancaria[] cuentas;
	
	private Lock bloqueaBanco = new ReentrantLock();

	public Banco(String nombreBanco) {
		
		this.nombreBanco = nombreBanco;
				
		this.cuentas = new CuentaBancaria[100];
		
		for(int i=0; i<100; i++) {
			
			this.cuentas[i] = new CuentaBancaria(i, 2000);
			
		}
		
	}

	public String getNombreBanco() {
		return nombreBanco;
	}


	public CuentaBancaria[] getCuentas() {
		return cuentas;
	}


	public double getSaldoTotal() {
		
		double acumulador = 0;
		
		for(int i=0; i<100; i++) {
			
			acumulador += cuentas[i].getSaldo();
			
		}
		
		return acumulador;
	}
	
	public void transferencia(int cuentaOrigen, int cuentaDestino, int cantidad) {
		
		bloqueaBanco.lock();
		
		try {
			
			if(cuentas[cuentaOrigen].getSaldo() < cantidad) {
				
				System.out.println("No hay dinero suficiente en la cuenta: " + cuentaOrigen);
				
			} else {

				System.out.println("Cuenta Origen: " + cuentaOrigen + " Cuenta Destino: " + cuentaDestino);
				
				System.out.println("Saldo Cuenta Origen antes: " + cuentas[cuentaOrigen].getSaldo());
				System.out.println("Saldo Cuenta Destino antes: " + cuentas[cuentaDestino].getSaldo());
				
				cuentas[cuentaOrigen].setSaldo(cuentas[cuentaOrigen].getSaldo() - cantidad);
				cuentas[cuentaDestino].setSaldo(cuentas[cuentaDestino].getSaldo() + cantidad);
				
				System.out.println("Cantidad a Transferir: " + cantidad);
				System.out.println("Saldo Cuenta Origen despues: " + cuentas[cuentaOrigen].getSaldo());
				System.out.println("Saldo Cuenta Destino despues: " + cuentas[cuentaDestino].getSaldo());
				
				System.out.println("Saldo Total: " + getSaldoTotal());
				System.out.println(Thread.currentThread().getName());
				
			
			}
		
		} finally  {
			
			System.out.println("----------------------------------");

			bloqueaBanco.unlock();
			
		}
	
	}
	
}


class CuentaBancaria {
	
	private int numeroCuenta;
	private double saldo;
	
	public CuentaBancaria(int numeroCuenta, double saldo) {
		
		this.numeroCuenta = numeroCuenta;
		this.saldo = saldo;
	
	}

	public int getNumeroCuenta() {
		return numeroCuenta;
	}


	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
	
}


class RealizarTransferencias implements Runnable {
	
	private Banco banco;
	
	public RealizarTransferencias(Banco banco) {
		
		this.banco = banco;
		
	}
	
	
	public void run() {
		
		while (true) {
			
		int cuentaOrigen = (int) (Math.random() * 100);
		int cuentaDestino = (int) (Math.random() * 100);
		int cantidad = (int) (Math.random() * 2001);
		
		if(cuentaOrigen != cuentaDestino) {
			
			banco.transferencia(cuentaOrigen, cuentaDestino, cantidad);
		
		} else {
			
			System.out.println("----------------------------------");
			System.out.println("No se puede realizar la operacion sobre la misma cuenta de origen y destino");
			System.out.println("----------------------------------");

		}
		
		
		try {
			Thread.sleep(1000);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		}
		
	}	
	
}