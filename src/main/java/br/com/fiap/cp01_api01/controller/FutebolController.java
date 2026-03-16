package br.com.fiap.cp01_api01.controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping ("/copa")
public class FutebolController {

    @GetMapping("/2026")
    public String copa(){
        return "A próxima copa do mundo é em 2026, e será histórica por ser a primeira sediada por três países (EUA, México e Canadá), contando com um número recorde de 48 seleções e 104 jogos";
    }


}
