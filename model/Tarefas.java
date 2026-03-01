package br.edu.fatecpg.projetotarefas.model;

import java.util.Date;

public class Tarefas {
    private int id;
    private String nome_tarefa;
    private String descricao;
    private String status;
    private String categoria;

    public Tarefas(int id, String nome_tarefa, String descricao, String status, String categoria) {
        this.id = id;
        this.nome_tarefa = nome_tarefa;
        this.descricao = descricao;
        this.status = status;
        this.categoria = categoria;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome_tarefa() {
        return nome_tarefa;
    }

    public void setNome_tarefa(String nome_tarefa) {
        this.nome_tarefa = nome_tarefa;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "\nID: " + id +
                "\nNome: " + nome_tarefa +
                "\nDescrição: " + descricao +
                "\nStatus: " + status +
                "\nCategoria: " + categoria +
                "\n---------------------------";
    }
}
