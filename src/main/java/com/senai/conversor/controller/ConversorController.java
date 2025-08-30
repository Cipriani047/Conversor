package com.senai.conversor.controller;

import com.senai.conversor.dto.RequisicaoDto;
import com.senai.conversor.dto.RespostaDto;
import com.senai.conversor.service.ConversorService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/converter")
public class ConversorController {

    ConversorService service;

    public ConversorController(ConversorService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<RespostaDto> converter(@RequestBody RequisicaoDto dados){
        RespostaDto resultado = service.converter(dados);
        return ResponseEntity.ok().body(resultado);
    }

}
