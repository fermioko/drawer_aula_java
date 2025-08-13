package sp.senac.drawer.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import sp.senac.drawer.controller.requests.PessoaRequest;

@RestController
@RequestMapping("/pessoa")
public class PessoaController {

    @PostMapping("/salvar")
    public ResponseEntity<Void> salvarPessoa(@RequestBody PessoaRequest request){
        System.out.println("Pessoa recebida: " + request);
        return ResponseEntity.ok().build();
    }

}