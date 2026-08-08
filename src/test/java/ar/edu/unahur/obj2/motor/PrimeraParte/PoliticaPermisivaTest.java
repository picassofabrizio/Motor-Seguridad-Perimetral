package ar.edu.unahur.obj2.motor.PrimeraParte;

import org.junit.jupiter.api.Test;

import ar.edu.unahur.obj2.motor.PaqueteRed;

public class PoliticaPermisivaTest {
    @Test
    void testAgregarPolitica() {
        PaqueteRed paquete = new PaqueteRed();
        paquete.setIPOrigen(123);  
        PoliticaPermisiva politica = new PoliticaPermisiva();
        BloqueoPorIP bloqueoIP = new BloqueoPorIP();
        bloqueoIP.setIpMaliciosa(123); 
        politica.agregarPolitica(bloqueoIP);
    }

    @Test
    void testEvaluar() {
        PaqueteRed paquete = new PaqueteRed();
        paquete.setIPOrigen(123);
        PoliticaPermisiva politica = new PoliticaPermisiva();
        BloqueoPorIP bloqueoIP = new BloqueoPorIP();
        bloqueoIP.setIpMaliciosa(123);
        politica.agregarPolitica(bloqueoIP);
        politica.evaluar(paquete);
    }

    @Test
    void testRemoverPolitica() {
        PaqueteRed paquete = new PaqueteRed();
        paquete.setIPOrigen(123);
        PoliticaPermisiva politica = new PoliticaPermisiva();
        BloqueoPorIP bloqueoIP = new BloqueoPorIP();
        bloqueoIP.setIpMaliciosa(123);
        politica.agregarPolitica(bloqueoIP);
        politica.removerPolitica(bloqueoIP);
    }
}
