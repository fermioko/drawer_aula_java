package sp.senac.drawer.controller.requests;

public class TemperaturaRequest {

    private Double celsius;
    private String tipo;

    public TemperaturaRequest(Double celsius, String tipo) {
        this.celsius = celsius;
        this.tipo = tipo;
    }

    public Double getCelsius() {
        return celsius;
    }

    public void setCelsius(Double celsius) {
        this.celsius = celsius;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "TemperaturaRequest{" +
                "celsius=" + celsius +
                ", tipo='" + tipo + '\'' +
                '}';
    }
}
