/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.uniaomadeirasrefatorado.dao;

import com.mycompany.uniaomadeirasrefatorado.config.JPAUtil;
import com.mycompany.uniaomadeirasrefatorado.model.Pedido;
import com.mycompany.uniaomadeirasrefatorado.model.ItemPedido;
import com.mycompany.uniaomadeirasrefatorado.model.Cliente;
import java.util.List;
import jakarta.persistence.EntityManager;

public class PedidoDAO {

    public void salvar(Pedido pedido) {

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            em.getTransaction().begin();

            if (pedido.getItens() != null) {

                for (ItemPedido item : pedido.getItens()) {
                    item.setPedido(pedido);
                }
            }

            em.persist(pedido);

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

    public List<Pedido> listar() {

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            return em.createQuery(
                    "SELECT DISTINCT p FROM Pedido p "
                    + "LEFT JOIN FETCH p.cliente "
                    + "LEFT JOIN FETCH p.itens i "
                    + "LEFT JOIN FETCH i.produto",
                    Pedido.class
            ).getResultList();

        } finally {
            em.close();
        }
    }

    public List<Pedido> buscarPorCliente(String nome) {

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            return em.createQuery(
                    "SELECT DISTINCT p FROM Pedido p "
                    + "LEFT JOIN FETCH p.cliente "
                    + "LEFT JOIN FETCH p.itens i "
                    + "LEFT JOIN FETCH i.produto "
                    + "WHERE LOWER(p.cliente.nome) LIKE :nome",
                    Pedido.class
            )
                    .setParameter("nome", "%" + nome.toLowerCase() + "%")
                    .getResultList();

        } finally {
            em.close();
        }
    }

    public void excluir(int id) {

        EntityManager em = JPAUtil.getEntityManagerFactory()
                .createEntityManager();

        try {
            em.getTransaction().begin();

            Pedido pedido = em.find(Pedido.class, id);

            if (pedido != null) {
                em.remove(pedido);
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

}
