package ar.edu.unahur.obj2.motor.PrimeraParte;

import java.util.ArrayList;

import ar.edu.unahur.obj2.motor.PaqueteRed;

public class PoliticaPermisiva implements IPoliticasDeFiltrado {
    ArrayList<IPoliticasDeFiltrado> politicas = new ArrayList<>();

    @Override
    public void evaluar(PaqueteRed paquete) {
        for (IPoliticasDeFiltrado politica : politicas) {
            politica.evaluar(paquete);
            if (paquete.esSospechoso()) {
                break;
                }
            }
    }

    public void agregarPolitica(IPoliticasDeFiltrado politica) {
        politicas.add(politica);
    }

    public void removerPolitica(IPoliticasDeFiltrado politica) {
        politicas.remove(politica);
    }
}
