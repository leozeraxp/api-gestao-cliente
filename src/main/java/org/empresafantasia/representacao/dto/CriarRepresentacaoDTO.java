package org.empresafantasia.representacao.dto;

import org.empresafantasia.representacao.domain.TipoRepresentacao;

import java.time.LocalDateTime;

public class CriarRepresentacaoDTO {
    private Long representado;
    private Long representante;
    private LocalDateTime fimVigencia;
    private TipoRepresentacao tipoRepresentacao;

    public Long getRepresentado() {
        return representado;
    }

    public void setRepresentado(Long representado) {
        this.representado = representado;
    }

    public Long getRepresentante() {
        return representante;
    }

    public void setRepresentante(Long representante) {
        this.representante = representante;
    }

    public LocalDateTime getFimVigencia() {
        return fimVigencia;
    }

    public void setFimVigencia(LocalDateTime fimVigencia) {
        this.fimVigencia = fimVigencia;
    }

    public TipoRepresentacao getTipoRepresentacao() {
        return tipoRepresentacao;
    }

    public void setTipoRepresentacao(TipoRepresentacao tipoRepresentacao) {
        this.tipoRepresentacao = tipoRepresentacao;
    }
}
