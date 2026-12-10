/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.ws.resources;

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
import java.util.List;
import tg.enp.dad.boutique.Categorie;
import tg.enp.dad.boutique.service.CategorieService;

/**
 *
 * @author USER
 */
@Path("/Categorie")
public class CategorieResource {
    private CategorieService service = CategorieService.getInstance();
    
    @POST
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response ajouter(Categorie c) {
        this.service.ajouter(c);
        return Response.ok()
                .build();
    }
    
    @PUT
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public void modifier(Categorie c) {
        this.service.modifier(c);
    }
    
    @Path("/{id}")
    @DELETE
    public void supprimer(@PathParam("id") Integer id) {
        this.service.supprimer(id);
    }
    
    @Path("/{id}")
    @GET
    @Produces({MediaType.APPLICATION_JSON , MediaType.APPLICATION_XML})
    public Response trouver(@PathParam("id") Integer id) {
        Categorie c = this.service.trouver(id);
        if(c == null){
            return Response.status(Response.Status.NOT_FOUND)
                    .build();
        }
         return Response.ok()
                 .entity(c)
                 .type(MediaType.APPLICATION_JSON)
                 .build();
    }
    
    @Path("/lister")
    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public List<Categorie> lister() {
        return this.service.lister();
    }
    
    @Path("/compter")
    @GET
    public int compter() {
        return this.service.compter();
    }
}
