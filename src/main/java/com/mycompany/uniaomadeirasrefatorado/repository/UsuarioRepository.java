/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.uniaomadeirasrefatorado.repository;

import com.mycompany.uniaomadeirasrefatorado.config.JPAUtil;
import com.mycompany.uniaomadeirasrefatorado.model.Usuario;
import jakarta.persistence.EntityManager;
import java.util.List;

public class UsuarioRepository {

    public void salvar(Usuario usuario) {

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            em.getTransaction().begin();

            em.persist(usuario);

            em.getTransaction().commit();

        } catch (RuntimeException e) {

            if (em.getTransaction().isActive()) {
                em.getTransaction().rollback();
            }

            throw e;

        } finally {
            em.close();
        }
    }

    public Usuario buscarPorUsername(String username) {

        if (username == null || username.isBlank()) {
            return null;
        }

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            List<Usuario> usuarios = em.createQuery(
                    "SELECT u FROM Usuario u WHERE u.username = :username",
                    Usuario.class
            )
                    .setParameter("username", username.trim())
                    .getResultList();

            return usuarios.isEmpty() ? null : usuarios.get(0);

        } finally {
            em.close();
        }
    }

    public List<Usuario> listar() {

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            return em.createQuery(
                    "SELECT u FROM Usuario u", Usuario.class
            ).getResultList();

        } finally {
            em.close();
        }
    }
}
