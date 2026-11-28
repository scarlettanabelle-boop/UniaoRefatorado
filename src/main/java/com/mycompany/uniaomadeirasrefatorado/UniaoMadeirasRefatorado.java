/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.uniaomadeirasrefatorado;

import com.mycompany.uniaomadeirasrefatorado.config.JPAUtil;
import com.mycompany.uniaomadeirasrefatorado.app.InicializadorUsuarios;
import com.mycompany.uniaomadeirasrefatorado.service.LoginService;
import com.mycompany.uniaomadeirasrefatorado.model.Usuario;
import com.mycompany.uniaomadeirasrefatorado.model.Pedido;
import com.mycompany.uniaomadeirasrefatorado.model.ItemPedido;
import com.mycompany.uniaomadeirasrefatorado.service.PedidoServices;
import com.mycompany.uniaomadeirasrefatorado.model.Produto;
import com.mycompany.uniaomadeirasrefatorado.service.ProdutoServices;
import java.util.ArrayList;

public class UniaoMadeirasRefatorado {

    public static void main(String[] args) {

        System.out.println("Iniciando teste de conexão...");

        JPAUtil.getEntityManagerFactory();

        System.out.println("Conexão JPA inicializada com sucesso!");

        InicializadorUsuarios.inicializar();

        System.out.println("Usuários iniciais verificados!");

        // Testes de autenticação
        LoginService loginService = new LoginService();

        System.out.println("\n--- TESTES DE LOGIN ---");

        // Teste 1: Login correto
        Usuario resultado1 = loginService.autenticar("admin", "123");

        System.out.println("Teste 1 - Login correto: "
                + (resultado1 != null ? "APROVADO" : "FALHOU"));

        // Teste 2: Senha incorreta
        Usuario resultado2 = loginService.autenticar("admin", "999");

        System.out.println("Teste 2 - Senha incorreta: "
                + (resultado2 == null ? "APROVADO" : "FALHOU"));

        // Teste 3: Usuário inexistente
        Usuario resultado3 = loginService.autenticar("visitante", "123");

        System.out.println("Teste 3 - Usuário inexistente: "
                + (resultado3 == null ? "APROVADO" : "FALHOU"));

        // Teste 4: cálculo de desconto
        System.out.println("\n--- TESTE DE DESCONTO ---");

        Pedido pedidoTeste = new Pedido();

        ItemPedido itemTeste = new ItemPedido();
        itemTeste.setQuantidade(10);
        itemTeste.setValorUnitario(100.0);

        ArrayList<ItemPedido> itensTeste = new ArrayList<>();
        itensTeste.add(itemTeste);

        pedidoTeste.setItens(itensTeste);
        pedidoTeste.setDescontoPercentual(10);

        PedidoServices pedidoService = new PedidoServices();

        double totalCalculado = pedidoService.calcularValorFinal(pedidoTeste);

        System.out.println("Teste 4 - Desconto de 10%: "
                + (Math.abs(totalCalculado - 900.0) < 0.001
                ? "APROVADO" : "FALHOU"));

        // Teste 5: Desconto negativo
        pedidoTeste.setDescontoPercentual(-10);

        try {
            pedidoService.calcularValorFinal(pedidoTeste);
            System.out.println("Teste 5 - Desconto negativo: FALHOU");
        } catch (IllegalArgumentException e) {
            System.out.println("Teste 5 - Desconto negativo: APROVADO");
        }

        // Teste 6: Desconto acima de 100%
        pedidoTeste.setDescontoPercentual(150);

        try {
            pedidoService.calcularValorFinal(pedidoTeste);
            System.out.println("Teste 6 - Desconto acima de 100%: FALHOU");
        } catch (IllegalArgumentException e) {
            System.out.println("Teste 6 - Desconto acima de 100%: APROVADO");
        }

        // Testes de validação de produtos
        System.out.println("\n--- TESTES DE PRODUTOS ---");

        ProdutoServices produtoService = new ProdutoServices();

        // Teste 7: Tipo obrigatório
        Produto produtoSemTipo = new Produto(
                "", "Fornecedor A", 100, 50
        );

        try {
            produtoService.salvar(produtoSemTipo);
            System.out.println("Teste 7 - Tipo vazio: FALHOU");
        } catch (IllegalArgumentException e) {
            System.out.println("Teste 7 - Tipo vazio: APROVADO");
        }

        // Teste 8: Preço igual a zero
        Produto produtoPrecoZero = new Produto(
                "Madeira Pinus", "Fornecedor A", 0, 50
        );

        try {
            produtoService.salvar(produtoPrecoZero);
            System.out.println("Teste 8 - Preço zero: FALHOU");
        } catch (IllegalArgumentException e) {
            System.out.println("Teste 8 - Preço zero: APROVADO");
        }

        // Teste 9: Estoque negativo
        Produto produtoEstoqueNegativo = new Produto(
                "Madeira Pinus", "Fornecedor A", 100, -5
        );

        try {
            produtoService.salvar(produtoEstoqueNegativo);
            System.out.println("Teste 9 - Estoque negativo: FALHOU");
        } catch (IllegalArgumentException e) {
            System.out.println("Teste 9 - Estoque negativo: APROVADO");
        }

        // Teste 10: Fornecedor obrigatório
        Produto produtoSemFornecedor = new Produto(
                "Madeira Pinus", "", 100, 50
        );

        try {
            produtoService.salvar(produtoSemFornecedor);
            System.out.println("Teste 10 - Fornecedor vazio: FALHOU");
        } catch (IllegalArgumentException e) {
            System.out.println("Teste 10 - Fornecedor vazio: APROVADO");
        }

        JPAUtil.fechar();
    }
}
