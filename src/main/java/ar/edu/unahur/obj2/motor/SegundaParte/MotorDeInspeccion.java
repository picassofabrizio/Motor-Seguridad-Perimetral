package ar.edu.unahur.obj2.motor.SegundaParte;

import java.util.ArrayList;

import ar.edu.unahur.obj2.motor.PaqueteRed;
import ar.edu.unahur.obj2.motor.PrimeraParte.IPoliticasDeFiltrado;
import ar.edu.unahur.obj2.motor.TerceraParte.IObserver;

public abstract class MotorDeInspeccion {
    private ArrayList<Integer> IPsOrigen;
    private IPoliticasDeFiltrado politica;
    private PaqueteRed paquete;
    protected ArrayList<IObserver> sistemasInteresados = new ArrayList<>();

    public void agregarSistemaInteresado(IObserver sistema) {
        sistemasInteresados.add(sistema);
    }

    public void eliminarSistemaInteresado(IObserver sistema) {
        sistemasInteresados.remove(sistema);
    }

    public void setPaquete(PaqueteRed paquete) {
        this.paquete = paquete;
    }

    public PaqueteRed getPaquete() {
        return paquete;
    }

    public void registrarPaquete(PaqueteRed paquete) {
        IPsOrigen.add(paquete.getIPOrigen());
    }

    public void setPolitica(IPoliticasDeFiltrado politica) {
        this.politica = politica;
    }

    public IPoliticasDeFiltrado getPolitica() {
        return this.politica;
    }

    public void filtrarPaquete(PaqueteRed paquete) {
        politica.evaluar(paquete);
        if (paquete.esSospechoso()) {
            paquete.estadoDelPaquete = "Amenaza";
            System.out.println("El paquete es una amenaza");
        }
    }


    public void aprobacion(){
        filtrarPaquete(paquete);
        if (paquete.esSospechoso()) {
            for (IObserver sistema : sistemasInteresados) {
                sistema.estadoCambiado(paquete);
            }
        }
        else {
            InspeccionProfunda(paquete);
            if (paquete.esSospechoso()) {
                for (IObserver sistema : sistemasInteresados) {
                    sistema.estadoCambiado(paquete);
                }
            }  
            else {
                paquete.estadoDelPaquete = "Trafico Seguro";
                System.out.println("El paquete fue aprobado");
            }
        }
    };

    public abstract void InspeccionProfunda(PaqueteRed paquete);




}
