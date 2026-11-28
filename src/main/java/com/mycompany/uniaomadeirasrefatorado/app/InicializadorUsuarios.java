/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.uniaomadeirasrefatorado.app;

import com.mycompany.uniaomadeirasrefatorado.model.Usuario;
import com.mycompany.uniaomadeirasrefatorado.repository.UsuarioRepository;
import com.mycompany.uniaomadeirasrefatorado.security.SenhaUtil;

public class InicializadorUsuarios {

    public static void inicializar() {

        UsuarioRepository repository = new UsuarioRepository();

        if (repository.buscarPorUsername("admin") == null) {

            Usuario admin = new Usuario(
                    "admin",
                    SenhaUtil.gerarHash("123"),
                    "ADMIN"
            );

            repository.salvar(admin);
        }

        if (repository.buscarPorUsername("operador") == null) {

            Usuario operador = new Usuario(
                    "operador",
                    SenhaUtil.gerarHash("123"),
                    "OPERADOR"
            );

            repository.salvar(operador);
        }
    }
}