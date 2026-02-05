package com.knebel.estudos.jakarta.resources;

import com.knebel.estudos.jakarta.scopes.SessionBean;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;

@Path("/session")
public class SessionResource {

    @Inject
    private SessionBean sessionBean;

    //(/api/session?nome=Pedro) ou somente (/api/session)
    @GET
    public String testar(@QueryParam("nome") String nome){
        if (nome != null){
            sessionBean.setUsuario(nome);
        }
        return "ID da Seção: " + sessionBean.getId() + " | Usuário salvo: " + sessionBean.getUsuario();
    }
}
