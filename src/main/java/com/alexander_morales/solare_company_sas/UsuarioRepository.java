// --- Autor : Alexander Morales ---

package com.alexander_morales.solare_company_sas;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface UsuarioRepository extends JpaRepository<Usuarios ,Long> {
    List<String> findNombreBy();
}


// --- Autor : Alexander Morales ---
