/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.uniaomadeirasrefatorado.service;

import com.mycompany.uniaomadeirasrefatorado.model.Usuario;
import com.mycompany.uniaomadeirasrefatorado.repository.UsuarioRepository;
import com.mycompany.uniaomadeirasrefatorado.security.SenhaUtil;
import java.util.List;

public class UsuarioService {

    private final UsuarioRepository usuarioRepository;

    public UsuarioService() {
        this.usuarioRepository = new UsuarioRepository();
    }

    public void cadastrar(Usuario usuario, Usuario administrador) {

        validarAdministrador(administrador);

        if (usuario == null
                || usuario.getUsername() == null
                || usuario.getUsername().isBlank()
                || usuario.getSenha() == null
                || usuario.getSenha().isBlank()
                || usuario.getTipo() == null
                || (!"ADMIN".equals(usuario.getTipo())
                && !"OPERADOR".equals(usuario.getTipo()))) {
            throw new IllegalArgumentException(
                    "Dados do usuário inválidos."
            );
        }

        if (usuarioRepository.buscarPorUsername(usuario.getUsername()) != null) {
            throw new IllegalArgumentException(
                    "Este nome de usuário já está cadastrado."
            );
        }

        usuario.setSenha(SenhaUtil.gerarHash(usuario.getSenha()));

        usuarioRepository.salvar(usuario);
    }

    public List<Usuario> listar(Usuario administrador) {

        validarAdministrador(administrador);

        return usuarioRepository.listar();
    }

    private void validarAdministrador(Usuario administrador) {

        if (administrador == null
                || !"ADMIN".equals(administrador.getTipo())) {
            throw new IllegalArgumentException(
                    "Somente administradores podem realizar esta operação."
            );
        }
    }
}
