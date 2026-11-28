/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.uniaomadeirasrefatorado.dao;

import com.mycompany.uniaomadeirasrefatorado.config.JPAUtil;
import com.mycompany.uniaomadeirasrefatorado.model.Produto;
import jakarta.persistence.EntityManager;
import java.util.List;

public class ProdutoDAO {

    public void salvar(Produto produto) {

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            em.getTransaction().begin();

            em.persist(produto);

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

    public void atualizar(Produto produto) {

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            em.getTransaction().begin();

            em.merge(produto);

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

            Produto produto = em.find(Produto.class, id);

            if (produto != null) {
                em.remove(produto);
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

    public Produto buscarPorId(int id) {

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            return em.find(Produto.class, id);

        } finally {
            em.close();
        }
    }

    public List<Produto> listar() {

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            return em.createQuery(
                    "SELECT p FROM Produto p", Produto.class
            ).getResultList();

        } finally {
            em.close();
        }
    }

    public List<Produto> buscarPorNome(String nome) {

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            return em.createQuery(
                    "SELECT p FROM Produto p "
                    + "WHERE LOWER(p.tipo) LIKE :nome",
                    Produto.class
            )
                    .setParameter("nome", "%" + nome.toLowerCase() + "%")
                    .getResultList();

        } finally {
            em.close();
        }
    }
}