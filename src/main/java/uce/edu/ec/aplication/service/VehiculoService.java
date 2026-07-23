package uce.edu.ec.aplication.service;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.model.Vehiculo;
import uce.edu.ec.repository.service.VehiculoRepositoryImpl;

@ApplicationScoped
@Transactional
public class VehiculoService {

    @Inject
    private VehiculoRepositoryImpl vehiculoRepositoryImpl;

    public void guardarVehiculo(Vehiculo vehiculo) {
        this.vehiculoRepositoryImpl.persist(vehiculo);
    }

    public Vehiculo buscarVehiculoPorPlaca(String placa) {
        return this.vehiculoRepositoryImpl.findByPlaca(placa);
    }

    public void eliminar(Integer id) {
        this.vehiculoRepositoryImpl.deleteById(id);
    }

    public void actualizar(String placa, Vehiculo vehiculoNuevo) {

        Vehiculo vehiculo = this.vehiculoRepositoryImpl.findByPlaca(placa);

        if (vehiculo != null) {
            vehiculo.setPlaca(vehiculoNuevo.getPlaca());
            vehiculo.setMarca(vehiculoNuevo.getMarca());
            vehiculo.setModelo(vehiculoNuevo.getModelo());

            this.vehiculoRepositoryImpl.getEntityManager().merge(vehiculo);
        }

    }

}