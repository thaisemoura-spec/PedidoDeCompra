package com.pedido.pedido_de_compra.controller;

import java.util.ArrayList;
import java.util.List;

import com.pedido.pedido_de_compra.model.Produto;

public class ProdutoController {
    private List<Produto> produtos = new ArrayList<>();

  
    public void adicionarProduto(Produto produto) {
        produtos.add(produto);
        System.out.println("Produto adicionado: " + produto.getNome());
    }

  
    public void listarProdutos() {
        System.out.println("=== Lista de Produtos ===");
        for (Produto p : produtos) {
            System.out.println("Nome: " + p.getNome() + " | Preço: R$" + p.getPreco());
        }
    }

   
    public Produto buscarProduto(String nome) {
        for (Produto p : produtos) {
            if (p.getNome().equalsIgnoreCase(nome)) {
                return p;
            }
        }
        return null;
    }
}
