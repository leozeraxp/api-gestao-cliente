package org.empresafantasia.representacao.service;

import org.empresafantasia.representacao.domain.Representacao;
import org.empresafantasia.representacao.domain.TipoRepresentacao;
import org.empresafantasia.representacao.dto.AssinarRepresentacaoDTO;
import org.empresafantasia.representacao.dto.CriarRepresentacaoDTO;
import org.empresafantasia.representacao.dto.RelatorioGeradoDTO;
import org.empresafantasia.representacao.dto.RevogarRepresentacaoDTO;
import org.empresafantasia.representacao.repository.RepresentacaoRepository;
import org.empresafantasia.representacao.utilitario.GeradorRelatorioRepresentacao;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.*;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class RepresentacaoServiceImplTest {

    @Mock
    private RepresentacaoRepository representacaoRepository;

    @Mock
    private GeradorRelatorioRepresentacao geradorRelatorioRepresentacao;

    @InjectMocks
    private RepresentacaoServiceImpl representacaoService;

    @Captor
    ArgumentCaptor<Representacao> captor;


    @Test
    void deveCriarRepresentacao() {
        CriarRepresentacaoDTO criarRepresentacaoDTO = new CriarRepresentacaoDTO();
        criarRepresentacaoDTO.setRepresentante(1L);
        criarRepresentacaoDTO.setRepresentado(2L);
        criarRepresentacaoDTO.setFimVigencia(LocalDateTime.of(2036,6,19,0,0,0));
        criarRepresentacaoDTO.setTipoRepresentacao(TipoRepresentacao.CONTADOR);

        when(representacaoRepository.save(any(Representacao.class)))
                .thenAnswer(inv -> inv.getArgument(0));
        when(geradorRelatorioRepresentacao.gerarRelatorio(any(Representacao.class))).thenReturn(new RelatorioGeradoDTO("Arquivo!"));

        Representacao result = representacaoService.criar(criarRepresentacaoDTO);


        verify(representacaoRepository).save(any(Representacao.class));
        verify(geradorRelatorioRepresentacao).gerarRelatorio(any(Representacao.class));


        assertNotNull(result);
    }

    @Test
    void deveAssinarRepresentacao() {
        AssinarRepresentacaoDTO dto = new AssinarRepresentacaoDTO();
        dto.setId(1L);

        Representacao representacao = Representacao.criar(
                1L, 2L, LocalDateTime.now(), TipoRepresentacao.CONTADOR
        );

        when(representacaoRepository.getById(1L)).thenReturn(representacao);
        when(representacaoRepository.save(any(Representacao.class)))
                .thenAnswer(inv -> inv.getArgument(0));

        Representacao result = representacaoService.assinar(dto);

        verify(representacaoRepository).getById(1L);
        verify(representacaoRepository).save(captor.capture());

        Representacao salva = captor.getValue();

        assertTrue(salva.isAssinado());
        assertNotNull(result);
    }

    @Test
    void devePropagarErroAoAssinarRepresentacaoJaAssinada() {
        AssinarRepresentacaoDTO dto = new AssinarRepresentacaoDTO();
        dto.setId(1L);

        Representacao representacao = Representacao.criar(
                1L,
                2L,
                LocalDateTime.now().plusDays(1),
                TipoRepresentacao.CONTADOR
        );

        representacao.assinar();

        when(representacaoRepository.getById(1L))
                .thenReturn(representacao);

        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> representacaoService.assinar(dto)
        );

        assertEquals(
                "Não se pode assinar uma Representação já Assinada!",
                exception.getMessage()
        );

        verify(representacaoRepository).getById(1L);
        verify(representacaoRepository, never())
                .save(any(Representacao.class));
    }



    @Test
    void deveRevogarRepresentacao() {
        RevogarRepresentacaoDTO dto = new RevogarRepresentacaoDTO();
        dto.setId(1L);

        Representacao representacao = Representacao.criar(
                1L, 2L, LocalDateTime.now(), TipoRepresentacao.CONTADOR
        );

        when(representacaoRepository.getById(1L)).thenReturn(representacao);
        when(representacaoRepository.save(any(Representacao.class)))
                .thenAnswer(inv -> inv.getArgument(0));

        Representacao result = representacaoService.revogar(dto);

        verify(representacaoRepository).getById(1L);
        verify(representacaoRepository).save(captor.capture());

        Representacao salva = captor.getValue();

        assertTrue(salva.isRevogada());
        assertNotNull(result);
    }

    @Test
    void devePropagarErroAoAssinarRepresentacaoRevogada() {
        AssinarRepresentacaoDTO dto = new AssinarRepresentacaoDTO();
        dto.setId(1L);

        Representacao representacao = Representacao.criar(
                1L,
                2L,
                LocalDateTime.now().plusDays(1),
                TipoRepresentacao.CONTADOR
        );

        representacao.revogar();

        when(representacaoRepository.getById(1L))
                .thenReturn(representacao);

        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> representacaoService.assinar(dto)
        );

        assertEquals(
                "Não se pode assinar uma Representação Revogada!",
                exception.getMessage()
        );

        verify(representacaoRepository).getById(1L);
        verify(representacaoRepository, never())
                .save(any(Representacao.class));
    }

    @Test
    void devePropagarErroAoRevogarRepresentacaoJaRevogada() {
        RevogarRepresentacaoDTO dto = new RevogarRepresentacaoDTO();
        dto.setId(1L);

        Representacao representacao = Representacao.criar(
                1L,
                2L,
                LocalDateTime.now().plusDays(1),
                TipoRepresentacao.CONTADOR
        );

        representacao.revogar();

        when(representacaoRepository.getById(1L))
                .thenReturn(representacao);

        IllegalStateException exception = assertThrows(
                IllegalStateException.class,
                () -> representacaoService.revogar(dto)
        );

        assertEquals(
                "Não se pode revogar uma Representação já Revogada!",
                exception.getMessage()
        );

        verify(representacaoRepository).getById(1L);
        verify(representacaoRepository, never())
                .save(any(Representacao.class));
    }
}