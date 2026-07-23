package uce.edu.ec.repository.service;

import io.quarkus.hibernate.orm.panache.PanacheRepositoryBase;
import uce.edu.ec.model.Vehiculo;



public class VehiculoRepositoryImpl implements PanacheRepositoryBase<Vehiculo, Integer> {


     public Vehiculo findByPlaca(String placa) {
        return find("placa", placa).firstResult();
    }

    

}
