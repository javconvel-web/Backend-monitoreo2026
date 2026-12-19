
package com.empresa.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.empresa.entity.Autor;
import com.empresa.repository.AutorRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AutorServiceImpl implements AutorService {

    private final AutorRepository autorRepository;

    @Override
    public List<Autor> listarTodos() {
        return autorRepository.findAll();
    }

    @Override
    public Optional<Autor> obtenerPorId(Integer id) {
        return autorRepository.findById(id);
    }

    @Override
    public Autor insertaAutor(Autor obj) {
        return autorRepository.save(obj);
    }

    @Override
    public Autor actualizar(Integer id, Autor obj) {
        return autorRepository.findById(id).map(a -> {
            a.setNombres(obj.getNombres());
            a.setApellidos(obj.getApellidos());
            a.setFechaNacimiento(obj.getFechaNacimiento());
            a.setTelefono(obj.getTelefono());
            a.setEstado(obj.getEstado());
            a.setPais(obj.getPais());
            a.setGrado(obj.getGrado());
            a.setFechaActualizacion(java.time.LocalDateTime.now());

            return autorRepository.save(a);
        }).orElseThrow(() -> new RuntimeException("Autor no encontrado con ID: " + id));
    }

    @Override
    public boolean eliminar(Integer id) {
        if (autorRepository.existsById(id)) {
            autorRepository.deleteById(id);
            return true;
        }
        return false;
    }

    @Override
    public List<Autor> consultaDinamica(
            String nombres,
            String apellidos,
            int idPais,
            int idGrado,
            int estado) {

        return autorRepository.consultaDinamica(
                nombres, apellidos, idPais, idGrado, estado);
    }
}
