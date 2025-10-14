// --- Autor : Alexander Morales ---
package com.alexander_morales.solare_company_sas.controllers;

import com.alexander_morales.solare_company_sas.UsuarioRepository;
import com.alexander_morales.solare_company_sas.Usuarios;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UsuarioController {

    private final UsuarioRepository usuarioRepository;

    public UsuarioController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    @GetMapping("/usuarios")
    public List<String> obtenerUsuarios() {
        return usuarioRepository.findAll().stream()
                .map(Usuarios::getNombre)
                .toList();
    }
}

// --- Autor : Alexander Morales ---