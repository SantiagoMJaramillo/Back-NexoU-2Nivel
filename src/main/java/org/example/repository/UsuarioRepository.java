
package org.example.repository;
import jakarta.persistence.EntityManager;
import org.example.model.Usuario;
import org.example.repository.impl.GenericRepositoryImpl;
public class UsuarioRepository extends GenericRepositoryImpl<Usuario, String> {
    public UsuarioRepository(EntityManager em) { super(em, Usuario.class); }
}