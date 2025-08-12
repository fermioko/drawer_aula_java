package sp.senac.drawer.controller.requests;

public class CalculadoraRequest {

    private Double num1;
    private Double num2;
    private String operacao;

    public CalculadoraRequest(Double num1, Double num2, String operacao) {
        this.num1 = num1;
        this.num2 = num2;
        this.operacao = operacao;
    }

    public Double getNum1() {
        return num1;
    }

    public void setNum1(Double num1) {
        this.num1 = num1;
    }

    public Double getNum2() {
        return num2;
    }

    public void setNum2(Double num2) {
        this.num2 = num2;
    }

    public String getOperacao() {
        return operacao;
    }

    public void setOperacao(String operacao) {
        this.operacao = operacao;
    }

    @Override
    public String toString() {
        return "CalculadoraRequest{" +
                "num1=" + num1 +
                ", num2=" + num2 +
                ", operacao='" + operacao + '\'' +
                '}';
    }
}
