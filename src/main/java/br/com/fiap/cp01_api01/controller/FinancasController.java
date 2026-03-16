package br.com.fiap.cp01_api01.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/financas")
public class FinancasController {
    
    @GetMapping("/selic")
    public String selic(){
        return "A taxa Selic atual é de 15,00% ao ano";
    }

    @GetMapping("/bolsa")
    public String bolsaB3() {
        return "A B3 (Brasil, Bolsa, Balcão) é a bolsa de valores brasileira e uma das principais infraestruturas de mercado financeiro do mundo";
    }
}
