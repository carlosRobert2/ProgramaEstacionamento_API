package com.teste.estacionamento.estacionamentoTeste.service;

import com.teste.estacionamento.estacionamentoTeste.model.Usuario;
import com.teste.estacionamento.estacionamentoTeste.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;



    public List<Usuario> findAll(){
        return usuarioRepository.findAll();
    }

}
