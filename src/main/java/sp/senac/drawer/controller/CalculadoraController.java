package sp.senac.drawer.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sp.senac.drawer.controller.reponses.CalculadoraResponse;
import sp.senac.drawer.controller.requests.CalculadoraRequest;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/calcular")
public class CalculadoraController {

    @PostMapping("/operacao")
    public ResponseEntity<CalculadoraResponse> calcularEP(@RequestBody CalculadoraRequest request) {

        Double num1 = request.getNum1();
        Double num2 = request.getNum2();
        String operacao = request.getOperacao();

        //Map<String, Double> resultado = new HashMap<>();
        Double resultado = 0.0;

        if ("+".equalsIgnoreCase(operacao)) {
            //Double somar = num1 + num2;
            //resultado.put("resultado", somar);
            resultado = num1 + num2;
        } else if ("-".equalsIgnoreCase(operacao)) {
            resultado = num1 - num2;
            /*Double subtrair = num1 - num2;
            resultado.put("resultado", subtrair);*/
        } else if ("*".equalsIgnoreCase(operacao)) {
            resultado = num1 * num2;
            /*Double multiplicar = num1 * num2;
            resultado.put("resultado", multiplicar);*/
        } else if ("/".equalsIgnoreCase(operacao)) {
            if (num2 == 0) {
                return ResponseEntity.ok().body(new CalculadoraResponse(Double.parseDouble("0.0")));
            }
            resultado = num1 / num2;
            /*Double dividir = num1 / num2;
            resultado.put("resultado", dividir);*/
        } else {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok().body(new CalculadoraResponse(resultado));
    }

}

//'http://192.168.56.1:8080/calcular/operacao';
