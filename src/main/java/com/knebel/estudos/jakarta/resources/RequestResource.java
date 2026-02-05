package com.knebel.estudos.jakarta.resources;

import com.knebel.estudos.jakarta.scopes.RequestBean;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/request")
public class RequestResource {

    @Inject
    private RequestBean bean1;

    @Inject
    private RequestBean bean2;

    //(/api/request)
    @GET
    public String testar(){
        return "Bean 1 ID: " + bean1.getId() + "\n" +
                "Bean 2 ID: " + bean2.getId();
    }
}
