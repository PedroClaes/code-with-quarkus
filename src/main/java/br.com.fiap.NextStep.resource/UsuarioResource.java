package br.com.fiap.NextStep.resource;

import java.util.List;
import br.com.fiap.NextStep.dao.UsuarioDAO;
import br.com.fiap.NextStep.model.Usuario;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import jakarta.ws.rs.core.Response.Status;


@Path("/usuarios")
public class UsuarioResource {


    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response cadastrar(Usuario usuario) {
        new UsuarioDAO().insert(usuario);

        return Response.status(Status.CREATED).build();
    }


    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response listarTodos() {
        List<Usuario> listaUsuarios = new UsuarioDAO().findAll();

        return Response.ok(listaUsuarios).build();
    }


    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response buscarPorId(@PathParam("id") int id) {
        Usuario usuario = new UsuarioDAO().findById(id);

        if (usuario != null) {

            return Response.ok(usuario).build();
        } else {

            return Response.status(Status.NOT_FOUND).build();
        }
    }


    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response atualizar(@PathParam("id") int id, Usuario usuario) {

        usuario.setIdUsuario(id);
        new UsuarioDAO().update(usuario);

        return Response.ok().build();
    }


    @DELETE
    @Path("/{id}")
    public Response deletar(@PathParam("id") int id) {
        new UsuarioDAO().delete(id);

        return Response.status(Status.NO_CONTENT).build();
    }
}