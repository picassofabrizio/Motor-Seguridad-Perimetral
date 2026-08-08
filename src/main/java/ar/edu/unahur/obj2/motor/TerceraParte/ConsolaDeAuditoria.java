package ar.edu.unahur.obj2.motor.TerceraParte;

import ar.edu.unahur.obj2.motor.PaqueteRed;

public class ConsolaDeAuditoria implements IObserver {
    @Override
    public void estadoCambiado(PaqueteRed paquete) {
        System.out.println("Alerta de seguridad: Paquete rechazado desde la IP " + paquete.getIPOrigen());
    }

}
