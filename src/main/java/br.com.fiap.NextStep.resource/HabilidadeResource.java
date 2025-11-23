package br.com.fiap.NextStep.resource;

import java.util.List;
import br.com.fiap.NextStep.dao.HabilidadeDAO;
import br.com.fiap.NextStep.model.Habilidade;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;


@Path("/habilidades")
public class HabilidadeResource {


    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public Response listarTodas() {
        List<Habilidade> listaHabilidades = new HabilidadeDAO().findAll();

        return Response.ok(listaHabilidades).build();
    }
}