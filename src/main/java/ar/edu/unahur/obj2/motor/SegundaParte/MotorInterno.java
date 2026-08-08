package ar.edu.unahur.obj2.motor.SegundaParte;

import java.util.ArrayList;

import ar.edu.unahur.obj2.motor.PaqueteRed;

public class MotorInterno extends MotorDeInspeccion {
    private ArrayList<Integer> tokenDeConfianza;

    public ArrayList<Integer> getTokenDeConfianza() {
        return tokenDeConfianza;
    }

    public MotorInterno() {
        this.tokenDeConfianza = new ArrayList<>();
    }

    public void setTokenDeConfianza(Integer tokenDeConfianza) {
        this.tokenDeConfianza.add(tokenDeConfianza);
    }

    @Override
    public void InspeccionProfunda(PaqueteRed paquete) {
        for (Integer token : tokenDeConfianza) {
            if (paquete.getIPOrigen() != token) {
                paquete.esSospechoso = true;
                break;
            }
        }
    }

}
