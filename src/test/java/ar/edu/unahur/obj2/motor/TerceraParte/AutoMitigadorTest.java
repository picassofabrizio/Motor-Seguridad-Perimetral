package ar.edu.unahur.obj2.motor.TerceraParte;

import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.motor.PaqueteRed;
import ar.edu.unahur.obj2.motor.PrimeraParte.BloqueoPorIP;
import ar.edu.unahur.obj2.motor.PrimeraParte.IPoliticasDeFiltrado;
import ar.edu.unahur.obj2.motor.PrimeraParte.PoliticaEstricta;
import ar.edu.unahur.obj2.motor.SegundaParte.MotorDeInspeccion;
import ar.edu.unahur.obj2.motor.SegundaParte.MotorInterno;

public class AutoMitigadorTest {
    @Test
    void testAgregarIPListaNegraTemporal() {
        PaqueteRed paquete = new PaqueteRed();
        IPoliticasDeFiltrado politica = new BloqueoPorIP();
        paquete.setIPOrigen(124);
        paquete.setIPDestino(565);
        paquete.setPuerto(8080);
        MotorInterno motor = new MotorInterno();
        motor.setTokenDeConfianza(123);
        motor.InspeccionProfunda(paquete);
        IObserver consola = new ConsolaDeAuditoria();
        IObserver mitigador = new AutoMitigador();  
        motor.agregarSistemaInteresado(mitigador);
        motor.agregarSistemaInteresado(consola);
        motor.setPaquete(paquete);
        motor.setPolitica(politica);
        motor.aprobacion();
    }

    @Test
    void testEstadoCambiado() {
        PaqueteRed paquete = new PaqueteRed();
        IPoliticasDeFiltrado politica = new BloqueoPorIP();
        paquete.setIPOrigen(123);
        paquete.setIPDestino(555);
        paquete.setPuerto(8080);
        MotorInterno motor = new MotorInterno();
        motor.setTokenDeConfianza(143);
        motor.InspeccionProfunda(paquete);
        IObserver consola = new ConsolaDeAuditoria();
        IObserver mitigador = new AutoMitigador();  
        motor.agregarSistemaInteresado(mitigador);
        motor.agregarSistemaInteresado(consola);
        motor.setPolitica(politica);
        motor.setPaquete(paquete);
        motor.aprobacion();
    }

    @Test
    void testGetListaNegraTemporal() {
        PaqueteRed paquete = new PaqueteRed();
        paquete.setIPOrigen(123);
        paquete.setIPDestino(585);
        paquete.setPuerto(8880);
        MotorInterno motor = new MotorInterno();
        motor.setTokenDeConfianza(126);
        motor.InspeccionProfunda(paquete);
        IObserver consola = new ConsolaDeAuditoria();
        IObserver mitigador = new AutoMitigador();  
        motor.agregarSistemaInteresado(mitigador);
        motor.agregarSistemaInteresado(consola);
        IPoliticasDeFiltrado politica = new BloqueoPorIP();
        motor.setPolitica(politica);
        motor.setPaquete(paquete);
        motor.aprobacion();
    }
}
