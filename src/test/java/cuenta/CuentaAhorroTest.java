package cuenta;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CuentaAhorroTest {


    @Test
    void alIngresarDineroElSaldoAumenta (){
        CuentaAhorro miCuenta = new CuentaAhorro("Alejandro", 1000); //Preparamos
        miCuenta.ingresar(251.26);
        assertEquals(1251.26, miCuenta.getSaldo());
    }

    @Test
    void noPuedoCrearCuentaConSaldoNegativo(){
        assertThrows(IllegalArgumentException.class, () -> new CuentaAhorro("Alejandro", -1000));
    }

    @Test
    void puedoCrearCuentaConSaldoCero(){
        CuentaAhorro miCuenta = new CuentaAhorro("Alejandro", 0);
        assertEquals(0, miCuenta.getSaldo());
    }

    @Test
    void noPuedoRetirarMasDeLoQueTengo(){
        CuentaAhorro miCuenta = new CuentaAhorro("Alejandro", 0);
        assertFalse(miCuenta.retirar(1));
    }

    @Test
    void comprobarQueToStringChuta(){
        CuentaAhorro miCuenta = new CuentaAhorro("Alejandro", 526.25);
        assertEquals("Alejandro: 526.25 euros", miCuenta.toString());
    }
}