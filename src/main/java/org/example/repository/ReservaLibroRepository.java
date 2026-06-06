// ReservaLibroRepository.java
package org.example.repository;
import jakarta.persistence.EntityManager;
import org.example.model.ReservaLibro;
import org.example.repository.impl.GenericRepositoryImpl;
public class ReservaLibroRepository extends GenericRepositoryImpl<ReservaLibro, String> {
    public ReservaLibroRepository(EntityManager em) { super(em, ReservaLibro.class); }
}