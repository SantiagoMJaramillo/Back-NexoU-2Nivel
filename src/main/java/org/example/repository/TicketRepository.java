
package org.example.repository;
import jakarta.persistence.EntityManager;
import org.example.model.TicketSoporte;
import org.example.repository.impl.GenericRepositoryImpl;
public class TicketRepository extends GenericRepositoryImpl<TicketSoporte, String> {
    public TicketRepository(EntityManager em) { super(em, TicketSoporte.class); }
}