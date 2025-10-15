package mz.a2e2.trainee24xxshifu.softwaredevelopment.lab1.jsr311.endpoint;

import java.sql.SQLException;
import java.util.Base64;
import java.util.UUID;
import java.util.logging.Level;
import javax.ws.rs.GET;
import javax.ws.rs.Path;
import javax.ws.rs.PathParam;
import javax.ws.rs.Produces;
import javax.ws.rs.core.Cookie;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.NewCookie;
import javax.ws.rs.core.Response;
import javax.ws.rs.core.Response.Status;
import static mz.a2e2.trainee24xxshifu.softwaredevelopment.lab1.jsr311.endpoint.configuration.EndpointDispatcherConfiguration.HOSTNAME;
import mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.UserEntity;
import mz.mohitek.trainee24xxshifu.appdevelopment.lab0.entity.dao.UserDAOImpl;

@Path(AuthenticationEndpoint.RESOURCE_NAME)//para activar o web server
public class AuthenticationEndpoint implements AuthenticationType{
    
    public static final String RESOURCE_NAME = "/oauth";

    private UserDAOImpl userDAO;
    private java.util.logging.Logger logger = java.util.logging.Logger.getLogger(this.getClass().getName());
    

    public AuthenticationEndpoint() throws ClassNotFoundException, SQLException {
        this.userDAO = new UserDAOImpl();
        
        //adding resource info
        logger.log(Level.SEVERE, "moHitekframework v1.0.0 - Binding URL=[{0}] into Path=[{1}].",
                new Object[]{HOSTNAME, RESOURCE_NAME});
    }
    @Produces(MediaType.APPLICATION_JSON)
    @GET
    @Path("/basicAuth/{username}/{password}")
    public Response basicAuth(@PathParam("username") final String username,
                              @PathParam("password") final String password) {
        
        
        UserEntity user = null;
        //Buscar o objecto apartir do username 
        try {
            // Tenta buscar o usuário pelo account
            user = userDAO.readUserEntity(username);

            if (user != null && password.equals(user.getCredential())) {
                // Valida credencial
          
                final NewCookie newCK = new NewCookie(new Cookie("session_id", UUID.randomUUID().toString()), 
                        null, 
                        10, 
                        null,
                        false, false);
                     
                 return Response.ok("Access Granted to user: ".concat(user.getName()))
                                   .header("Authorization", "Basic")
                                   .header("Content-Type", MediaType.TEXT_PLAIN)
                                   .cookie(newCK)
                                   .build(); 
            }

        } catch (ClassNotFoundException | SQLException | NullPointerException  e) {
            return Response.status(Status.FORBIDDEN)
                           .build();
        }
        
        return Response.status(Status.UNAUTHORIZED)
                   .entity("Access Denied: invalid username or password.")
                   .build();
    }
}