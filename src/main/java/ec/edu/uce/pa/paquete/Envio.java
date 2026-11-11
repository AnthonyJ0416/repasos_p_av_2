package ec.edu.uce.pa.paquete;

public class Envio {
    private String codigoRastreo;
    private double pesoKg;
    private boolean esInternacional;
    private String destino;
    public Envio(String codigoRastreo, double pesoKg, boolean esInternacional, String destino) {
        this.codigoRastreo = codigoRastreo;
        this.pesoKg = pesoKg;
        this.esInternacional = esInternacional;
        this.destino = destino;
    }
    public String getCodigoRastreo() {
        return codigoRastreo;
    }
    public void setCodigoRastreo(String codigoRastreo) {
        this.codigoRastreo = codigoRastreo;
    }
    public double getPesoKg() {
        return pesoKg;
    }
    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }
    public boolean isEsInternacional() {
        return esInternacional;
    }
    public void setEsInternacional(boolean esInternacional) {
        this.esInternacional = esInternacional;
    }
    public String getDestino() {
        return destino;
    }
    public void setDestino(String destino) {
        this.destino = destino;
    }
    @Override
    public String toString() {
        return "Envio [codigoRastreo=" + codigoRastreo + ", pesoKg=" + pesoKg + ", esInternacional=" + esInternacional
                + ", destino=" + destino + "]";
    }
    
    

}
