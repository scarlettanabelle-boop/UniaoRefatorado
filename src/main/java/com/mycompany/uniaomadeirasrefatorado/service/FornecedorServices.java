/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.uniaomadeirasrefatorado.service;

import com.mycompany.uniaomadeirasrefatorado.dao.FornecedorDAO;
import com.mycompany.uniaomadeirasrefatorado.model.Fornecedor;
import java.util.List;

public class FornecedorServices {

    private final FornecedorDAO fornecedorDAO;

    public FornecedorServices() {
        this.fornecedorDAO = new FornecedorDAO();
    }

    public void cadastrar(Fornecedor fornecedor) {

        validarFornecedor(fornecedor);

        fornecedorDAO.salvar(fornecedor);
    }

    public void atualizar(Fornecedor fornecedor) {

        if (fornecedor == null || fornecedor.getId() <= 0) {
            throw new IllegalArgumentException("Fornecedor inválido.");
        }

        validarFornecedor(fornecedor);

        fornecedorDAO.atualizar(fornecedor);
    }

    public void excluir(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID do fornecedor inválido.");
        }

        fornecedorDAO.excluir(id);
    }

    public List<Fornecedor> listar() {
        return fornecedorDAO.listar();
    }

    public Fornecedor buscarPorId(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID do fornecedor inválido.");
        }

        return fornecedorDAO.buscarPorId(id);
    }

    public List<Fornecedor> buscarPorNome(String nome) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException(
                    "Informe um nome para pesquisar."
            );
        }

        return fornecedorDAO.buscarPorNome(nome.trim());
    }

    private void validarFornecedor(Fornecedor fornecedor) {

        if (fornecedor == null) {
            throw new IllegalArgumentException(
                    "Os dados do fornecedor são obrigatórios."
            );
        }

        if (fornecedor.getNome() == null
                || fornecedor.getNome().isBlank()) {
            throw new IllegalArgumentException(
                    "O nome do fornecedor é obrigatório."
            );
        }

        if (fornecedor.getCnpj() == null
                || fornecedor.getCnpj().isBlank()) {
            throw new IllegalArgumentException(
                    "O CNPJ é obrigatório."
            );
        }

        if (fornecedor.getTelefone() == null
                || fornecedor.getTelefone().isBlank()) {
            throw new IllegalArgumentException(
                    "O telefone é obrigatório."
            );
        }

        if (fornecedor.getEndereco() == null
                || fornecedor.getEndereco().isBlank()) {
            throw new IllegalArgumentException(
                    "O endereço é obrigatório."
            );
        }
    }
}
