package com.krakedev.peaje.servicios;

import com.krakedev.peaje.entidades.Conductor;
import com.krakedev.peaje.entidades.TagElectronico;
import com.krakedev.peaje.entidades.Vehiculo;
import com.krakedev.peaje.util.ValidadorUtil;

public class EstacionPeaje {
	
	
	private int codigoEstacion = 500;
	private double tarifaLiviano = 1.00;
	private double tarifaPesado = 2.50;
	
	
	public EstacionPeaje() {
		
	}


	public int getCodigoEstacion() {
		return codigoEstacion;
	}


	public void setCodigoEstacion(int codigoEstacion) {
		this.codigoEstacion = codigoEstacion;
	}


	public double getTarifaLiviano() {
		return tarifaLiviano;
	}


	public void setTarifaLiviano(double tarifaLiviano) {
		this.tarifaLiviano = tarifaLiviano;
	}


	public double getTarifaPesado() {
		return tarifaPesado;
	}


	public void setTarifaPesado(double tarifaPesado) {
		this.tarifaPesado = tarifaPesado;
	}
	
	public Vehiculo registrarVehiculo(String placa, String tipo, Conductor propietario, TagElectronico tag){
		
		ValidadorUtil validador  = new ValidadorUtil();
		
		
		if(validador.esTipoValido(tipo)) {
			Vehiculo v = new Vehiculo(placa);
			v.setTipo(tipo);
			v.setPropietario(propietario);
			v.setTag(tag);
			return v;
		}else {
			System.out.println("Tipo de vehículo no valido.");
			return null;
		}
	}
	
	
	public void recargarTag(TagElectronico tag, double monto) {
	    ValidadorUtil validador = new ValidadorUtil();
	    
	    if(validador.esMontoValido(monto)) {
	    	double saldoActual = tag.getSaldo();
	    	tag.setSaldo(saldoActual + monto);
	    	System.out.println("Recarga exitosa. Nuevo saldo: " + tag.getSaldo());
	    }else {
	    	System.out.println("El monto a recargar debe ser mayor a 0.");
	    }
	}
	
	public void cobrarPeaje(Vehiculo vehiculo) {
		double tarifa = 0.0;
		
		if(vehiculo.getTipo() == "L") {
			tarifa = tarifaLiviano;
		}else if(vehiculo.getTipo() == "P") {
			tarifa = tarifaPesado;
		}
		
		TagElectronico tag = vehiculo.getTag();
		
		if (tag != null && tag.getSaldo() >= tarifa) {
	        tag.setSaldo(tag.getSaldo() - tarifa);
	        System.out.println("Peaje cobrado exitosamente: " + tarifa + ". Saldo restante: " + tag.getSaldo());
	    } else {
	        System.out.println("Saldo insuficiente para cobrar el peaje.");
	    }
	}
	
	public void transferirSaldoTag(TagElectronico origen, TagElectronico destino, double monto) {
	    ValidadorUtil validador = new ValidadorUtil();

	    if (validador.esMontoValido(monto) && origen.getSaldo() >= monto) {
	        origen.setSaldo(origen.getSaldo() - monto);
	        destino.setSaldo(destino.getSaldo() + monto);
	        System.out.println("Transferencia exitosa de: " + monto);
	    } else {
	        System.out.println("No se pudo realizar la transferencia");
	    }
	}
}
