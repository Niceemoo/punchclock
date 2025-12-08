package ch.zli.m223.controller;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.util.HashMap;
import java.util.Map;

@Path("/auth")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class AuthController {

    /**
     * Registriert einen neuen Benutzer.
     * POST /auth/register
     * Benötigte Daten: email, password, firstName, lastName
     */
    @POST
    @Path("/register")
    public Response register(Map<String, String> userData) {
        // Statische Beispielantwort
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Benutzer erfolgreich registriert");
        response.put("userId", 1L);
        response.put("email", userData.get("email"));
        response.put("firstName", userData.get("firstName"));
        response.put("lastName", userData.get("lastName"));
        
        return Response.status(Response.Status.CREATED).entity(response).build();
    }

    /**
     * Meldet einen Benutzer an.
     * POST /auth/login
     * Benötigte Daten: email, password
     */
    @POST
    @Path("/login")
    public Response login(Map<String, String> credentials) {
        // Statische Beispielantwort
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Login erfolgreich");
        response.put("token", "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.example-token");
        response.put("userId", 1L);
        response.put("email", credentials.get("email"));
        
        return Response.ok(response).build();
    }

    /**
     * Meldet den aktuellen Benutzer ab.
     * POST /auth/logout
     */
    @POST
    @Path("/logout")
    public Response logout() {
        // Statische Beispielantwort
        Map<String, String> response = new HashMap<>();
        response.put("message", "Logout erfolgreich");
        
        return Response.ok(response).build();
    }

    /**
     * Erneuert das Authentifizierungs-Token.
     * POST /auth/refresh
     */
    @POST
    @Path("/refresh")
    public Response refreshToken(Map<String, String> tokenData) {
        // Statische Beispielantwort
        Map<String, Object> response = new HashMap<>();
        response.put("message", "Token erfolgreich erneuert");
        response.put("newToken", "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.new-example-token");
        
        return Response.ok(response).build();
    }
}

