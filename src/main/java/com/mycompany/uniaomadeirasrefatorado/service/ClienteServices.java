/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.uniaomadeirasrefatorado.service;

import com.mycompany.uniaomadeirasrefatorado.dao.ClienteDAO;
import com.mycompany.uniaomadeirasrefatorado.model.Cliente;
import java.util.List;

public class ClienteServices {

    private final ClienteDAO clienteDAO;

    public ClienteServices() {
        this.clienteDAO = new ClienteDAO();
    }

    public void salvar(String nome, String cpf, String endereco, String telefone) {

        Cliente cliente = new Cliente();
        cliente.setNome(nome);
        cliente.setCpfCnpj(cpf);
        cliente.setEndereco(endereco);
        cliente.setTelefone(telefone);

        validarCliente(cliente);

        clienteDAO.salvar(cliente);
    }

    public List<Cliente> listar() {
        return clienteDAO.listar();
    }

    public Cliente buscarPorId(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID do cliente inválido.");
        }

        return clienteDAO.buscarPorId(id);
    }

    public void atualizar(Cliente cliente) {

        if (cliente == null || cliente.getId() <= 0) {
            throw new IllegalArgumentException("Cliente inválido.");
        }

        validarCliente(cliente);

        clienteDAO.atualizar(cliente);
    }

    public void excluir(int id) {

        if (id <= 0) {
            throw new IllegalArgumentException("ID do cliente inválido.");
        }

        clienteDAO.excluir(id);
    }

    public List<Cliente> buscarPorNome(String nome) {

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Informe um nome para pesquisar.");
        }

        return clienteDAO.buscarPorNome(nome.trim());
    }

    private void validarCliente(Cliente cliente) {

        if (cliente.getNome() == null || cliente.getNome().isBlank()) {
            throw new IllegalArgumentException("O nome do cliente é obrigatório.");
        }

        if (cliente.getCpfCnpj() == null || cliente.getCpfCnpj().isBlank()) {
            throw new IllegalArgumentException("O CPF/CNPJ é obrigatório.");
        }

        if (cliente.getEndereco() == null || cliente.getEndereco().isBlank()) {
            throw new IllegalArgumentException("O endereço é obrigatório.");
        }

        if (cliente.getTelefone() == null || cliente.getTelefone().isBlank()) {
            throw new IllegalArgumentException("O telefone é obrigatório.");
        }
    }
}