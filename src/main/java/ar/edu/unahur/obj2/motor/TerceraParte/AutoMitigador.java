package ar.edu.unahur.obj2.motor.TerceraParte;

import java.util.ArrayList;

import ar.edu.unahur.obj2.motor.PaqueteRed;

public class AutoMitigador implements IObserver {
    private ArrayList<Integer> ListaNegraTemporal;

    public AutoMitigador() {
        this.ListaNegraTemporal = new ArrayList<>();
    }

    public ArrayList<Integer> getListaNegraTemporal() {
        return ListaNegraTemporal;
    }

    public void agregarIPListaNegraTemporal(PaqueteRed paquete) {
        this.ListaNegraTemporal.add(paquete.getIPOrigen());
    }

    @Override
    public void estadoCambiado(PaqueteRed paquete) {
        if (paquete.esSospechoso) {
            agregarIPListaNegraTemporal(paquete);
        }
    }

}
