package com.example.produtocategoriaapi.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.produtocategoriaapi.dto.CategoriaRequestDTO;
import com.example.produtocategoriaapi.dto.CategoriaResponseDTO;
import com.example.produtocategoriaapi.exception.ResourceNotFoundException;
import com.example.produtocategoriaapi.model.Categoria;
import com.example.produtocategoriaapi.repository.CategoriaRepository;
import com.example.produtocategoriaapi.repository.ProdutoRepository;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;
    private final ProdutoRepository produtoRepository;

    public CategoriaService(CategoriaRepository categoriaRepository, ProdutoRepository produtoRepository) {
        this.categoriaRepository = categoriaRepository;
        this.produtoRepository = produtoRepository;
    }

    public List<CategoriaResponseDTO> listarTodas() {
        return categoriaRepository.findAll().stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public CategoriaResponseDTO buscarPorId(Long id) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada: " + id));
        return toResponseDTO(categoria);
    }

    public CategoriaResponseDTO criar(CategoriaRequestDTO dto) {
        Categoria categoria = new Categoria(dto.getNome(), dto.getDescricao());
        return toResponseDTO(categoriaRepository.save(categoria));
    }

    public CategoriaResponseDTO atualizar(Long id, CategoriaRequestDTO dto) {
        Categoria categoria = categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada: " + id));
        categoria.setNome(dto.getNome());
        categoria.setDescricao(dto.getDescricao());
        return toResponseDTO(categoriaRepository.save(categoria));
    }

    public void deletar(Long id) {
        if (!categoriaRepository.existsById(id)) {
            throw new ResourceNotFoundException("Categoria não encontrada: " + id);
        }
        categoriaRepository.deleteById(id);
    }

    private CategoriaResponseDTO toResponseDTO(Categoria c) {
        Long quantidade = produtoRepository.countByCategoriaId(c.getId());
        return new CategoriaResponseDTO(c.getId(), c.getNome(), c.getDescricao(), quantidade.intValue());
    }
}