package br.edu.insper.desagil.ps.loja;

import java.util.ArrayList;
import java.util.List;

public class Pedido {
    private String cliente;
    private String cep;
    private List<Produto> produtos;
    private List<Integer> quantidades;
    private String cupom;

    public Pedido(String cliente, String cep) {
        this.cliente = cliente;
        this.cep = cep;
        this.produtos = new ArrayList<>();
        this.quantidades = new ArrayList<>();
        this.cupom = null;
    }

    public String getCliente() {
        return cliente;
    }

    public String getCep() {
        return cep;
    }

    public String getCupom() {
        return cupom;
    }

    public void setCupom(String cupom) {
        this.cupom = cupom;
    }

    public void adiciona(Produto produto, int quantidade) {
        produtos.add(produto);
        quantidades.add(quantidade);
    }

    public double total() {
        double subtotal = 0;
        for (int i = 0; i < produtos.size(); i++) {
            subtotal += produtos.get(i).getPreco() * quantidades.get(i);
        }

        double desconto = 0;
        if (cupom != null) {
            if (cupom.equals("BEMVINDO")) {
                desconto = subtotal * 10 / 100;
                if (desconto > 50) {
                    desconto = 50;
                }
            } else if (cupom.equals("BLACKFRIDAY")) {
                desconto = subtotal * 30 / 100;
                if (desconto > 200) {
                    desconto = 200;
                }
            } else if (cupom.equals("FIEL")) {
                desconto = subtotal * 15 / 100;
                if (desconto > 100) {
                    desconto = 100;
                }
            }
        }

        double frete;
        if (subtotal - desconto >= 300) {
            frete = 0;
        } else if (cep.startsWith("0")) {
            frete = 15;
        } else if (cep.startsWith("1")) {
            frete = 20;
        } else {
            frete = 35;
        }

        return subtotal - desconto + frete;
    }

    public String recibo() {
        String texto = "Cliente: " + cliente + "\n";
        for (int i = 0; i < produtos.size(); i++) {
            Produto produto = produtos.get(i);
            int quantidade = quantidades.get(i);
            texto += quantidade + "x " + produto.getNome() + " ... R$ " + (produto.getPreco() * quantidade) + "\n";
        }

        double subtotal = 0;
        for (int i = 0; i < produtos.size(); i++) {
            subtotal += produtos.get(i).getPreco() * quantidades.get(i);
        }
        texto += "Subtotal: R$ " + subtotal + "\n";
        texto += "Total: R$ " + total() + "\n";
        return texto;
    }

    public boolean freteGratis() {
        double subtotal = 0;
        for (int i = 0; i < produtos.size(); i++) {
            subtotal += produtos.get(i).getPreco() * quantidades.get(i);
        }

        double desconto = 0;
        if (cupom != null) {
            if (cupom.equals("BEMVINDO")) {
                desconto = subtotal * 10 / 100;
                if (desconto > 50) {
                    desconto = 50;
                }
            } else if (cupom.equals("BLACKFRIDAY")) {
                desconto = subtotal * 30 / 100;
                if (desconto > 200) {
                    desconto = 200;
                }
            } else if (cupom.equals("FIEL")) {
                desconto = subtotal * 15 / 100;
                if (desconto > 100) {
                    desconto = 100;
                }
            }
        }
        return subtotal - desconto >= 300;
    }
}
