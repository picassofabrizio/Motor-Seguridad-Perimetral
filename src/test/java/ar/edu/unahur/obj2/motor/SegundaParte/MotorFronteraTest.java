package ar.edu.unahur.obj2.motor.SegundaParte;

import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.motor.PaqueteRed;

public class MotorFronteraTest {
    @Test
    void testInspeccionProfunda() {
        PaqueteRed paquete = new PaqueteRed();
        paquete.setIPOrigen(123);
        paquete.setIPDestino(456);
        paquete.setPuerto(8080);
        MotorFrontera motor = new MotorFrontera();
        motor.setFirmasDeMalware(123);
        motor.InspeccionProfunda(paquete);
    }

    @Test
    void testGetFirmasDeMalware() {
        PaqueteRed paquete = new PaqueteRed();
        paquete.setIPOrigen(123);
        paquete.setIPDestino(456);
        paquete.setPuerto(8080);
        MotorFrontera motor = new MotorFrontera();
        motor.setFirmasDeMalware(146);
        motor.setFirmasDeMalware(789);
        motor.getFirmasDeMalware();

    }

    @Test
    void testSetFirmasDeMalware() {
        MotorFrontera motor = new MotorFrontera();
        motor.setFirmasDeMalware(123);
        motor.setFirmasDeMalware(456);
        motor.setFirmasDeMalware(789);
    }
}
