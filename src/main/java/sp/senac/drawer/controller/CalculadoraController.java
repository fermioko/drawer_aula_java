package sp.senac.drawer.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sp.senac.drawer.controller.requests.CalculadoraRequest;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/calcular")
public class CalculadoraController {

    @PostMapping("/operacao")
    public ResponseEntity<Map<String, Double>> calculadoraEP(@RequestBody CalculadoraRequest request){

        Double num1 = request.getNum1();
        Double num2 = request.getNum2();
        String operacao = request.getOperacao();

        Map<String, Double> resultado = new HashMap<>();

        if("+".equalsIgnoreCase(operacao)){
            Double somar = num1 + num2;
            resultado.put("+", somar);
        } else if ("-".equalsIgnoreCase(operacao)) {
            Double subtrair = num1 - num2;
            resultado.put("-", subtrair);
        } else if ("*".equalsIgnoreCase(operacao)) {
            Double multiplicar = num1 * num2;
            resultado.put("resultado", multiplicar);
        } else if ("/".equalsIgnoreCase(operacao)) {
            if (num2 == 0) {
                return ResponseEntity.badRequest().body(Map.of("error", Double.NaN));
            }
            Double dividir = num1 / num2;
            resultado.put("resultado", dividir);
        } else {
            return ResponseEntity.badRequest().build();
        }
        return ResponseEntity.ok(resultado);
    }

}
