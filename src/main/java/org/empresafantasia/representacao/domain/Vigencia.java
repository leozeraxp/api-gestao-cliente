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
}
