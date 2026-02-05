package com.knebel.estudos.jakarta.scopes;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.ApplicationScoped;

import java.util.UUID;

/*O que é: O bean é um "Singleton". Vive enquanto a aplicação estiver rodando.
* Comportamento: Uma única instância é compartilhada entre todos os usuários e todas as requisições
* Quando usar: Cache de dados, configurações globais, contadores globais*/

@ApplicationScoped
public class ApplicationBean {

    private String id;
    private int contador = 0;

    @PostConstruct
    public void init(){
        this.id = UUID.randomUUID().toString();
        System.out.println("ApplicationBean CRIADO: " + id);
    }

    public String getId() {
        return id;
    }

    public int incrementar(){
        return ++contador;
    }
}
