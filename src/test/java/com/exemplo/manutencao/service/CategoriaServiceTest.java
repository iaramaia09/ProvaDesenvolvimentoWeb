package com.exemplo.manutencao.service;

import com.exemplo.manutencao.dto.CategoriaRequest;
import com.exemplo.manutencao.dto.CategoriaResponse;
import com.exemplo.manutencao.entity.Categoria;
import com.exemplo.manutencao.repository.CategoriaRepository;
import java.util.Collections;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class CategoriaServiceTest {

    @Mock
    private CategoriaRepository categoriaRepository;

    @InjectMocks
    private CategoriaService categoriaService;

    @Test
    void deveCadastrarCategoria() {
        CategoriaRequest request = new CategoriaRequest();
        request.setNome("Equipamentos");
        request.setDescricao("Computadores e perifericos");

        Categoria categoriaSalva = new Categoria();
        categoriaSalva.setNome("Equipamentos");
        categoriaSalva.setDescricao("Computadores e perifericos");
        categoriaSalva.setId(1L);
        when(categoriaRepository.save(any(Categoria.class))).thenReturn(categoriaSalva);

        CategoriaResponse resposta = categoriaService.cadastrar(request);

        assertEquals(1L, resposta.getId());
        assertEquals("Equipamentos", resposta.getNome());
    }

    @Test
    void deveListarCategorias() {
        Categoria categoria = new Categoria();
        categoria.setNome("Elétrica");
        categoria.setDescricao("Instalações elétricas");
        categoria.setId(2L);
        when(categoriaRepository.findAll()).thenReturn(List.of(categoria));

        assertEquals(1, categoriaService.listar().size());
    }

    @Test
    void deveRetornarListaVazia() {
        when(categoriaRepository.findAll()).thenReturn(Collections.emptyList());
        assertTrue(categoriaService.listar().isEmpty());
    }
}
