package ch.zli.m223.controller;

import ch.zli.m223.model.Category;
import ch.zli.m223.service.CategoryService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

/**
 * Controller für die Verwaltung von Kategorien.
 * Endpunkte: abfragen, erstellen, bearbeiten, löschen
 */
@Path("/categories")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CategoryController {

    @Inject
    CategoryService categoryService;

    /**
     * Alle Kategorien abfragen.
     * GET /categories
     */
    @GET
    public List<Category> getAllCategories() {
        return categoryService.findAll();
    }

    /**
     * Eine Kategorie nach ID abfragen.
     * GET /categories/{id}
     */
    @GET
    @Path("/{id}")
    public Response getCategory(@PathParam("id") Long id) {
        Category category = categoryService.findById(id);
        if (category == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(category).build();
    }

    /**
     * Neue Kategorie erstellen.
     * POST /categories
     * Body: { "title": "Kategorie Name" }
     */
    @POST
    public Response createCategory(Category category) {
        Category created = categoryService.createCategory(category);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    /**
     * Kategorie bearbeiten.
     * PUT /categories/{id}
     * Body: { "title": "Neuer Name" }
     */
    @PUT
    @Path("/{id}")
    public Response updateCategory(@PathParam("id") Long id, Category category) {
        Category updated = categoryService.updateCategory(id, category);
        if (updated == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(updated).build();
    }

    /**
     * Kategorie löschen.
     * DELETE /categories/{id}
     */
    @DELETE
    @Path("/{id}")
    public Response deleteCategory(@PathParam("id") Long id) {
        boolean deleted = categoryService.deleteCategory(id);
        if (!deleted) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build();
    }
}

