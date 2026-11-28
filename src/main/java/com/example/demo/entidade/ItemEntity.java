package com.example.demo.entidade;

import jakarta.persistence.*;

@Entity
@Table(name = "item")
public class ItemEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, length = 100)
    private String nome;

    @Column(nullable = false)
    private Integer quantidade;

    @Column(name = "marca_fornecedor", length = 100)
    private String marcaFornecedor;

    @Column(nullable = false)
    private Boolean comprado;

    public ItemEntity() {
    }

    public ItemEntity(String nome, Integer quantidade, String marcaFornecedor) {
        setNome(nome);
        setQuantidade(quantidade);
        setMarcaFornecedor(marcaFornecedor);
        this.comprado = false;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("O nome do item é obrigatório.");
        }

        this.nome = nome.trim();
    }

    public Integer getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(Integer quantidade) {
        if (quantidade == null || quantidade <= 0) {
            throw new IllegalArgumentException(
                    "A quantidade deve ser maior que zero.");
        }

        this.quantidade = quantidade;
    }

    public String getMarcaFornecedor() {
        return marcaFornecedor;
    }

    public void setMarcaFornecedor(String marcaFornecedor) {
        this.marcaFornecedor = marcaFornecedor == null
                ? "" : marcaFornecedor.trim();
    }

    public Boolean getComprado() {
        return comprado;
    }

    public void setComprado(Boolean comprado) {
        this.comprado = comprado;
    }

    public void marcarComoComprado() {
        this.comprado = true;
    }

    public void marcarComoPendente() {
        this.comprado = false;
    }

    public void alterarQuantidade(Integer quantidade) {
        setQuantidade(quantidade);
    }
}