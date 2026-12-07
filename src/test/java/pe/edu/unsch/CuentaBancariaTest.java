package pe.edu.unsch;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

public class CuentaBancariaTest {

    @Test
    void depositoDebeIncrementarSaldo() {
        CuentaBancaria cuenta = new CuentaBancaria(100);
        cuenta.depositar(50);
        assertEquals(150, cuenta.obtenerSaldo());
    }

    @Test
    void transferenciaDebeMoverSaldoEntreCuentas() {
        CuentaBancaria origen = new CuentaBancaria(500);
        CuentaBancaria destino = new CuentaBancaria(100);

        boolean resultado = origen.transferir(destino, 200);

        assertTrue(resultado);
        assertEquals(300, origen.obtenerSaldo());
        assertEquals(300, destino.obtenerSaldo());
    }

    @Test
    void transferenciaDebeRechazarseSiNoHaySaldoSuficiente() {
        CuentaBancaria origen = new CuentaBancaria(50);
        CuentaBancaria destino = new CuentaBancaria(0);

        assertFalse(origen.transferir(destino, 100));
        assertEquals(50, origen.obtenerSaldo());
    }
}