package uce.edu.ec.web.resource;

import jakarta.ws.rs.Path;

@Path("/archivo")
public class RutaArchivo {

    private String rutaArchivo;

    public String getRutaArchivo() {
        return rutaArchivo;
    }

    public void setRutaArchivo(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }



}
