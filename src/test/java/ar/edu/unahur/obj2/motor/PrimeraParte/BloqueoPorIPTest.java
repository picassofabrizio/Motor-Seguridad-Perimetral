package ar.edu.unahur.obj2.motor.PrimeraParte;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.motor.PaqueteRed;

public class BloqueoPorIPTest {
    @Test
    void testEvaluar() {
        PaqueteRed paquete = new PaqueteRed();
        paquete.setIPOrigen(123);
        BloqueoPorIP bloqueo = new BloqueoPorIP();
        bloqueo.setIpMaliciosa(123);
        bloqueo.evaluar(paquete);
    }

    @Test
    void testGetIpMaliciosa() {
        BloqueoPorIP bloqueo = new BloqueoPorIP();
        bloqueo.setIpMaliciosa(123);
        assertEquals(123, bloqueo.getIpMaliciosa());
    }

    @Test
    void testSetIpMaliciosa() {
        BloqueoPorIP bloqueo = new BloqueoPorIP();
        bloqueo.setIpMaliciosa(123);
        assertEquals(123, bloqueo.getIpMaliciosa());
    }
}
