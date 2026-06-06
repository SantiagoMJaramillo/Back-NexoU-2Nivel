
package org.example.repository;
import jakarta.persistence.EntityManager;
import org.example.model.Devolucion;
import org.example.repository.impl.GenericRepositoryImpl;
public class DevolucionRepository extends GenericRepositoryImpl<Devolucion, String> {
    public DevolucionRepository(EntityManager em) { super(em, Devolucion.class); }
}