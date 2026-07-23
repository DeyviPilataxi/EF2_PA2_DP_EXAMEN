package uce.edu.ec.aplication.service;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import uce.edu.ec.model.Ciudadano;
import uce.edu.ec.repository.service.CiudadanoRepositoryImpl;

@ApplicationScoped
@Transactional
public class CiudadanoService {

    @Inject
    private CiudadanoRepositoryImpl ciudadanoRepository;

    public Uni<String> procesarArchivo(String rutaArchivo) {

        Path path = Paths.get(rutaArchivo);

        try {

            List<String> lineas = Files.readAllLines(path);

            return Uni.createFrom().item(() -> {

                lineas.parallelStream().forEach(linea -> {

                    String[] datos = linea.split(",");

                    Ciudadano ciudadano = new Ciudadano();

                    ciudadano.setCedula(datos[0]);
                    ciudadano.setNombre(datos[1]);
                    ciudadano.setApellido(datos[2]);
                    ciudadano.setGenero(datos[3]);

                    ciudadanoRepository.persist(ciudadano);

                });

                return "Archivo procesado correctamente";

            });

        } catch (IOException e) {

            return Uni.createFrom()
                    .failure(e);

        }

    }

}
