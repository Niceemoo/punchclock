package ch.zli.m223.controller;

import ch.zli.m223.model.Project;
import ch.zli.m223.service.ProjectService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/projects")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class ProjectController {

    @Inject
    ProjectService projectService;

    /**
     * Ruft alle Projekte ab.
     * GET /projects
     */
    @GET
    public List<Project> getAllProjects() {
        return projectService.findAll();
    }

    /**
     * Ruft ein bestimmtes Projekt ab.
     * GET /projects/{id}
     */
    @GET
    @Path("/{id}")
    public Response getProject(@PathParam("id") Long id) {
        Project project = projectService.findById(id);
        if (project == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(project).build();
    }

    /**
     * Erstellt ein neues Projekt.
     * POST /projects
     */
    @POST
    public Response createProject(Project project) {
        Project created = projectService.createProject(project);
        return Response.status(Response.Status.CREATED).entity(created).build();
    }

    /**
     * Aktualisiert ein bestehendes Projekt.
     * PUT /projects/{id}
     */
    @PUT
    @Path("/{id}")
    public Response updateProject(@PathParam("id") Long id, Project project) {
        Project updated = projectService.updateProject(id, project);
        if (updated == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(updated).build();
    }

    /**
     * Löscht ein Projekt.
     * DELETE /projects/{id}
     */
    @DELETE
    @Path("/{id}")
    public Response deleteProject(@PathParam("id") Long id) {
        boolean deleted = projectService.deleteProject(id);
        if (!deleted) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build();
    }
}

