package com.exemplo.manutencao.dto;

import com.exemplo.manutencao.enums.Prioridade;
import com.exemplo.manutencao.enums.StatusChamado;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class ChamadoUpdateRequest {

    @NotBlank(message = "O título é obrigatório.")
    private String titulo;

    private String descricao;

    @NotBlank(message = "O local é obrigatório.")
    private String local;

    @NotNull(message = "A prioridade é obrigatória.")
    private Prioridade prioridade;

    @NotNull(message = "O status é obrigatório.")
    private StatusChamado status;

    @NotNull(message = "O identificador da categoria é obrigatório.")
    private Long categoriaId;

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getLocal() {
        return local;
    }

    public void setLocal(String local) {
        this.local = local;
    }

    public Prioridade getPrioridade() {
        return prioridade;
    }

    public void setPrioridade(Prioridade prioridade) {
        this.prioridade = prioridade;
    }

    public StatusChamado getStatus() {
        return status;
    }

    public void setStatus(StatusChamado status) {
        this.status = status;
    }

    public Long getCategoriaId() {
        return categoriaId;
    }

    public void setCategoriaId(Long categoriaId) {
        this.categoriaId = categoriaId;
    }
}
