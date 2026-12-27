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
import tg.enp.dad.boutique.ProduitAchete;
import tg.enp.dad.boutique.service.ProduitAcheterService;

/**
 *
 * @author USER
 */
@Path("/produitAcheter")
public class ProduitAcheterResource {
    
    private ProduitAcheterService service = ProduitAcheterService.getInstance();
    
    @Path("/creer")
    @POST
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response creerProduitAcheter(@PathParam("idProduit") long idProduit, @PathParam("idAchat") long idAchat, @PathParam("remise") double remise){
        this.service.creerProduitAchete(idProduit, idAchat, remise);
        return Response
                .ok()
                .build();
    }
    
    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    public Response ajouter(ProduitAchete produitAchete){
        this.service.ajouter(produitAchete);
        return Response
                .status(Response.Status.CREATED)
                .build();
    }
    
    @Path("/{idProduit}/{idAchat}")
    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response trouver(@PathParam("idProduit") long idProduit, @PathParam("idAchat") long idAchat){
        ProduitAchete produitAchete = this.service.trouver(idProduit, idAchat);
        if(produitAchete == null){
            return Response
                    .status(Response.Status.NOT_FOUND)
                    .build();
        }else{
            return Response
                .ok(produitAchete)
                .build();
        }
        
    }
    
    @PUT
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public void modifier(ProduitAchete produitAchete){
        this.service.modifier(produitAchete);
    }
    
    @Path("/{idProduit}/{idAchat}")
    @DELETE
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public void supprimer(@PathParam("idProduit") long idProduit, @PathParam("idAchat") long idAchat){
        this.service.supprimer(idProduit, idAchat);
    }
    
    @Path("/lister")
    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public List<ProduitAchete> lister(){
        return this.service.lister();
    }
}
