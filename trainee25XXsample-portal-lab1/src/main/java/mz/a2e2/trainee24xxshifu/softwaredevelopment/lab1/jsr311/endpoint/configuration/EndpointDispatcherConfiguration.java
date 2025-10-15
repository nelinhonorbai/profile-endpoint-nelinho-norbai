package mz.a2e2.trainee24xxshifu.softwaredevelopment.lab1.jsr311.endpoint.configuration;

import java.util.HashSet;
import java.util.Set;
import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;
import mz.a2e2.trainee24xxshifu.softwaredevelopment.lab1.jsr311.endpoint.AuthenticationEndpoint;
import mz.a2e2.trainee24xxshifu.softwaredevelopment.lab1.jsr311.endpoint.UserAuthenticationEndPoint;

@ApplicationPath(EndpointDispatcherConfiguration.ROOT_PATH) // prefixo da API
public class EndpointDispatcherConfiguration extends javax.ws.rs.core.Application {
    
    public static final String ROOT_PATH = "/api";
    public static final String HOSTNAME = "http://localhost:8080";
    
    
    private Set<Class<?>> endpoints = new HashSet<>();

    @Override
    public Set<Class<?>> getClasses() {
        
        // Adicione aqui todos os seus endpoints
        endpoints.add(AuthenticationEndpoint.class);
        endpoints.add(UserAuthenticationEndPoint.class);
        
        return this.endpoints;
        
    }
}
