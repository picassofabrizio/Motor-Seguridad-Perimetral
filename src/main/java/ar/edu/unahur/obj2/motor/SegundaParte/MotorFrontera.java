package ar.edu.unahur.obj2.motor.SegundaParte;

import java.util.ArrayList;

import ar.edu.unahur.obj2.motor.PaqueteRed;

public class MotorFrontera extends MotorDeInspeccion {
    private ArrayList<Integer> firmasDeMalware;

    public MotorFrontera() {
        this.firmasDeMalware = new ArrayList<>();
    }

    public ArrayList<Integer> getFirmasDeMalware() {
        return firmasDeMalware;
    }

    public void setFirmasDeMalware(Integer firma) {
        firmasDeMalware.add(firma);
    }

    @Override
    public void InspeccionProfunda(PaqueteRed paquete) {
        for (Integer firma : firmasDeMalware) {
            if (paquete.getIPOrigen() == firma) {
                paquete.esSospechoso = true;
                break;
            }
        }
    }

}
