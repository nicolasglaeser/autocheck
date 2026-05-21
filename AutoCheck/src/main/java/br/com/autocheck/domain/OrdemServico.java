/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package br.com.autocheck.domain;

public class OrdemServico {
    private Long id;
    private Veiculo veiculo;
    private String descricaoProblema;
    private double valorTotal;
    private StatusOS status;

    public OrdemServico() {}

    public OrdemServico(Long id, Veiculo veiculo, String descricaoProblema, double valorTotal, StatusOS status) {
        this.id = id;
        this.veiculo = veiculo;
        this.descricaoProblema = descricaoProblema;
        this.valorTotal = valorTotal;
        this.status = status;
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Veiculo getVeiculo() { return veiculo; }
    public void setVeiculo(Veiculo veiculo) { this.veiculo = veiculo; }
    public String getDescricaoProblema() { return descricaoProblema; }
    public void setDescricaoProblema(String descricaoProblema) { this.descricaoProblema = descricaoProblema; }
    public double getValorTotal() { return valorTotal; }
    public void setValorTotal(double valorTotal) { this.valorTotal = valorTotal; }
    public StatusOS getStatus() { return status; }
    public void setStatus(StatusOS status) { this.status = status; }
}