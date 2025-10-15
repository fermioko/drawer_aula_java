package sp.senac.drawer.controller.reponses;

public class CalculadoraResponse {

    private Double resultado;

    public CalculadoraResponse(Double resultado) {

        this.resultado = resultado;
    }

    public Double getResultado() {
        return resultado;
    }

    public void setResultado(Double resultado) {
        this.resultado = resultado;
    }
}
