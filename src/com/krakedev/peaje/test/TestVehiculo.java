package com.krakedev.peaje.test;

import com.krakedev.peaje.entidades.Conductor;
import com.krakedev.peaje.entidades.TagElectronico;
import com.krakedev.peaje.entidades.Vehiculo;
import com.krakedev.peaje.servicios.EstacionPeaje;
import com.krakedev.peaje.util.ImpresorUtil;

public class TestVehiculo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
		// 1. Crear conductor y tag
        Conductor conductor = new Conductor("1723456789", "Juan", "Pérez");
        TagElectronico tag1 = new TagElectronico("TAG-001");

        // 2. Crear estación de peaje
        EstacionPeaje estacion = new EstacionPeaje();

        // 3. Registrar vehículo mediante el servicio de estación
        Vehiculo vehiculo1 = estacion.registrarVehiculo("PBX-1234", "L", conductor, tag1);

        // 4. Probar método imprimir propio del vehículo
        System.out.println("--- IMPRIMIR VEHÍCULO (DATOS PROPIOS) ---");
        vehiculo1.imprimir();

        // 5. Probar recargar tag y cobrar peaje
        System.out.println("\n--- OPERACIONES DE RECARGA Y COBRO ---");
        estacion.recargarTag(tag1, 10.0);
        estacion.cobrarPeaje(vehiculo1);

        // 6. Probar ImpresorUtil (muestra información completa)
        System.out.println("\n--- IMPRESOR UTIL (INFORMACIÓN COMPLETA) ---");
        ImpresorUtil impresor = new ImpresorUtil();
        impresor.imprimirVehiculo(vehiculo1);

        // 7. Probar transferencia entre tags
        System.out.println("\n--- TRANSFERENCIA DE SALDO ---");
        TagElectronico tag2 = new TagElectronico("TAG-002");
        estacion.transferirSaldoTag(tag1, tag2, 4.0);
        
        System.out.println("Saldo Tag 1: " + tag1.getSaldo());
        System.out.println("Saldo Tag 2: " + tag2.getSaldo());
	}

}
