package com.knebel.estudos.jakarta.scopes;

import jakarta.enterprise.context.Conversation;
import jakarta.enterprise.context.ConversationScoped;
import jakarta.inject.Inject;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

/*O que é: Um escopo controlado manualmente. É mais longo que Request e mais curto que Session.
* Comportamento: Você decide quando começa e quando termina, É muito utilizado em Wizards (passo1, passo2, finalizar)
* Detalhe: Em JAX-RS puro, é necessário passar o parametro cid (Conversation ID) na URL manualmente para manter
* o contexto.
* Requisito: Deve implementar Serializable*/

@ConversationScoped
public class ConversationBean implements Serializable {

    private static final long serialVersionUID = 1L;

    @Inject
    private Conversation conversation;

    private List<String> itens = new ArrayList<>();

    public void iniciarConversa(){
        if (conversation.isTransient()){
            conversation.begin();
            System.out.println("Conversa INICIADA. CID: " + conversation.getId());
        }
    }

    public void finalizarConversa(){
        if (!conversation.isTransient()){
            System.out.println("Conversa FINALIZADA. CID: " + conversation.getId());
            conversation.end();
        }
    }

    public void adicionarItem(String item){
        itens.add(item);
    }

    public List<String> getItens(){
        return itens;
    }

    public String getCid(){
        return conversation.getId();
    }
}
