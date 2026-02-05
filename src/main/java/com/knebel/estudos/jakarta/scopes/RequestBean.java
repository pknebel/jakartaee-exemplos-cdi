package com.knebel.estudos.jakarta.scopes;

import jakarta.annotation.PostConstruct;
import jakarta.annotation.PreDestroy;
import jakarta.enterprise.context.RequestScoped;

import java.util.UUID;

/*O que é: O bean vive apenas durante uma única requisição HTTP.
* Comportamento: O container cria o bean quando a requisição chega e o destroy
* quando a resposta é enviada. Se injetado varias vezes na mesma requisição é utilizada a mesma instância.
* Quando usar: Para lógica de negócio tipica de uma chamada web, processamento de formulários.
* */

@RequestScoped
public class RequestBean {

    private String id;

    @PostConstruct
    public void init(){
        this.id = UUID.randomUUID().toString();
        System.out.println("RequestBean CRIADO: " + id);
    }

    public String getId(){
        return id;
    }

    @PreDestroy
    public void destroy(){
        System.out.println("RequestBean DESTRUIDO: " + id);
    }
}
