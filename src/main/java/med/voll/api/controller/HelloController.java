package med.voll.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController // Indica que é um controller APIRest
@RequestMapping("/hello") //Caminho para requisicao
public class HelloController {

    @GetMapping // Indica o tipo da requisicao
    public String olaMundo() {
        return "Hello World Spring";
    }

}