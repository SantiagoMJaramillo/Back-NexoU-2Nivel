
package org.example.repository;
import jakarta.persistence.EntityManager;
import org.example.model.EquipoTecnologico;
import org.example.repository.impl.GenericRepositoryImpl;
public class EquipoRepository extends GenericRepositoryImpl<EquipoTecnologico, String> {
    public EquipoRepository(EntityManager em) { super(em, EquipoTecnologico.class); }
}