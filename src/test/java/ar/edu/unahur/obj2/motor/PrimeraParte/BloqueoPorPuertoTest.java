package ar.edu.unahur.obj2.motor.PrimeraParte;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.motor.PaqueteRed;

public class BloqueoPorPuertoTest {
    @Test
    void testEvaluar() {
        PaqueteRed paquete = new PaqueteRed();
        paquete.setIPDestino(8080);
        BloqueoPorPuerto bloqueo = new BloqueoPorPuerto();
        bloqueo.setPuertoMalicioso(8080);
        bloqueo.evaluar(paquete);
    }

    @Test
    void testGetPuertoMalicioso() {
        BloqueoPorPuerto bloqueo = new BloqueoPorPuerto();
        bloqueo.setPuertoMalicioso(8080);
        assertEquals(8080, bloqueo.getPuertoMalicioso());
    }

    @Test
    void testSetPuertoMalicioso() {
        BloqueoPorPuerto bloqueo = new BloqueoPorPuerto();
        bloqueo.setPuertoMalicioso(8080);
        assertEquals(8080, bloqueo.getPuertoMalicioso());
    }
}
