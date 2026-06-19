package org.empresafantasia.representacao.domain;


import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;


import java.time.LocalDateTime;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.*;

class RepresentacaoTest {


    @Test
    void deveCriarRepresentacao() {
        long expectedRepresentante = 1L;
        long expectedRepresentado = 2L;
        LocalDateTime expectedDatFimVigencia = LocalDateTime.of(2036, 6, 19, 0, 0, 0, 0);
        TipoRepresentacao expectedTipoRepresentacao = TipoRepresentacao.ADVOGADO;


        LocalDateTime expectedDatInicioVigenciaAntes = LocalDateTime.now();

        Representacao result = Representacao.criar(expectedRepresentante,
                expectedRepresentado,
                expectedDatFimVigencia,
                expectedTipoRepresentacao);

        LocalDateTime expectedDatInicioVigenciaDepois = LocalDateTime.now();


        assertEquals(expectedRepresentante, result.getRepresentante());
        assertEquals(expectedRepresentado, result.getRepresentado());

        assertFalse(result.getVigencia().getInicio().isBefore(expectedDatInicioVigenciaAntes));
        assertFalse(result.getVigencia().getInicio().isAfter(expectedDatInicioVigenciaDepois));

        assertEquals(expectedDatFimVigencia, result.getVigencia().getFim());
        assertFalse(result.isAssinado());
        assertFalse(result.isRevogada());
    }

    @Test
    void deveAssinarRepresentacao() {
        long expectedRepresentante = 1L;
        long expectedRepresentado = 2L;
        LocalDateTime expectedDatFimVigencia = LocalDateTime.of(2026, 6, 19, 0, 0, 0, 0);
        TipoRepresentacao expectedTipoRepresentacao = TipoRepresentacao.ADVOGADO;

        Representacao representacao = Representacao.criar(expectedRepresentante,
                expectedRepresentado,
                expectedDatFimVigencia,
                expectedTipoRepresentacao);

        representacao.assinar();

        assertTrue(representacao.isAssinado());
    }

    @ParameterizedTest
    @MethodSource("providerDeveRetornarErroAoAssinarRepresentacao")
    void deveRetornarErroAoAssinarRepresentacao(Representacao representacao, String expectedErrorMessage) {
        IllegalStateException result = assertThrows(IllegalStateException.class, representacao::assinar);

        assertEquals(expectedErrorMessage, result.getMessage());
    }

    @Test
    void deveRevogarRepresentacao() {
        long expectedRepresentante = 1L;
        long expectedRepresentado = 2L;
        LocalDateTime expectedDatFimVigencia = LocalDateTime.of(2026, 6, 19, 0, 0, 0, 0);
        TipoRepresentacao expectedTipoRepresentacao = TipoRepresentacao.ADVOGADO;

        Representacao representacao = Representacao.criar(expectedRepresentante,
                expectedRepresentado,
                expectedDatFimVigencia,
                expectedTipoRepresentacao);

        representacao.revogar();

        assertTrue(representacao.isRevogada());
    }

    public static Stream<Arguments> providerDeveRetornarErroAoAssinarRepresentacao() {
        long expectedRepresentante = 1L;
        long expectedRepresentado = 2L;
        LocalDateTime expectedDatFimVigencia = LocalDateTime.of(2026, 6, 19, 0, 0, 0, 0);
        TipoRepresentacao expectedTipoRepresentacao = TipoRepresentacao.ADVOGADO;

        Representacao representacaoAssinada = Representacao.criar(expectedRepresentante,
                expectedRepresentado,
                expectedDatFimVigencia,
                expectedTipoRepresentacao);

        representacaoAssinada.assinar();

        Representacao representacaoRevogada = Representacao.criar(expectedRepresentante,
                expectedRepresentado,
                expectedDatFimVigencia,
                expectedTipoRepresentacao);

        representacaoRevogada.revogar();

        Arguments cenario1 = Arguments.of(representacaoAssinada, "Não se pode assinar uma Representação já Assinada!");
        Arguments cenario2 = Arguments.of(representacaoRevogada, "Não se pode assinar uma Representação Revogada!");

        return Stream.of(cenario1,
                cenario2);
    }
}