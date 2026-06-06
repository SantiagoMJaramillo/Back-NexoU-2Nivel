
package org.example.repository;
import jakarta.persistence.EntityManager;
import org.example.model.Libro;
import org.example.repository.impl.GenericRepositoryImpl;
public class LibroRepository extends GenericRepositoryImpl<Libro, String> {
    public LibroRepository(EntityManager em) { super(em, Libro.class); }
}