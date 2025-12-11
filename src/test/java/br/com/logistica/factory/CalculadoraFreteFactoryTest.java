package br.com.logistica.factory;

import br.com.logistica.exception.TipoFreteInvalidoException;
import br.com.logistica.strategy.CalculadoraFrete;
import br.com.logistica.strategy.FreteEconomico;
import br.com.logistica.strategy.FreteExpresso;
import br.com.logistica.strategy.FretePadrao;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraFreteFactoryTest {

    private CalculadoraFreteFactory factory;

    @BeforeEach
    void setUp() {
        factory = new CalculadoraFreteFactory();
    }

    @Test
    @DisplayName("Deve criar factory com estratégias padrão registradas")
    void deveCriarFactoryComEstrategiasPadrao() {
        Set<String> tipos = factory.listarTiposDisponiveis();

        assertTrue(tipos.contains("EXPRESSO"));
        assertTrue(tipos.contains("PADRAO"));
        assertTrue(tipos.contains("ECONOMICO"));
        assertEquals(3, tipos.size());
    }

    @Test
    @DisplayName("Deve obter calculadora de frete expresso")
    void deveObterCalculadoraFreteExpresso() {
        CalculadoraFrete calculadora = factory.obter("EXPRESSO");

        assertNotNull(calculadora);
        assertInstanceOf(FreteExpresso.class, calculadora);
        assertEquals("EXPRESSO", calculadora.getTipoFrete());
    }

    @Test
    @DisplayName("Deve obter calculadora de frete padrão")
    void deveObterCalculadoraFretePadrao() {
        CalculadoraFrete calculadora = factory.obter("PADRAO");

        assertNotNull(calculadora);
        assertInstanceOf(FretePadrao.class, calculadora);
        assertEquals("PADRAO", calculadora.getTipoFrete());
    }

    @Test
    @DisplayName("Deve obter calculadora de frete econômico")
    void deveObterCalculadoraFreteEconomico() {
        CalculadoraFrete calculadora = factory.obter("ECONOMICO");

        assertNotNull(calculadora);
        assertInstanceOf(FreteEconomico.class, calculadora);
        assertEquals("ECONOMICO", calculadora.getTipoFrete());
    }

    @Test
    @DisplayName("Deve normalizar tipo de frete para maiúsculas")
    void deveNormalizarTipoFreteMaiusculas() {
        CalculadoraFrete calculadora1 = factory.obter("expresso");
        CalculadoraFrete calculadora2 = factory.obter("EXPRESSO");
        CalculadoraFrete calculadora3 = factory.obter("Expresso");

        assertInstanceOf(FreteExpresso.class, calculadora1);
        assertInstanceOf(FreteExpresso.class, calculadora2);
        assertInstanceOf(FreteExpresso.class, calculadora3);
    }

    @Test
    @DisplayName("Deve remover espaços em branco do tipo de frete")
    void deveRemoverEspacosBrancoTipoFrete() {
        CalculadoraFrete calculadora = factory.obter("  EXPRESSO  ");

        assertNotNull(calculadora);
        assertInstanceOf(FreteExpresso.class, calculadora);
    }

    @Test
    @DisplayName("Deve lançar exceção quando tipo de frete for nulo")
    void deveLancarExcecaoQuandoTipoFreteNulo() {
        TipoFreteInvalidoException exception = assertThrows(
            TipoFreteInvalidoException.class,
            () -> factory.obter(null)
        );

        assertEquals("O tipo de frete não pode ser nulo ou vazio", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção quando tipo de frete for vazio")
    void deveLancarExcecaoQuandoTipoFreteVazio() {
        TipoFreteInvalidoException exception = assertThrows(
            TipoFreteInvalidoException.class,
            () -> factory.obter("")
        );

        assertEquals("O tipo de frete não pode ser nulo ou vazio", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção quando tipo de frete for apenas espaços")
    void deveLancarExcecaoQuandoTipoFreteApenasEspacos() {
        TipoFreteInvalidoException exception = assertThrows(
            TipoFreteInvalidoException.class,
            () -> factory.obter("   ")
        );

        assertEquals("O tipo de frete não pode ser nulo ou vazio", exception.getMessage());
    }

    @Test
    @DisplayName("Deve lançar exceção quando tipo de frete não existir")
    void deveLancarExcecaoQuandoTipoFreteNaoExistir() {
        TipoFreteInvalidoException exception = assertThrows(
            TipoFreteInvalidoException.class,
            () -> factory.obter("SUPER_RAPIDO")
        );

        assertTrue(exception.getMessage().contains("SUPER_RAPIDO"));
        assertTrue(exception.getMessage().contains("inválido ou não suportado"));
    }

    @Test
    @DisplayName("Deve registrar nova estratégia de frete")
    void deveRegistrarNovaEstrategiaFrete() {
        CalculadoraFrete novaEstrategia = new CalculadoraFrete() {
            @Override
            public double calcular(br.com.logistica.domain.Entrega entrega) {
                return 100.0;
            }

            @Override
            public String getTipoFrete() {
                return "TESTE";
            }

            @Override
            public String getDescricao() {
                return "Frete de teste";
            }
        };

        factory.registrar(novaEstrategia);

        assertTrue(factory.suporta("TESTE"));
        CalculadoraFrete obtida = factory.obter("TESTE");
        assertEquals("TESTE", obtida.getTipoFrete());
    }

    @Test
    @DisplayName("Deve lançar exceção ao registrar calculadora nula")
    void deveLancarExcecaoAoRegistrarCalculadoraNula() {
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> factory.registrar(null)
        );

        assertEquals("A calculadora não pode ser nula", exception.getMessage());
    }

    @Test
    @DisplayName("Deve verificar se suporta tipo de frete válido")
    void deveVerificarSeSuportaTipoFreteValido() {
        assertTrue(factory.suporta("EXPRESSO"));
        assertTrue(factory.suporta("PADRAO"));
        assertTrue(factory.suporta("ECONOMICO"));
        assertTrue(factory.suporta("expresso"));
        assertTrue(factory.suporta("  PADRAO  "));
    }

    @Test
    @DisplayName("Deve verificar que não suporta tipo de frete inválido")
    void deveVerificarQueNaoSuportaTipoFreteInvalido() {
        assertFalse(factory.suporta("INVALIDO"));
        assertFalse(factory.suporta("XYZ"));
        assertFalse(factory.suporta(null));
    }

    @Test
    @DisplayName("Deve listar todos os tipos de frete disponíveis")
    void deveListarTodosTiposFreteDisponiveis() {
        Set<String> tipos = factory.listarTiposDisponiveis();

        assertNotNull(tipos);
        assertEquals(3, tipos.size());
        assertTrue(tipos.contains("EXPRESSO"));
        assertTrue(tipos.contains("PADRAO"));
        assertTrue(tipos.contains("ECONOMICO"));
    }

    @Test
    @DisplayName("Deve permitir sobrescrever estratégia existente")
    void devePermitirSobrescreverEstrategiaExistente() {
        CalculadoraFrete novaEstrategiaExpresso = new CalculadoraFrete() {
            @Override
            public double calcular(br.com.logistica.domain.Entrega entrega) {
                return 999.99;
            }

            @Override
            public String getTipoFrete() {
                return "EXPRESSO";
            }

            @Override
            public String getDescricao() {
                return "Nova implementação de frete expresso";
            }
        };

        factory.registrar(novaEstrategiaExpresso);

        CalculadoraFrete obtida = factory.obter("EXPRESSO");
        assertEquals("Nova implementação de frete expresso", obtida.getDescricao());
    }

    @Test
    @DisplayName("Deve manter independência entre instâncias do factory")
    void deveManterIndependenciaEntreInstanciasFactory() {
        CalculadoraFreteFactory factory1 = new CalculadoraFreteFactory();
        CalculadoraFreteFactory factory2 = new CalculadoraFreteFactory();

        CalculadoraFrete novaEstrategia = new CalculadoraFrete() {
            @Override
            public double calcular(br.com.logistica.domain.Entrega entrega) {
                return 50.0;
            }

            @Override
            public String getTipoFrete() {
                return "CUSTOM";
            }

            @Override
            public String getDescricao() {
                return "Frete customizado";
            }
        };

        factory1.registrar(novaEstrategia);

        assertTrue(factory1.suporta("CUSTOM"));
        assertFalse(factory2.suporta("CUSTOM"));
    }
}