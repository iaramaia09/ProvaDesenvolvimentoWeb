package com.exemplo.manutencao.service;

import com.exemplo.manutencao.dto.ChamadoRequest;
import com.exemplo.manutencao.dto.ChamadoResponse;
import com.exemplo.manutencao.dto.ChamadoUpdateRequest;
import com.exemplo.manutencao.dto.CategoriaResumoResponse;
import com.exemplo.manutencao.entity.Categoria;
import com.exemplo.manutencao.entity.Chamado;
import com.exemplo.manutencao.exception.RecursoNaoEncontradoException;
import com.exemplo.manutencao.repository.CategoriaRepository;
import com.exemplo.manutencao.repository.ChamadoRepository;
import com.exemplo.manutencao.enums.StatusChamado;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;

@Service
public class ChamadoService {

    private final ChamadoRepository chamadoRepository;
    private final CategoriaRepository categoriaRepository;

    public ChamadoService(ChamadoRepository chamadoRepository,
                          CategoriaRepository categoriaRepository) {
        this.chamadoRepository = chamadoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public ChamadoResponse cadastrar(ChamadoRequest request) {
        // primeiro verifica se a categoria existe antes de cadastrar o chamado
        Categoria categoria = buscarCategoria(request.getCategoriaId());

        Chamado chamado = new Chamado();
        chamado.setTitulo(request.getTitulo());
        chamado.setDescricao(request.getDescricao());
        chamado.setLocal(request.getLocal());
        chamado.setPrioridade(request.getPrioridade());
        chamado.setStatus(StatusChamado.ABERTO);
        chamado.setDataAbertura(LocalDateTime.now());
        chamado.setCategoria(categoria);

        Chamado chamadoSalvo = chamadoRepository.save(chamado);
        return converterParaResponse(chamadoSalvo);
    }

    public List<ChamadoResponse> listar() {
        List<Chamado> chamados = chamadoRepository.findAll();
        List<ChamadoResponse> respostas = new ArrayList<>();

        for (Chamado chamado : chamados) {
            respostas.add(converterParaResponse(chamado));
        }

        return respostas;
    }

    public ChamadoResponse buscarPorId(Long id) {
        // aqui busca o chamado pelo id, se não existir retorna 404
        Chamado chamado = buscarChamado(id);
        return converterParaResponse(chamado);
    }

    public ChamadoResponse atualizar(Long id, ChamadoUpdateRequest request) {
        Chamado chamado = buscarChamado(id);
        Categoria categoria = buscarCategoria(request.getCategoriaId());

        chamado.setTitulo(request.getTitulo());
        chamado.setDescricao(request.getDescricao());
        chamado.setLocal(request.getLocal());
        chamado.setPrioridade(request.getPrioridade());
        chamado.setStatus(request.getStatus());
        chamado.setCategoria(categoria);
        // o identificador e a data de abertura são preservados pela entidade

        Chamado chamadoAtualizado = chamadoRepository.save(chamado);
        return converterParaResponse(chamadoAtualizado);
    }

    public void excluir(Long id) {
        // verifica se o chamado existe antes de excluir
        Chamado chamado = buscarChamado(id);
        chamadoRepository.delete(chamado);
    }

    private Chamado buscarChamado(Long id) {
        Optional<Chamado> chamado = chamadoRepository.findById(id);
        if (chamado.isEmpty()) {
            throw new RecursoNaoEncontradoException("Chamado não encontrado.");
        }
        return chamado.get();
    }

    private Categoria buscarCategoria(Long id) {
        Optional<Categoria> categoria = categoriaRepository.findById(id);
        if (categoria.isEmpty()) {
            throw new RecursoNaoEncontradoException("Categoria não encontrada.");
        }
        return categoria.get();
    }

    private ChamadoResponse converterParaResponse(Chamado chamado) {
        ChamadoResponse resposta = new ChamadoResponse();
        resposta.setId(chamado.getId());
        resposta.setTitulo(chamado.getTitulo());
        resposta.setDescricao(chamado.getDescricao());
        resposta.setLocal(chamado.getLocal());
        resposta.setPrioridade(chamado.getPrioridade());
        resposta.setStatus(chamado.getStatus());
        resposta.setDataAbertura(chamado.getDataAbertura());

        // retorna somente os dados da categoria que precisamos na resposta
        CategoriaResumoResponse categoria = new CategoriaResumoResponse(
                chamado.getCategoria().getId(),
                chamado.getCategoria().getNome()
        );
        resposta.setCategoria(categoria);
        return resposta;
    }
}
