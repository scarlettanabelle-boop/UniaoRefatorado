/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.uniaomadeirasrefatorado.service;

import com.mycompany.uniaomadeirasrefatorado.model.Usuario;
import com.mycompany.uniaomadeirasrefatorado.repository.UsuarioRepository;
import com.mycompany.uniaomadeirasrefatorado.security.SenhaUtil;

public class LoginService {

    private final UsuarioRepository usuarioRepository;

    public LoginService() {
        this.usuarioRepository = new UsuarioRepository();
    }

    public Usuario autenticar(String username, String senha) {

        if (username == null || username.isBlank()
                || senha == null || senha.isBlank()) {
            return null;
        }

        Usuario usuario = usuarioRepository.buscarPorUsername(username);

        if (usuario == null) {
            return null;
        }

        boolean senhaValida = SenhaUtil.verificarSenha(
                senha,
                usuario.getSenha()
        );

        return senhaValida ? usuario : null;
    }
}
