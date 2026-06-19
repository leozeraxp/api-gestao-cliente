package org.empresafantasia.representacao.domain;

import java.time.LocalDateTime;

public class Vigencia {
    private LocalDateTime inicio;
    private LocalDateTime fim;

    public static Vigencia iniciarPeriodoVigencia(LocalDateTime fim){
        Vigencia vigencia = new Vigencia();
        vigencia.inicio = LocalDateTime.now();
        vigencia.fim = fim;

        return vigencia;
    }

    public LocalDateTime getInicio() {
        return inicio;
    }

    public void setInicio(LocalDateTime inicio) {
        this.inicio = inicio;
    }

    public LocalDateTime getFim() {
        return fim;
    }

    public void setFim(LocalDateTime fim) {
        this.fim = fim;
    }
}
