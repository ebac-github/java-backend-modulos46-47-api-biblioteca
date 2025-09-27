package br.com.ebac.biblioteca.service;

import br.com.ebac.biblioteca.dto.AutorDTO;
import br.com.ebac.biblioteca.dto.CategoriaDTO;
import br.com.ebac.biblioteca.dto.LivroRequestDTO;
import br.com.ebac.biblioteca.dto.LivroResponseDTO;
import br.com.ebac.biblioteca.exception.AutorNaoEncontradoException;
import br.com.ebac.biblioteca.exception.CategoriaNaoEncontradaException;
import br.com.ebac.biblioteca.exception.LivroNaoEncontradoException;
import br.com.ebac.biblioteca.model.Autor;
import br.com.ebac.biblioteca.model.Categoria;
import br.com.ebac.biblioteca.model.Livro;
import br.com.ebac.biblioteca.repository.AutorRepository;
import br.com.ebac.biblioteca.repository.CategoriaRepository;
import br.com.ebac.biblioteca.repository.LivroRepository;
import br.com.ebac.biblioteca.util.MapperUtil;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class BibliotecaService {
    private final LivroRepository livroRepository;
    private final AutorRepository autorRepository;
    private final CategoriaRepository categoriaRepository;

    public BibliotecaService(LivroRepository livroRepository,
                             AutorRepository autorRepository,
                             CategoriaRepository categoriaRepository) {
        this.livroRepository = livroRepository;
        this.autorRepository = autorRepository;
        this.categoriaRepository = categoriaRepository;
    }

    public Page<LivroResponseDTO> buscarTodosOsLivrosPage(int page, int size, String ordenar) {
        Pageable pageable = PageRequest.of(page, size, Sort.by(ordenar));

        Page<Livro> livros = livroRepository.findAll(pageable);
        if (livros.isEmpty()) {
            throw new LivroNaoEncontradoException("Nenhum livro encontrado!");
        }

        return livros.map(MapperUtil::converterLivroParaLivroResponseDto);
    }

    public List<LivroResponseDTO> buscarTodosOsLivros() {
        List<Livro> livros = livroRepository.findAll();
        if (livros.isEmpty()) {
            throw new LivroNaoEncontradoException("Nenhum livro encontrado!");
        }

        return livros.stream().map(MapperUtil::converterLivroParaLivroResponseDto).toList();
    }

    public LivroResponseDTO buscarLivroPorId(Long id) {
        Optional<Livro> livro = livroRepository.findById(id);
        if (livro.isEmpty()) {
            throw new LivroNaoEncontradoException("Livro não encontrado com Id: " + id);
        }

        return MapperUtil.converterLivroParaLivroResponseDto(livro.get());
    }

    public List<AutorDTO> buscarTodosOsAutore() {
        List<Autor> autores = autorRepository.findAll();
        if (autores.isEmpty()) {
            throw new AutorNaoEncontradoException("Nenhum autor encontrado!");
        }

        return autores.stream().map(MapperUtil::converterAutorParaAutorDto).toList();
    }

    public AutorDTO buscarAutorPorId(Long id) {
        Optional<Autor> autor = autorRepository.findById(id);
        if (autor.isEmpty()) {
            throw new AutorNaoEncontradoException("Autor não encontrado com Id: " + id);
        }

        return MapperUtil.converterAutorParaAutorDto(autor.get());
    }

    public AutorDTO criarAutor(AutorDTO dto) {
        Autor autor = new Autor();
        autor.setNome(dto.getNome());
        return MapperUtil.converterAutorParaAutorDto(autorRepository.save(autor));
    }

    public LivroResponseDTO criarLivro(LivroRequestDTO dto) {
        Autor autor = buscarOuCriarAutor(dto.getAutor());

        List<Categoria> categorias = Optional.ofNullable(dto.getCategorias())
                .orElse(List.of())
                .stream()
                .map(this::buscarOuCriarCategoria)
                .collect(Collectors.toList());

        Livro livro = MapperUtil.converterLivroRequestDtoParaLivro(dto, autor, categorias);
        Livro livroCriado = livroRepository.save(livro);

        return MapperUtil.converterLivroParaLivroResponseDto(livroCriado);
    }


    public void deletarLivro(Long id) {
        Optional<Livro> livro = livroRepository.findById(id);
        if (livro.isEmpty()) {
            throw new LivroNaoEncontradoException("Livro não encontrado com Id: " + id);
        }

        livroRepository.deleteById(id);
    }

    public void deletarAutor(Long id) {
        Optional<Autor> autor = autorRepository.findById(id);
        if (autor.isEmpty()) {
            throw new LivroNaoEncontradoException("Autor não encontrado com Id: " + id);
        }

        autorRepository.deleteById(id);
    }

    private Autor buscarOuCriarAutor(AutorDTO autorDTO) {
        if (autorDTO.getId() != null) {
            return autorRepository.findById(autorDTO.getId())
                    .orElseThrow(() -> new AutorNaoEncontradoException("Autor não encontrado com Id: " + autorDTO.getId()));
        }

        return autorRepository.save(new Autor(autorDTO.getNome()));
    }

    private Categoria buscarOuCriarCategoria(CategoriaDTO categoriaDTO) {
        if (categoriaDTO.getId() != null) {
            return categoriaRepository.findById(categoriaDTO.getId())
                    .orElseThrow(() -> new CategoriaNaoEncontradaException(categoriaDTO.getId()));
        }

        return categoriaRepository.save(new Categoria(categoriaDTO.getNome()));
    }

    @Transactional(readOnly = true)
    public List<LivroResponseDTO> procurarLivrosPorTitulo(String titulo) {
        List<Livro> livros = livroRepository.procurarLivrosPorTitulo(titulo);
        if (livros.isEmpty()) {
            throw new LivroNaoEncontradoException("Nenhum livro encontrado com o título: " + titulo);
        }

        return livros.stream().map(MapperUtil::converterLivroParaLivroResponseDto).toList();
    }

    @Transactional(readOnly = true)
    public List<LivroResponseDTO> buscarLivrosPorNomeDaCategoria(String nomeCategoria) {
        List<Livro> livros = livroRepository.buscarLivrosPorNomeDaCategoria(nomeCategoria);
        if (livros.isEmpty()) {
            throw new LivroNaoEncontradoException("Nenhum livro encontrado com a categoria: " + nomeCategoria);
        }

        return livros.stream().map(MapperUtil::converterLivroParaLivroResponseDto).toList();
    }

}
