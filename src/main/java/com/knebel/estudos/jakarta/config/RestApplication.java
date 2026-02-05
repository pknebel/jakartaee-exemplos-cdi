package com.knebel.estudos.jakarta.config;

import jakarta.ws.rs.ApplicationPath;
import jakarta.ws.rs.core.Application;

@ApplicationPath("/api")
public class RestApplication extends Application {
    // Apenas ativa o JAX-RS na url /api
}
