/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.uniaomadeirasrefatorado.dao;

import com.mycompany.uniaomadeirasrefatorado.config.JPAUtil;
import com.mycompany.uniaomadeirasrefatorado.model.Fornecedor;
import jakarta.persistence.EntityManager;
import java.util.List;

public class FornecedorDAO {

    public void salvar(Fornecedor fornecedor) {

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            em.getTransaction().begin();

            em.persist(fornecedor);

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

    public void atualizar(Fornecedor fornecedor) {

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            em.getTransaction().begin();

            em.merge(fornecedor);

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

    public void excluir(int id) {

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            em.getTransaction().begin();

            Fornecedor fornecedor = em.find(Fornecedor.class, id);

            if (fornecedor != null) {
                em.remove(fornecedor);
            }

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

    public List<Fornecedor> listar() {

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            return em.createQuery(
                    "SELECT f FROM Fornecedor f", Fornecedor.class
            ).getResultList();

        } finally {
            em.close();
        }
    }

    public Fornecedor buscarPorId(int id) {

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            return em.find(Fornecedor.class, id);

        } finally {
            em.close();
        }
    }

    public List<Fornecedor> buscarPorNome(String nome) {

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            return em.createQuery(
                    "SELECT f FROM Fornecedor f WHERE f.nome LIKE :nome",
                    Fornecedor.class
            )
                    .setParameter("nome", "%" + nome + "%")
                    .getResultList();

        } finally {
            em.close();
        }
    }
}