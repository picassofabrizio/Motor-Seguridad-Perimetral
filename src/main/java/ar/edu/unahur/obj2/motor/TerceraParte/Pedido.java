package ar.edu.unahur.obj2.motor.TerceraParte;

import java.util.ArrayList;

public class Pedido {
    private ArrayList<IObserver> cliente;
    private String estadoDelPaquete;

    public Pedido() {
        this.cliente = new ArrayList<>();
    }

    public void agregarCliente(IObserver cliente) {
        this.cliente.add(cliente);
    }

    public void eliminarCliente(IObserver cliente) {
        this.cliente.remove(cliente);
    }
    
    public ArrayList<IObserver> getObservers() {
        return cliente;
    }
    public void setObservers(ArrayList<IObserver> observers) {
        this.cliente = observers;
    }
    public String getEstadoDelPaquete() {
        return estadoDelPaquete;
    }
    public void setEstadoDelPaquete(String estadoDelPaquete) {
        this.estadoDelPaquete = estadoDelPaquete;
    }

    
}
