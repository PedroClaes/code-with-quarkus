package br.com.fiap.NextStep.resource;

import java.util.List;
import br.com.fiap.NextStep.dao.CursoDAO;
import br.com.fiap.NextStep.model.Curso;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

@Path("/cursos")
public class CursoResource {


    private CursoDAO dao = new CursoDAO();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response listarTodos() {
        List<Curso> listaCursos = dao.findAll();
        return Response.ok(listaCursos).build();
    }


    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response buscarPorId(@PathParam("id") int id) {
        Curso curso = dao.findById(id);
        if (curso == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(curso).build();
    }

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response cadastrar(Curso curso) {
        dao.gravar(curso);

        return Response.status(Response.Status.CREATED).entity(curso).build();
    }


    @DELETE
    @Path("/{id}")
    public Response deletar(@PathParam("id") int id) {
        dao.delete(id);
        return Response.noContent().build();
    }

    @PUT
    @Path("/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    public Response atualizar(@PathParam("id") int id, Curso curso) {
        curso.setIdCurso(id);
        dao.update(curso);
        return Response.ok(curso).build();
    }
}