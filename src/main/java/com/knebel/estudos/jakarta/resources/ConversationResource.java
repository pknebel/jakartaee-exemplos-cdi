package com.knebel.estudos.jakarta.resources;

import com.knebel.estudos.jakarta.scopes.ConversationBean;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;

@Path("/conversation")
public class ConversationResource {

    @Inject
    private ConversationBean conversationBean;

    //(/api/conversation/start)
    @GET
    @Path("/start")
    public String start(){
        conversationBean.iniciarConversa();
        return "Conversa iniciada! CID = " + conversationBean.getCid() + ". Use este CID nos próximos passos.";
    }

    //(/api/conversation/add?cid=X&item=Y)
    @GET
    @Path("/add")
    public String add(@QueryParam("item") String item){
        conversationBean.adicionarItem(item);
        return "Item '" + item + "' adicionado. Itens atuais" + conversationBean.getItens();
    }

    //(/api/conversation/end?cid=X)
    @GET
    @Path("/end")
    public String end(){
        String idFinal =  conversationBean.getCid();
        conversationBean.finalizarConversa();
        return "Conversa " + idFinal + " finalizada; Os dados serão perdidos na próxima chamada.";
    }
}
