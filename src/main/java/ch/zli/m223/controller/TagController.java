package ch.zli.m223.controller;

import ch.zli.m223.model.Tag;
import ch.zli.m223.service.TagService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

/**
 * Controller für die Verwaltung von Tags.
 * Endpunkte: abfragen, erstellen, bearbeiten, löschen
 */
@Path("/tags")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class TagController {

    @Inject
    TagService tagService;

    /**
     * Alle Tags abfragen.
     * GET /tags
     */
    @GET
    public List<Tag> getAllTags() {
        return tagService.findAll();
    }

    /**
     * Einen Tag nach ID abfragen.
     * GET /tags/{id}
     */
    @GET
    @Path("/{id}")
    public Response getTag(@PathParam("id") Long id) {
        Tag tag = tagService.findById(id);
        if (tag == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(tag).build();
    }

    /**
     * Neuen Tag erstellen.
     * POST /tags
     * Body: { "title": "Tag Name" }
     */
    @POST
    public Response createTag(Tag tag) {
        Tag created = tagService.createTag(tag);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    /**
     * Tag bearbeiten.
     * PUT /tags/{id}
     * Body: { "title": "Neuer Name" }
     */
    @PUT
    @Path("/{id}")
    public Response updateTag(@PathParam("id") Long id, Tag tag) {
        Tag updated = tagService.updateTag(id, tag);
        if (updated == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(updated).build();
    }

    /**
     * Tag löschen.
     * DELETE /tags/{id}
     */
    @DELETE
    @Path("/{id}")
    public Response deleteTag(@PathParam("id") Long id) {
        boolean deleted = tagService.deleteTag(id);
        if (!deleted) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build();
    }
}

