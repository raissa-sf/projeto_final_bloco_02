package com.generation.projeto_final_bloco_02.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.generation.projeto_final_bloco_02.model.Categoria;
import com.generation.projeto_final_bloco_02.service.CategoriaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/categorias")
@CrossOrigin(origins = "*", allowedHeaders = "*")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    public ResponseEntity<List<Categoria>> buscarTodas() {
        return ResponseEntity.ok(categoriaService.buscarTodas());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Categoria> buscarPorId(@PathVariable Long id) {
        Optional<Categoria> categoria = categoriaService.buscarPorId(id);

        if (categoria.isPresent())
            return ResponseEntity.ok(categoria.get());

        return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
    }

    @GetMapping("/nome/{nome}")
    public ResponseEntity<List<Categoria>> buscarPorNome(@PathVariable String nome) {
        return ResponseEntity.ok(categoriaService.buscarPorNome(nome));
    }

    @PostMapping("/cadastrar")
    public ResponseEntity<Categoria> salvar(@Valid @RequestBody Categoria categoria) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(categoriaService.salvar(categoria));
    }

    @PutMapping("/atualizar")
    public ResponseEntity<Categoria> atualizar(@Valid @RequestBody Categoria categoria) {

        if (categoria.getId() == null || !categoriaService.existePorId(categoria.getId()))
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();

        return ResponseEntity.ok(categoriaService.atualizar(categoria));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {

        if (!categoriaService.existePorId(id))
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();

        categoriaService.deletarPorId(id);
        return ResponseEntity.noContent().build();
    }
}