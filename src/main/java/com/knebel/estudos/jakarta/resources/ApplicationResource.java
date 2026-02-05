package com.knebel.estudos.jakarta.resources;

import com.knebel.estudos.jakarta.scopes.ApplicationBean;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/application")
public class ApplicationResource {

    @Inject
    private ApplicationBean appBean;

    //(/api/application)
    @GET
    public String testar(){
        return "App ID: " + appBean.getId() + " | Contador Global: " + appBean.incrementar();
    }
}
