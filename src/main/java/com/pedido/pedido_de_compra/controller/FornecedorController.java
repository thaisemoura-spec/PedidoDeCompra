package com.pedido.pedido_de_compra.controller;

import java.util.ArrayList;
import java.util.List;

import com.pedido.pedido_de_compra.model.Fornecedor;

public class FornecedorController {
    private List<Fornecedor> fornecedores = new ArrayList<>();

  
    public void adicionarFornecedor(Fornecedor fornecedor) {
        fornecedores.add(fornecedor);
        System.out.println("Fornecedor cadastrado com sucesso: " + fornecedor.getNome());
    }

    public void listarFornecedores() {
        System.out.println("=== Lista de Fornecedores ===");
        for (Fornecedor f : fornecedores) {
            System.out.println("Nome: " + f.getNome() + " | CNPJ: " + f.getCnpj());
        }
    }


    public Fornecedor buscarFornecedor(String nome) {
        for (Fornecedor f : fornecedores) {
            if (f.getNome().equalsIgnoreCase(nome)) {
                return f;
            }
        }
        return null;
    }
}
