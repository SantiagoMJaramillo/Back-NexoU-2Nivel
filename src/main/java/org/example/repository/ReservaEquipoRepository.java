
package org.example.repository;
import jakarta.persistence.EntityManager;
import org.example.model.ReservaEquipo;
import org.example.repository.impl.GenericRepositoryImpl;
public class ReservaEquipoRepository extends GenericRepositoryImpl<ReservaEquipo, String> {
    public ReservaEquipoRepository(EntityManager em) { super(em, ReservaEquipo.class); }
}