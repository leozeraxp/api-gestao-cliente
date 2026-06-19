package org.empresafantasia.representacao.repository;

import org.empresafantasia.representacao.domain.Representacao;

import java.util.List;

public interface RepresentacaoRepository {

    Representacao save(Representacao representacao);
    Representacao getById(Long id);
}
