package org.empresafantasia.representacao.service;

import org.empresafantasia.representacao.domain.Representacao;
import org.empresafantasia.representacao.dto.AssinarRepresentacaoDTO;
import org.empresafantasia.representacao.dto.CriarRepresentacaoDTO;
import org.empresafantasia.representacao.dto.RevogarRepresentacaoDTO;

public interface RepresentacaoService {
    Representacao criar(CriarRepresentacaoDTO criarRepresentacaoDTO);
    Representacao assinar(AssinarRepresentacaoDTO assinarRepresentacaoDTO);
    Representacao revogar(RevogarRepresentacaoDTO revogarRepresentacaoDTO);
}
