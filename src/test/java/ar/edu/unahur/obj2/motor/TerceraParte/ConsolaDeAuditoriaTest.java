package ar.edu.unahur.obj2.motor.TerceraParte;

import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.motor.PaqueteRed;
import ar.edu.unahur.obj2.motor.PrimeraParte.BloqueoPorIP;
import ar.edu.unahur.obj2.motor.PrimeraParte.IPoliticasDeFiltrado;
import ar.edu.unahur.obj2.motor.SegundaParte.MotorDeInspeccion;
import ar.edu.unahur.obj2.motor.SegundaParte.MotorFrontera;
import ar.edu.unahur.obj2.motor.SegundaParte.MotorInterno;

public class ConsolaDeAuditoriaTest {
    @Test
    void testEstadoCambiado() {
        PaqueteRed paquete = new PaqueteRed();
        paquete.setIPOrigen(123);
        paquete.setIPDestino(555);
        paquete.setPuerto(8080);
        MotorFrontera motor = new MotorFrontera();
        motor.setFirmasDeMalware(123);
        motor.setPaquete(paquete);
        IObserver consola = new ConsolaDeAuditoria();
        motor.agregarSistemaInteresado(consola);
        motor.setPaquete(paquete);
        IPoliticasDeFiltrado politica = new BloqueoPorIP();
        motor.setPolitica(politica);
        motor.aprobacion();
    }
}
