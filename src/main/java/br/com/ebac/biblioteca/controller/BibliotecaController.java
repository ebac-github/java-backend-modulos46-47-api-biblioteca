package br.com.ebac.biblioteca.controller;

import br.com.ebac.biblioteca.dto.AutorDTO;
import br.com.ebac.biblioteca.dto.LivroRequestDTO;
import br.com.ebac.biblioteca.dto.LivroResponseDTO;
import br.com.ebac.biblioteca.service.BibliotecaService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;

@RestController
@RequestMapping("/api/biblioteca")
public class BibliotecaController {
    private final BibliotecaService bibliotecaService;

    public BibliotecaController(BibliotecaService bibliotecaService) {
        this.bibliotecaService = bibliotecaService;
    }

    @GetMapping("/livros/page")
    public ResponseEntity<Page<LivroResponseDTO>> buscarTodosOsLivrosPage(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "titulo") String ordenar
    ) {
        return ResponseEntity.ok(bibliotecaService.buscarTodosOsLivrosPage(page, size, ordenar));
    }

    @GetMapping("/livros")
    public ResponseEntity<List<LivroResponseDTO>> buscarTodosOsLivros() {
        return ResponseEntity.ok(bibliotecaService.buscarTodosOsLivros());
    }

    @GetMapping("/livros/{id}")
    public ResponseEntity<LivroResponseDTO> buscarLivroPorId(@PathVariable Long id) {
        return ResponseEntity.ok(bibliotecaService.buscarLivroPorId(id));
    }

    @GetMapping("/autores")
    public ResponseEntity<List<AutorDTO>> buscarTodosOsAutores() {
        return ResponseEntity.ok(bibliotecaService.buscarTodosOsAutore());
    }

    @GetMapping("/autores/{id}")
    public ResponseEntity<AutorDTO> buscarAutorPorId(@PathVariable Long id) {
        return ResponseEntity.ok(bibliotecaService.buscarAutorPorId(id));
    }

    @PostMapping("/autores")
    public ResponseEntity<AutorDTO> criarAutor(@RequestBody AutorDTO autor) throws URISyntaxException {
        AutorDTO autorDTO = bibliotecaService.criarAutor(autor);
        return ResponseEntity.created(new URI("/api/biblioteca/autores/" + autorDTO.getId())).body(autorDTO);
    }

    @PostMapping("/livros")
    public ResponseEntity<LivroResponseDTO> criarLivro(@RequestBody LivroRequestDTO livro) throws URISyntaxException {
        LivroResponseDTO livroCriado = bibliotecaService.criarLivro(livro);
        return ResponseEntity.created(new URI("/api/biblioteca/livros/" + livroCriado.getId())).body(livroCriado);
    }

    @DeleteMapping("/livros/{id}")
    public ResponseEntity<Void> deletarLivro(@PathVariable Long id) {
        bibliotecaService.deletarLivro(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/autores/{id}")
    public ResponseEntity<Void> deletarAutor(@PathVariable Long id) {
        bibliotecaService.deletarAutor(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/livros/procurar")
    public ResponseEntity<List<LivroResponseDTO>> procurarLivrosPorTitulo(@RequestParam String titulo) {
        return ResponseEntity.ok(bibliotecaService.procurarLivrosPorTitulo(titulo));
    }

    @GetMapping("/livros/categoria")
    public ResponseEntity<List<LivroResponseDTO>> buscarLivrosPorNomeDaCategoria(@RequestParam String nome) {
        return ResponseEntity.ok(bibliotecaService.buscarLivrosPorNomeDaCategoria(nome));
    }
}
