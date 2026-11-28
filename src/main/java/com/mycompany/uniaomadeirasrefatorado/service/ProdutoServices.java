/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.uniaomadeirasrefatorado.service;

import com.mycompany.uniaomadeirasrefatorado.dao.ProdutoDAO;
import com.mycompany.uniaomadeirasrefatorado.model.Produto;
import java.util.List;

public class ProdutoServices {

    private final ProdutoDAO produtoDAO;

    public ProdutoServices() {
        this.produtoDAO = new ProdutoDAO();
    }

    public void salvar(Produto produto) {

        validarProduto(produto);

        produtoDAO.salvar(produto);
    }

    public void atualizar(Produto produto) {

        validarProduto(produto);

        if (produto.getId() <= 0) {
            throw new IllegalArgumentException("ID do produto inválido.");
        }

        produtoDAO.atualizar(produto);
    }

    public void excluir(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID do produto inválido.");
        }

        produtoDAO.excluir(id);
    }

    public Produto buscarPorId(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID do produto inválido.");
        }

        return produtoDAO.buscarPorId(id);
    }

    public List<Produto> listar() {
        return produtoDAO.listar();
    }

    public List<Produto> buscarPorNome(String nome) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                    "Informe um nome para pesquisar."
            );
        }

        return produtoDAO.buscarPorNome(nome.trim());
    }

    private void validarProduto(Produto produto) {

        if (produto == null) {
            throw new IllegalArgumentException(
                    "Os dados do produto são obrigatórios."
            );
        }

        if (produto.getTipo() == null || produto.getTipo().isBlank()) {
            throw new IllegalArgumentException(
                    "O tipo do produto é obrigatório."
            );
        }

        if (produto.getFornecedor() == null
                || produto.getFornecedor().isBlank()) {
            throw new IllegalArgumentException(
                    "O fornecedor é obrigatório."
            );
        }

        if (produto.getPreco() <= 0) {
            throw new IllegalArgumentException(
                    "O preço deve ser maior que zero."
            );
        }

        if (produto.getEstoque() < 0) {
            throw new IllegalArgumentException(
                    "O estoque não pode ser negativo."
            );
        }
    }
}