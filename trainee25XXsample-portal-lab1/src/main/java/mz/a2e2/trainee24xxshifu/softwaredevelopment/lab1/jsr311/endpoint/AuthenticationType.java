/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mz.a2e2.trainee24xxshifu.softwaredevelopment.lab1.jsr311.endpoint;

import javax.ws.rs.core.Response;

public interface AuthenticationType {
    /**
     * Este metodo realiza a autenticacao basica do usuario
     * @param username
     * @param password
     * @return 
     */
   public Response basicAuth(String username, String password);
}
