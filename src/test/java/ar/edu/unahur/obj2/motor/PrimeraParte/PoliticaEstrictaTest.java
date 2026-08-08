package ar.edu.unahur.obj2.motor.PrimeraParte;

import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.motor.PaqueteRed;

public class PoliticaEstrictaTest {
    @Test
    void testAgregarPolitica() {
        PaqueteRed paquete = new PaqueteRed();
        paquete.setIPOrigen(123);
        paquete.setIPDestino(456);
        BloqueoPorIP bloqueoIP = new BloqueoPorIP();
        bloqueoIP.setIpMaliciosa(123);
        BloqueoPorPuerto bloqueoPuerto = new BloqueoPorPuerto();   
        bloqueoPuerto.setPuertoMalicioso(8080);
        PoliticaEstricta politica = new PoliticaEstricta();
        politica.agregarPolitica(bloqueoIP);
        politica.agregarPolitica(bloqueoPuerto);        
    }

    @Test
    void testEvaluar() {
        PaqueteRed paquete = new PaqueteRed();
        paquete.setIPOrigen(123);
        paquete.setIPDestino(456);
        BloqueoPorIP bloqueoIP = new BloqueoPorIP();
        bloqueoIP.setIpMaliciosa(123);
        BloqueoPorPuerto bloqueoPuerto = new BloqueoPorPuerto();   
        bloqueoPuerto.setPuertoMalicioso(8080);
        PoliticaEstricta politica = new PoliticaEstricta();
        politica.agregarPolitica(bloqueoIP);
        politica.agregarPolitica(bloqueoPuerto);
        politica.evaluar(paquete);
    }

    @Test
    void testRemoverPolitica() {
        PaqueteRed paquete = new PaqueteRed();
        paquete.setIPOrigen(123);
        paquete.setIPDestino(456);
        BloqueoPorIP bloqueoIP = new BloqueoPorIP();
        bloqueoIP.setIpMaliciosa(123);
        BloqueoPorPuerto bloqueoPuerto = new BloqueoPorPuerto();   
        bloqueoPuerto.setPuertoMalicioso(8080);
        PoliticaEstricta politica = new PoliticaEstricta();
        politica.agregarPolitica(bloqueoIP);
        politica.agregarPolitica(bloqueoPuerto);
        politica.removerPolitica(bloqueoIP);
    }
}
