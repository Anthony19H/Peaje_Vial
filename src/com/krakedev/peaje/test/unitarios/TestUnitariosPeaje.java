package com.krakedev.peaje.test.unitarios;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

import com.krakedev.peaje.entidades.Conductor;
import com.krakedev.peaje.entidades.TagElectronico;
import com.krakedev.peaje.entidades.Vehiculo;
import com.krakedev.peaje.servicios.EstacionPeaje;
import com.krakedev.peaje.util.ValidadorUtil;

public class TestUnitariosPeaje {

    // --- COBERTURA DE RAMAS: ValidadorUtil ---

    @Test
    public void testEsMontoValido_Ramas() {
        ValidadorUtil validador = new ValidadorUtil();
        
        // Rama TRUE: monto > 0
        assertTrue(validador.esMontoValido(10.0));
        
        // Rama FALSE: monto <= 0
        assertFalse(validador.esMontoValido(0.0));
        assertFalse(validador.esMontoValido(-5.0));
    }

    @Test
    public void testEsTipoValido_Ramas() {
        ValidadorUtil validador = new ValidadorUtil();
        
        // Rama TRUE: "L" o "P"
        assertTrue(validador.esTipoValido("L"));
        assertTrue(validador.esTipoValido("P"));
        
        // Rama FALSE: tipo distinto
        assertFalse(validador.esTipoValido("X"));
    }

    // --- COBERTURA DE RAMAS: EstacionPeaje.registrarVehiculo ---

    @Test
    public void testRegistrarVehiculo_TipoValido() {
        EstacionPeaje estacion = new EstacionPeaje();
        Conductor conductor = new Conductor("1712345678", "Juan", "Pérez");
        TagElectronico tag = new TagElectronico("TAG-100");
        
        // Rama IF TRUE: tipo válido ("L")
        Vehiculo vehiculo = estacion.registrarVehiculo("PBX-1234", "L", conductor, tag);
        
        assertNotNull(vehiculo);
        assertEquals("PBX-1234", vehiculo.getPlaca());
    }

    @Test
    public void testRegistrarVehiculo_TipoInvalido() {
        EstacionPeaje estacion = new EstacionPeaje();
        Conductor conductor = new Conductor("1712345678", "Juan", "Pérez");
        TagElectronico tag = new TagElectronico("TAG-100");
        
        // Rama ELSE (FALSE): tipo inválido
        Vehiculo vehiculo = estacion.registrarVehiculo("PBX-1234", "Z", conductor, tag);
        
        assertNull(vehiculo);
    }

    // --- COBERTURA DE RAMAS: EstacionPeaje.recargarTag ---

    @Test
    public void testRecargarTag_MontoValido() {
        EstacionPeaje estacion = new EstacionPeaje();
        TagElectronico tag = new TagElectronico("TAG-001");
        
        // Rama IF TRUE
        estacion.recargarTag(tag, 15.0);
        assertEquals(15.0, tag.getSaldo(), 0.001);
    }

    @Test
    public void testRecargarTag_MontoInvalido() {
        EstacionPeaje estacion = new EstacionPeaje();
        TagElectronico tag = new TagElectronico("TAG-001");
        
        // Rama ELSE (FALSE)
        estacion.recargarTag(tag, -5.0);
        assertEquals(0.0, tag.getSaldo(), 0.001);
    }

    // --- COBERTURA DE RAMAS: EstacionPeaje.cobrarPeaje ---

    @Test
    public void testCobrarPeaje_VehiculoLiviano_SaldoSuficiente() {
        EstacionPeaje estacion = new EstacionPeaje();
        Conductor conductor = new Conductor("1712345678", "Ana", "López");
        TagElectronico tag = new TagElectronico("TAG-001");
        
        // Rama tipo "L" + Saldo suficiente
        Vehiculo vehiculo = estacion.registrarVehiculo("PBA-1111", "L", conductor, tag);
        estacion.recargarTag(tag, 5.0);
        
        estacion.cobrarPeaje(vehiculo);
        assertEquals(4.0, tag.getSaldo(), 0.001); // Se resta $1.00
    }

    @Test
    public void testCobrarPeaje_VehiculoPesado_SaldoSuficiente() {
        EstacionPeaje estacion = new EstacionPeaje();
        Conductor conductor = new Conductor("1712345678", "Carlos", "Ruiz");
        TagElectronico tag = new TagElectronico("TAG-002");
        
        // Rama tipo "P" + Saldo suficiente
        Vehiculo vehiculo = estacion.registrarVehiculo("PBA-2222", "P", conductor, tag);
        estacion.recargarTag(tag, 5.0);
        
        estacion.cobrarPeaje(vehiculo);
        assertEquals(2.5, tag.getSaldo(), 0.001); // Se resta $2.50
    }

    @Test
    public void testCobrarPeaje_SaldoInsuficiente() {
        EstacionPeaje estacion = new EstacionPeaje();
        Conductor conductor = new Conductor("1712345678", "Ana", "López");
        TagElectronico tag = new TagElectronico("TAG-003");
        
        // Rama Saldo Insuficiente (ELSE)
        Vehiculo vehiculo = estacion.registrarVehiculo("PBA-3333", "L", conductor, tag);
        
        estacion.cobrarPeaje(vehiculo); // El saldo es 0, requiere al menos 1.0
        assertEquals(0.0, tag.getSaldo(), 0.001);
    }

    // --- COBERTURA DE RAMAS: EstacionPeaje.transferirSaldoTag ---

    @Test
    public void testTransferirSaldoTag_Exitoso() {
        EstacionPeaje estacion = new EstacionPeaje();
        TagElectronico origen = new TagElectronico("TAG-001");
        TagElectronico destino = new TagElectronico("TAG-002");
        
        // Rama IF TRUE: monto válido y saldo origen suficiente
        estacion.recargarTag(origen, 10.0);
        estacion.transferirSaldoTag(origen, destino, 4.0);
        
        assertEquals(6.0, origen.getSaldo(), 0.001);
        assertEquals(4.0, destino.getSaldo(), 0.001);
    }

    @Test
    public void testTransferirSaldoTag_SaldoInsuficiente() {
        EstacionPeaje estacion = new EstacionPeaje();
        TagElectronico origen = new TagElectronico("TAG-001");
        TagElectronico destino = new TagElectronico("TAG-002");
        
        // Rama ELSE (FALSE): se intenta transferir más de lo que posee
        estacion.recargarTag(origen, 2.0);
        estacion.transferirSaldoTag(origen, destino, 5.0);
        
        assertEquals(2.0, origen.getSaldo(), 0.001);
        assertEquals(0.0, destino.getSaldo(), 0.001);
    }
}