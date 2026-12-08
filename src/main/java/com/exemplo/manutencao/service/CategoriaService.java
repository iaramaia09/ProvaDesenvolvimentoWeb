package com.exemplo.manutencao.service;

import com.exemplo.manutencao.dto.CategoriaRequest;
import com.exemplo.manutencao.dto.CategoriaResponse;
import com.exemplo.manutencao.entity.Categoria;
import com.exemplo.manutencao.repository.CategoriaRepository;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public CategoriaResponse cadastrar(CategoriaRequest request) {
        Categoria categoria = new Categoria();
        categoria.setNome(request.getNome());
        categoria.setDescricao(request.getDescricao());

        Categoria categoriaSalva = categoriaRepository.save(categoria);
        return converterParaResponse(categoriaSalva);
    }

    public List<CategoriaResponse> listar() {
        List<Categoria> categorias = categoriaRepository.findAll();
        List<CategoriaResponse> respostas = new ArrayList<>();

        for (Categoria categoria : categorias) {
            respostas.add(converterParaResponse(categoria));
        }

        return respostas;
    }

    private CategoriaResponse converterParaResponse(Categoria categoria) {
        return new CategoriaResponse(
                categoria.getId(),
                categoria.getNome(),
                categoria.getDescricao()
        );
    }
}
