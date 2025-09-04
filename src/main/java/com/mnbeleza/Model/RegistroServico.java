package com.mnbeleza.Model;

import jakarta.persistence.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDate;

@Entity
@EntityListeners(AuditingEntityListener.class)
public class RegistroServico {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "profissional_id")
    private Profissional profissional;

    @CreatedDate
    private LocalDate dataHora;

    private String nomeCliente;
    private String telefoneCliente;

    // informações do serviço
    private String nomeServico;
    private Double valorTotal;


    private Integer percentualSalao;

    private Double valorProfissional;
    private Double valorSalao;

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Profissional getProfissional() {
        return profissional;
    }

    public void setProfissional(Profissional profissional) {
        this.profissional = profissional;
    }

    public LocalDate getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDate dataHora) {
        this.dataHora = dataHora;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public String getTelefoneCliente() {
        return telefoneCliente;
    }

    public void setTelefoneCliente(String telefoneCliente) {
        this.telefoneCliente = telefoneCliente;
    }

    public String getNomeServico() {
        return nomeServico;
    }

    public void setNomeServico(String nomeServico) {
        this.nomeServico = nomeServico;
    }

    public Double getValorTotal() {
        return valorTotal;
    }

    public void setValorTotal(Double valorTotal) {
        this.valorTotal = valorTotal;
    }

    public Integer getPercentualSalao() {
        return percentualSalao;
    }

    public void setPercentualSalao(Integer percentualSalao) {
        this.percentualSalao = percentualSalao;
    }

    public Double getValorProfissional() {
        return valorProfissional;
    }

    public void setValorProfissional(Double valorProfissional) {
        this.valorProfissional = valorProfissional;
    }

    public Double getValorSalao() {
        return valorSalao;
    }

    public void setValorSalao(Double valorSalao) {
        this.valorSalao = valorSalao;
    }
}
