package org.empresafantasia.apisexternas;

import org.empresafantasia.apisexternas.dto.GerarRelatorioProcuradorDTO;
import org.empresafantasia.apisexternas.dto.RelatorioProcuradorDTO;

public interface ApiGeraRelatorio {

    RelatorioProcuradorDTO gerarRelatorioProcurador(GerarRelatorioProcuradorDTO gerarRelatorioProcuradorDTO);
}
