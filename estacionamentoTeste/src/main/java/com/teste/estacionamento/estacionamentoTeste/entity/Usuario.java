package com.teste.estacionamento.estacionamentoTeste.entity;

//troquei Entity por *, ou seja, jakarta.persistence.entity por jakarta.persistence.*
import jakarta.persistence.*;

import java.io.Serializable;


@Entity
@Table(name = "usuarios")
public class Usuario implements Serializable {


    private Long id;

}
