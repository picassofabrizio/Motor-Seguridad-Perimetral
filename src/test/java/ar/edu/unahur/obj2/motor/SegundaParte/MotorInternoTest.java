package ar.edu.unahur.obj2.motor.SegundaParte;

import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.motor.PaqueteRed;

public class MotorInternoTest {
    @Test
    void testInspeccionProfunda() {
        PaqueteRed paquete = new PaqueteRed();
        paquete.setIPOrigen(123);
        paquete.setIPDestino(456);
        paquete.setPuerto(8080);
        MotorInterno motor = new MotorInterno();
        motor.setTokenDeConfianza(123);
        motor.InspeccionProfunda(paquete);
    }

    @Test
    void testGetTokenDeConfianza() {
        MotorInterno motor = new MotorInterno();
        motor.setTokenDeConfianza(123);
        motor.getTokenDeConfianza();    
        motor.setTokenDeConfianza(123);
        motor.getTokenDeConfianza();
    }



    @Test
    void testSetTokenDeConfianza() {
        PaqueteRed paquete = new PaqueteRed();
        paquete.setIPOrigen(123);
        paquete.setIPDestino(456);
        paquete.setPuerto(8080);
        MotorInterno motor = new MotorInterno();
        motor.setTokenDeConfianza(123);
        
    }
}
