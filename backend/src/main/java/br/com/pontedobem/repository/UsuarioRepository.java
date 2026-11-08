package br.com.pontedobem.repository;

import java.util.Optional;

import br.com.pontedobem.entity.Usuario;
import br.com.pontedobem.enums.PerfilUsuario;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    boolean existsByPerfil(PerfilUsuario perfil);

    boolean existsByEmail(String email);

    Optional<Usuario> findByEmail(String email);
}
