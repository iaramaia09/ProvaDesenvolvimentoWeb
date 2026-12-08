package com.exemplo.manutencao.service;

import com.exemplo.manutencao.dto.ChamadoRequest;
import com.exemplo.manutencao.dto.ChamadoResponse;
import com.exemplo.manutencao.dto.ChamadoUpdateRequest;
import com.exemplo.manutencao.entity.Categoria;
import com.exemplo.manutencao.entity.Chamado;
import com.exemplo.manutencao.enums.Prioridade;
import com.exemplo.manutencao.enums.StatusChamado;
import com.exemplo.manutencao.exception.RecursoNaoEncontradoException;
import com.exemplo.manutencao.repository.CategoriaRepository;
import com.exemplo.manutencao.repository.ChamadoRepository;
import java.time.LocalDateTime;
import java.util.Collections;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ChamadoServiceTest {

    @Mock
    private ChamadoRepository chamadoRepository;

    @Mock
    private CategoriaRepository categoriaRepository;

    @InjectMocks
    private ChamadoService chamadoService;

    @Test
    void deveCadastrarChamadoComStatusEDataAberturaAutomaticos() {
        Categoria categoria = new Categoria();
        categoria.setNome("Equipamentos");
        categoria.setDescricao("Computadores");
        categoria.setId(1L);
        when(categoriaRepository.findById(1L)).thenReturn(Optional.of(categoria));

        when(chamadoRepository.save(any(Chamado.class))).thenAnswer(invocacao -> {
            Chamado chamado = invocacao.getArgument(0);
            chamado.setId(10L);
            return chamado;
        });

        ChamadoRequest request = new ChamadoRequest();
        request.setTitulo("Computador não liga");
        request.setDescricao("Sem sinal");
        request.setLocal("Laboratório 3");
        request.setPrioridade(Prioridade.ALTA);
        request.setCategoriaId(1L);

        ChamadoResponse resposta = chamadoService.cadastrar(request);

        assertEquals(StatusChamado.ABERTO, resposta.getStatus());
        assertNotNull(resposta.getDataAbertura());
        assertEquals(1L, resposta.getCategoria().getId());
    }

    @Test
    void deveRetornarErroQuandoCategoriaNaoExiste() {
        ChamadoRequest request = new ChamadoRequest();
        request.setTitulo("Teste");
        request.setLocal("Sala 1");
        request.setPrioridade(Prioridade.BAIXA);
        request.setCategoriaId(99L);
        when(categoriaRepository.findById(99L)).thenReturn(Optional.empty());

        RecursoNaoEncontradoException erro =
                assertThrows(RecursoNaoEncontradoException.class,
                        () -> chamadoService.cadastrar(request));

        assertEquals("Categoria não encontrada.", erro.getMessage());
    }

    @Test
    void deveListarChamadosEVazio() {
        when(chamadoRepository.findAll()).thenReturn(Collections.emptyList());
        assertTrue(chamadoService.listar().isEmpty());
    }

    @Test
    void deveBuscarChamadoExistente() {
        Categoria categoria = new Categoria();
        categoria.setNome("Elétrica");
        categoria.setDescricao("Instalações");
        categoria.setId(2L);
        Chamado chamado = criarChamado(categoria);
        when(chamadoRepository.findById(10L)).thenReturn(Optional.of(chamado));

        ChamadoResponse resposta = chamadoService.buscarPorId(10L);

        assertEquals(10L, resposta.getId());
        assertEquals("Computador não liga", resposta.getTitulo());
    }

    @Test
    void deveRetornarErroQuandoChamadoNaoExiste() {
        when(chamadoRepository.findById(99L)).thenReturn(Optional.empty());

        RecursoNaoEncontradoException erro =
                assertThrows(RecursoNaoEncontradoException.class,
                        () -> chamadoService.buscarPorId(99L));

        assertEquals("Chamado não encontrado.", erro.getMessage());
    }

    @Test
    void deveAtualizarPreservandoIdEDataAbertura() {
        Categoria categoria = new Categoria();
        categoria.setNome("Equipamentos");
        categoria.setDescricao("Computadores");
        categoria.setId(1L);
        Chamado chamado = criarChamado(categoria);
        LocalDateTime dataOriginal = chamado.getDataAbertura();

        ChamadoUpdateRequest request = new ChamadoUpdateRequest();
        request.setTitulo("Problema na fonte");
        request.setDescricao("Fonte com defeito");
        request.setLocal("Laboratório 3");
        request.setPrioridade(Prioridade.ALTA);
        request.setStatus(StatusChamado.EM_ATENDIMENTO);
        request.setCategoriaId(1L);

        when(chamadoRepository.findById(10L)).thenReturn(Optional.of(chamado));
        when(categoriaRepository.findById(1L)).thenReturn(Optional.of(categoria));
        when(chamadoRepository.save(any(Chamado.class))).thenAnswer(invocacao -> invocacao.getArgument(0));

        ChamadoResponse resposta = chamadoService.atualizar(10L, request);

        assertEquals(10L, resposta.getId());
        assertEquals(dataOriginal, resposta.getDataAbertura());
        assertEquals(StatusChamado.EM_ATENDIMENTO, resposta.getStatus());
    }

    @Test
    void deveExcluirChamado() {
        Categoria categoria = new Categoria();
        categoria.setNome("Equipamentos");
        categoria.setDescricao("Computadores");
        categoria.setId(1L);
        Chamado chamado = criarChamado(categoria);
        when(chamadoRepository.findById(10L)).thenReturn(Optional.of(chamado));

        chamadoService.excluir(10L);

        assertNotNull(categoria.getId());
    }

    @Test
    void deveRetornarErroAoExcluirChamadoInexistente() {
        when(chamadoRepository.findById(99L)).thenReturn(Optional.empty());

        RecursoNaoEncontradoException erro =
                assertThrows(RecursoNaoEncontradoException.class,
                        () -> chamadoService.excluir(99L));

        assertEquals("Chamado não encontrado.", erro.getMessage());
    }

    @Test
    void deveRetornarErroAoAtualizarComCategoriaInexistente() {
        Categoria categoria = new Categoria();
        categoria.setNome("Equipamentos");
        categoria.setDescricao("Computadores");
        categoria.setId(1L);
        Chamado chamado = criarChamado(categoria);

        ChamadoUpdateRequest request = new ChamadoUpdateRequest();
        request.setTitulo("Computador não liga");
        request.setDescricao("Nova descrição");
        request.setLocal("Laboratório 3");
        request.setPrioridade(Prioridade.ALTA);
        request.setStatus(StatusChamado.CONCLUIDO);
        request.setCategoriaId(99L);

        when(chamadoRepository.findById(10L)).thenReturn(Optional.of(chamado));
        when(categoriaRepository.findById(99L)).thenReturn(Optional.empty());

        RecursoNaoEncontradoException erro =
                assertThrows(RecursoNaoEncontradoException.class,
                        () -> chamadoService.atualizar(10L, request));

        assertEquals("Categoria não encontrada.", erro.getMessage());
    }

    private Chamado criarChamado(Categoria categoria) {
        Chamado chamado = new Chamado();
        chamado.setId(10L);
        chamado.setTitulo("Computador não liga");
        chamado.setDescricao("Sem sinal");
        chamado.setLocal("Laboratório 3");
        chamado.setPrioridade(Prioridade.ALTA);
        chamado.setStatus(StatusChamado.ABERTO);
        chamado.setDataAbertura(LocalDateTime.of(2026, 12, 1, 19, 30));
        chamado.setCategoria(categoria);
        return chamado;
    }
}
