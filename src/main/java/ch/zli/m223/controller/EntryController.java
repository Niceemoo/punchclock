package ch.zli.m223.controller;

import ch.zli.m223.model.Entry;
import ch.zli.m223.service.EntryService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.List;

@Path("/entries")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class EntryController {

    @Inject
    EntryService entryService;

    @GET
    public List<Entry> getAllEntries() {
        return entryService.findAll();
    }

    @GET
    @Path("/{id}")
    public Response getEntry(@PathParam("id") Long id) {
        Entry entry = entryService.findById(id);
        if (entry == null) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.ok(entry).build();
    }

    @POST
    public Response createEntry(Entry entry) {
        try {
            Entry created = entryService.createEntry(entry);
            return Response.status(Response.Status.CREATED).entity(created).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(e.getMessage()).build();
        }
    }

    /**
     * Löscht einen Zeiteintrag anhand seiner ID.
     * 
     * @param id Die ID des zu löschenden Eintrags
     * @return HTTP 204 No Content bei Erfolg, HTTP 404 Not Found wenn nicht gefunden
     */
    @DELETE
    @Path("/{id}")
    public Response deleteEntry(@PathParam("id") Long id) {
        boolean deleted = entryService.deleteEntry(id);
        if (!deleted) {
            return Response.status(Response.Status.NOT_FOUND).build();
        }
        return Response.noContent().build();
    }

    /**
     * Aktualisiert einen bestehenden Zeiteintrag.
     * 
     * @param id Die ID des zu aktualisierenden Eintrags
     * @param entry Die neuen Daten für den Eintrag
     * @return HTTP 200 OK mit dem aktualisierten Eintrag, HTTP 404 wenn nicht gefunden
     */
    @PUT
    @Path("/{id}")
    public Response updateEntry(@PathParam("id") Long id, Entry entry) {
        try {
            Entry updated = entryService.updateEntry(id, entry);
            if (updated == null) {
                return Response.status(Response.Status.NOT_FOUND).build();
            }
            return Response.ok(updated).build();
        } catch (IllegalArgumentException e) {
            return Response.status(Response.Status.BAD_REQUEST).entity(e.getMessage()).build();
        }
    }
}

