package com.teste.estacionamento.estacionamentoTeste.controller;


import com.teste.estacionamento.estacionamentoTeste.model.Usuario;
import com.teste.estacionamento.estacionamentoTeste.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/usuario")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioservice;

    @GetMapping
    private ResponseEntity<List<Usuario>> findAll(){
        return ResponseEntity.ok(usuarioservice.findAll());
    }



}
