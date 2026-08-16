package com.krakedev.peaje.util;

import com.krakedev.peaje.entidades.Vehiculo;

public class ImpresorUtil {
	
	
	public void imprimirVehiculo(Vehiculo vehiculo) {
		
		System.out.println("Placa: " + vehiculo.getPlaca());
		System.out.println("Tipo: " + vehiculo.getTipo());
		System.out.println("Propietario: " + vehiculo.getPropietario().getNombre());
		System.out.println("Cedula: " + vehiculo.getPropietario().getCedula());
		System.out.println("Apellido: " + vehiculo.getPropietario().getApellido());
		System.out.println("Id tag: " + vehiculo.getTag().getIdTag());
		System.out.println("Saldo: " + vehiculo.getTag().getSaldo());
		
		
	}
	
}
