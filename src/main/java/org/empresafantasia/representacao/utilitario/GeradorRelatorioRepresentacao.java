package org.empresafantasia.representacao.utilitario;

import org.empresafantasia.representacao.domain.Representacao;
import org.empresafantasia.representacao.dto.RelatorioGeradoDTO;

public class GeradorRelatorioRepresentacao  {

    public RelatorioGeradoDTO gerarRelatorio(Representacao representacao){
        return new RelatorioGeradoDTO("Arquivo!");
    }
}
