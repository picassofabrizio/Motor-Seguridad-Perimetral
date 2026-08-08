package ar.edu.unahur.obj2.motor.PrimeraParte;

import ar.edu.unahur.obj2.motor.PaqueteRed;

public class BloqueoPorPuerto implements IPoliticasDeFiltrado {
    private Integer puertoMalicioso;

    @Override
    public void evaluar(PaqueteRed paquete) {
        if (paquete.getPuerto() == puertoMalicioso) {
            paquete.esSospechoso = true;
            System.out.println("El paquete es sospechoso");
        }
    }

    public Integer getPuertoMalicioso() {
        return puertoMalicioso;
    }

    public void setPuertoMalicioso(Integer puertoMalicioso) {
        this.puertoMalicioso = puertoMalicioso;
    }

}
