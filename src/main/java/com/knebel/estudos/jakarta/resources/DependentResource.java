package com.knebel.estudos.jakarta.resources;

import com.knebel.estudos.jakarta.scopes.DependentBean;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/dependent")
public class DependentResource {

    @Inject
    private DependentBean bean1;

    @Inject
    private DependentBean bean2;

    //(/api/dependent)
    @GET
    public String testar(){
        return "Bean 1 ID: " + bean1.getId() + "\n" +
                "Bean 2 ID: " + bean2.getId();
    }
}
