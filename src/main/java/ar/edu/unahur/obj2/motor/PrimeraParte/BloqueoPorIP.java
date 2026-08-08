package ar.edu.unahur.obj2.motor.PrimeraParte;

import ar.edu.unahur.obj2.motor.PaqueteRed;

public class BloqueoPorIP implements IPoliticasDeFiltrado {
    private Integer ipMaliciosa;

    @Override
    public void evaluar(PaqueteRed paquete) {
        if (paquete.getIPOrigen() == ipMaliciosa) {
            paquete.esSospechoso = true;
            System.out.println("El paquete es sospechoso");
        }
    }

    public Integer getIpMaliciosa() {
        return ipMaliciosa;
    }

    public void setIpMaliciosa(Integer ipMaliciosa) {
        this.ipMaliciosa = ipMaliciosa;
    }

}
