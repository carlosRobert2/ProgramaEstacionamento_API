package com.teste.estacionamento.estacionamentoTeste.repository;

import com.teste.estacionamento.estacionamentoTeste.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

}
