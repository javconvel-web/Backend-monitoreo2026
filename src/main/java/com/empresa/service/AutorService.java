
package com.empresa.service;

import java.util.List;
import java.util.Optional;

import com.empresa.entity.Autor;

public interface AutorService {

    List<Autor> listarTodos();

    Optional<Autor> obtenerPorId(Integer id);

    Autor insertaAutor(Autor obj);

    Autor actualizar(Integer id, Autor obj);

    boolean eliminar(Integer id);

    List<Autor> consultaDinamica(
            String nombres,
            String apellidos,
            int idPais,
            int idGrado,
            int estado);
}
