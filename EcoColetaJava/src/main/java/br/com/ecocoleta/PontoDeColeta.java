package br.com.ecocoleta;

import java.io.Serializable;
import java.util.Set;
import java.util.StringJoiner;

public class PontoDeColeta implements Serializable {
    private int id;
    private String nome;
    private String endereco;
    private String horarioFuncionamento; // NOVO CAMPO
    private Set<String> tiposResiduos;

    public PontoDeColeta(int id, String nome, String endereco, String horarioFuncionamento, Set<String> tiposResiduos) {
        this.id = id;
        this.nome = nome;
        this.endereco = endereco;
        this.horarioFuncionamento = horarioFuncionamento; // ATUALIZADO
        this.tiposResiduos = tiposResiduos;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public String getHorarioFuncionamento() { // NOVO MÉTODO
        return horarioFuncionamento;
    }

    public Set<String> getTiposResiduos() {
        return tiposResiduos;
    }

    // Setters
    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }
    
    public void setHorarioFuncionamento(String horarioFuncionamento) { // NOVO MÉTODO
        this.horarioFuncionamento = horarioFuncionamento;
    }

    public void setTiposResiduos(Set<String> tiposResiduos) {
        this.tiposResiduos = tiposResiduos;
    }

    @Override
    public String toString() {
        StringJoiner joiner = new StringJoiner(", ");
        for (String tipo : tiposResiduos) {
            joiner.add(tipo);
        }
        // ATUALIZADO para incluir o horário
        return String.format("ID: %d | Nome: %s | Endereço: %s | Horário: %s | Resíduos: [%s]",
                id, nome, endereco, horarioFuncionamento, joiner.toString());
    }
}