package ar.edu.unahur.obj2.motor;

public class PaqueteRed {
    private Integer IPOrigen;
    private Integer IPDestino;
    private Integer puerto;
    public boolean esSospechoso = false;
    public String estadoDelPaquete = "procesando";
    
    public Integer getIPOrigen() {
        return IPOrigen;
    }
    public void setIPOrigen(Integer iPOrigen) {
        IPOrigen = iPOrigen;
    }
    public Integer getIPDestino() {
        return IPDestino;
    }
    public void setIPDestino(Integer iPDestino) {
        IPDestino = iPDestino;
    }
    public Integer getPuerto() {
        return puerto;
    }
    public void setPuerto(Integer puerto) {
        this.puerto = puerto;
    }

    public boolean esSospechoso() {
        return esSospechoso;
    }    
}
