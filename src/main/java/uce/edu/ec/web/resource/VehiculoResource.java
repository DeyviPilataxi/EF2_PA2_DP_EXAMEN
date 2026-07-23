package uce.edu.ec.web.resource;


import jakarta.inject.Inject;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import uce.edu.ec.aplication.service.VehiculoService;
import uce.edu.ec.model.Vehiculo;

@Path("/vehiculo")
public class VehiculoResource {

    @Inject
    private VehiculoService vehiculoService;

    @POST
    @Path("/guardar")
    public void guardarVehiculo(Vehiculo vehiculo) {
        this.vehiculoService.guardarVehiculo(vehiculo);
    }

    @GET
    @Path("/buscar/{placa}")
    public Vehiculo buscarVehiculo(@PathParam("placa") String placa) {
        return this.vehiculoService.buscarVehiculoPorPlaca(placa);
    }

    @PUT
    @Path("/actualizar/{placa}")
    public void actualizar(@PathParam("placa") String placa,
            Vehiculo vehiculo) {

        this.vehiculoService.actualizar(placa, vehiculo);

    }

    @DELETE
    @Path("/eliminar/{id}")
    public void eliminar(@PathParam("id") Integer id) {

        this.vehiculoService.eliminar(id);

    }

}