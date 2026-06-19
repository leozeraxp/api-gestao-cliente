package org.empresafantasia.representacao.domain;

import java.time.LocalDateTime;

public class Representacao {
    private Long id;
    private Long representado;
    private Long representante;
    private Vigencia vigencia;
    private Status status;
    private TipoRepresentacao tipoRepresentacao;

    public static Representacao criar(Long representante,
                                      Long representado,
                                      LocalDateTime fimVigencia,
                                      TipoRepresentacao tipoRepresentacao){
        Representacao representacao = new Representacao();
        representacao.representado = representado;
        representacao.representante = representante;
        representacao.vigencia = Vigencia.iniciarPeriodoVigencia(fimVigencia);
        representacao.tipoRepresentacao = tipoRepresentacao;
        representacao.status = new Status(TipoStatus.OUTORGADO, LocalDateTime.now());

        return representacao;
    }

    public void assinar(){
        validarParaAssinar();

        this.status = new Status(TipoStatus.ASSINADO, LocalDateTime.now());
    }

    public void revogar(){
        validarParaRevogar();

        this.status = new Status(TipoStatus.REVOGADA, LocalDateTime.now());
    }


    private void validarParaAssinar() {
        if(isRevogada()){
           throw new IllegalStateException("Não se pode assinar uma Representação Revogada!");
        }

        if(isAssinado()){
            throw new IllegalStateException("Não se pode assinar uma Representação já Assinada!");
        }
    }

    private void validarParaRevogar() {
        if(isRevogada()){
            throw new IllegalStateException("Não se pode revogar uma Representação já Revogada!");
        }
    }


    public boolean isRevogada() {
        return this.status.status() == TipoStatus.REVOGADA;
    }

    public boolean isAssinado(){
        return this.status.status() == TipoStatus.ASSINADO;
    }

    public Long getId() {
        return id;
    }

    public Long getRepresentado() {
        return representado;
    }

    public Long getRepresentante() {
        return representante;
    }

    public Vigencia getVigencia() {
        return vigencia;
    }

    public TipoRepresentacao getTipoRepresentacao() {
        return tipoRepresentacao;
    }
}
