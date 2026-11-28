/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.uniaomadeirasrefatorado.dao;

import com.mycompany.uniaomadeirasrefatorado.config.JPAUtil;
import com.mycompany.uniaomadeirasrefatorado.model.Cliente;
import jakarta.persistence.EntityManager;
import java.util.List;

public class ClienteDAO {

    public void salvar(Cliente cliente) {

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            em.getTransaction().begin();

            em.persist(cliente);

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

    public List<Cliente> listar() {

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            return em.createQuery(
                    "SELECT c FROM Cliente c", Cliente.class
            ).getResultList();

        } finally {
            em.close();
        }
    }

    public Cliente buscarPorId(int id) {

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            return em.find(Cliente.class, id);

        } finally {
            em.close();
        }
    }

    public void excluir(int id) {

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            Cliente cliente = em.find(Cliente.class, id);

            if (cliente == null) {
                return;
            }

            em.getTransaction().begin();

            em.remove(cliente);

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

    public void atualizar(Cliente cliente) {

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            em.getTransaction().begin();

            em.merge(cliente);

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

    public List<Cliente> buscarPorNome(String nome) {

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            return em.createQuery(
                    "SELECT c FROM Cliente c "
                    + "WHERE LOWER(c.nome) LIKE :nome",
                    Cliente.class
            )
                    .setParameter("nome", "%" + nome.toLowerCase() + "%")
                    .getResultList();

        } finally {
            em.close();
        }
    }

}
