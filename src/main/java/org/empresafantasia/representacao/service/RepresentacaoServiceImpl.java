package org.empresafantasia.representacao.service;

import org.empresafantasia.representacao.domain.Representacao;
import org.empresafantasia.representacao.dto.AssinarRepresentacaoDTO;
import org.empresafantasia.representacao.dto.CriarRepresentacaoDTO;
import org.empresafantasia.representacao.dto.RevogarRepresentacaoDTO;
import org.empresafantasia.representacao.repository.RepresentacaoRepository;
import org.empresafantasia.representacao.utilitario.GeradorRelatorioRepresentacao;

public class RepresentacaoServiceImpl implements RepresentacaoService{

    private final RepresentacaoRepository repository;
    private final GeradorRelatorioRepresentacao geradorRelatorioRepresentacao;

    public RepresentacaoServiceImpl(RepresentacaoRepository repository,
                                    GeradorRelatorioRepresentacao geradorRelatorioRepresentacao) {
        this.repository = repository;
        this.geradorRelatorioRepresentacao = geradorRelatorioRepresentacao;
    }

    @Override
    public Representacao criar(CriarRepresentacaoDTO criarRepresentacaoDTO) {
        Representacao representacao = Representacao.criar(criarRepresentacaoDTO.getRepresentante(),
                criarRepresentacaoDTO.getRepresentado(),
                criarRepresentacaoDTO.getFimVigencia(),
                criarRepresentacaoDTO.getTipoRepresentacao());

        Representacao saved = repository.save(representacao);
        geradorRelatorioRepresentacao.gerarRelatorio(representacao);
        return saved;
    }

    @Override
    public Representacao assinar(AssinarRepresentacaoDTO assinarRepresentacaoDTO) {
        Representacao representacao = repository.getById(assinarRepresentacaoDTO.getId());

        representacao.assinar();
        return repository.save(representacao);
    }

    @Override
    public Representacao revogar(RevogarRepresentacaoDTO revogarRepresentacaoDTO) {
        Representacao representacao = repository.getById(revogarRepresentacaoDTO.getId());

        representacao.revogar();
        return repository.save(representacao);
    }
}
