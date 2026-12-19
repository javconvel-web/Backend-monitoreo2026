
package com.empresa.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.empresa.entity.Autor;

public interface AutorRepository extends JpaRepository<Autor, Integer> {

    @Query("SELECT a FROM Autor a WHERE " +
            "LOWER(a.nombres) LIKE :nombres AND " +
            "LOWER(a.apellidos) LIKE :apellidos AND " +
            "(:idPais = -1 OR a.pais.idPais = :idPais) AND " +
            "(:idGrado = -1 OR a.grado.idDataCatalogo = :idGrado) AND " +
            "(:estado = -1 OR a.estado = :estado) " +
            "ORDER BY a.idAutor ASC")
    List<Autor> consultaDinamica(
            @Param("nombres") String nombres,
            @Param("apellidos") String apellidos,
            @Param("idPais") int idPais,
            @Param("idGrado") int idGrado,
            @Param("estado") int estado);
}
