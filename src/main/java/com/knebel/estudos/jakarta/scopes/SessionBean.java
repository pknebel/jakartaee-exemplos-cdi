package com.knebel.estudos.jakarta.scopes;

import jakarta.annotation.PostConstruct;
import jakarta.enterprise.context.SessionScoped;

import java.io.Serializable;
import java.util.UUID;

/*O que é: O bean é atrelado a seção do usuário (HttpSession)
* Comportamento: Vive enquanto o navegador do usuário estiver aberto. Diferentes usuários tem
* instrâncias diferentes.
* Requisito: Deve implementar Serializable
* Quando usar: Login de usuário, carrinho de compras, preferências do usuário*/

@SessionScoped
public class SessionBean implements Serializable {

    private static final long serialVersionUID = 1L;
    private String id;
    private String usuario;

    @PostConstruct
    public void init(){
        this.id = UUID.randomUUID().toString();
        System.out.println("SessionBean CRIADO para um novo usuário: " + id);
    }

    public String getId() {
        return id;
    }

    public void setUsuario(String usuario) {
        this.usuario = usuario;
    }

    public String getUsuario() {
        return usuario;
    }
}
