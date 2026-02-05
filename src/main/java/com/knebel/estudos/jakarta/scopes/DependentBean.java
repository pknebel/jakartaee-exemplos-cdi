package com.knebel.estudos.jakarta.scopes;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.enterprise.context.Dependent;

import java.util.UUID;

/*O que é:É o escopo padrão se nenhum for definido.
* Comportamnto: O bean nasce e morre junto com o objeto que o chamou. Caso injetar esse bean em 3 lugares
* diferentes na mesma requisição, serão criadas 3 instâncias diferentes.
* Quando usar: Para utilitários leves, DTOs ou classes que não guardam estado compartilhado*/

@Dependent
public class DependentBean {

    private String id;

    @PostConstruct
    public void init(){
        this.id = UUID.randomUUID().toString();
        System.out.println("DependentBean CRIADO: " + id);
    }

    public String getId() {
        return id;
    }

    @PreDestroy
    public void destroy(){
        System.out.println("DependentBean DESTRUÍDO: " + id);
    }
}
