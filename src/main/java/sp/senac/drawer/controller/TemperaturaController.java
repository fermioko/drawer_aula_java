package sp.senac.drawer.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sp.senac.drawer.controller.requests.TemperaturaRequest;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/converter")
public class TemperaturaController {

    @PostMapping("/temperatura")
    public ResponseEntity<Map<String, Double>> converterTemperatura(@RequestBody TemperaturaRequest request){

        Double celsius = request.getCelsius();
        String tipo = request.getTipo();

        Map<String, Double> resultado = new HashMap<>();

        if ("fahrenheit".equalsIgnoreCase(tipo)){
            Double fahrenheit = (celsius * 9 / 5) + 32;
            resultado.put("fahrenheit", fahrenheit);
        } else if ("kelvin".equalsIgnoreCase(tipo)) {
            Double kelvin = celsius + 273.15;
            resultado.put("kelvin", kelvin);
        }else {
            return ResponseEntity.badRequest().build();
        }

        return ResponseEntity.ok(resultado);
    }

}
