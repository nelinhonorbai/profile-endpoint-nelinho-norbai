/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package mz.a2e2.trainee24xxshifu.softwaredevelopment.lab1.jsr311.endpoint;

import java.sql.SQLException;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;
import mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.UserEntity;
import mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.dao.UserDAO;
import mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.dao.UserDAOImpl;

@Path(UserAuthenticationEndPoint.RESOURCE_NAME)

public class UserAuthenticationEndPoint {

    public final static String RESOURCE_NAME = "/user";

    private final UserDAO userDAO;
    private java.util.logging.Logger logger = java.util.logging.Logger.getLogger(this.getClass().getName());

    public UserAuthenticationEndPoint() throws ClassNotFoundException, SQLException {
        this.userDAO = new UserDAOImpl();
    }

    @Path("/findUser/{username}")
    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response readUser(@PathParam("username") final String username) {
        UserEntity userEntity = null;

        try {
            userEntity = this.userDAO.readUserEntity(username);

            if (userEntity != null) {
                String token64 = username.concat("+").concat(userEntity.getCredential());

                // Retorna o usuário encontrado com sucesso
                return Response.ok(userEntity)
                        .header("Token", token64)
                        .build();
            } else {
                // Retorna 404 se o usuário não for encontrado
                return Response.status(Response.Status.NOT_FOUND)
                        .entity("User not found")
                        .build();
            }

        } catch (SQLException | ClassNotFoundException ex) {
            Logger.getLogger(UserAuthenticationEndPoint.class.getName()).log(Level.SEVERE, null, ex);
            // Retorna 500 (erro interno) caso algo dê errado
            return Response.status(Response.Status.INTERNAL_SERVER_ERROR)
                    .entity("Internal Server Error: " + ex.getMessage())
                    .build();
        }
    }

}
