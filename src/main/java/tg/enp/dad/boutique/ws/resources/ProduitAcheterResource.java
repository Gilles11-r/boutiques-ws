/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package tg.enp.dad.boutique.ws.resources;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import tg.enp.dad.boutique.ProduitAchete;
import tg.enp.dad.boutique.service.ProduitAcheterService;

/**
 *
 * @author USER
 */
@Path("/produitAcheter")
public class ProduitAcheterResource {
    
    private ProduitAcheterService service = ProduitAcheterService.getInstance();
    
    @POST
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response creerProduitAcheter(@PathParam("idProduit") long idProduit, @PathParam("idAchat") long idAchat, @PathParam("remise") double remise){
        this.service.creerProduitAchete(idProduit, idAchat, remise);
        return Response
                .ok()
                .build();
    }
    
    @POST
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response ajouter(ProduitAchete produitAchete){
        this.service.ajouter(produitAchete);
        return Response
                .ok()
                .build();
    }
    
    @Path("/idProduit")
    @GET
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Response trouver(@PathParam("idProduit") long idProduit){
        ProduitAchete produitAchete = this.service.trouver(idProduit, idProduit);
    }
}
