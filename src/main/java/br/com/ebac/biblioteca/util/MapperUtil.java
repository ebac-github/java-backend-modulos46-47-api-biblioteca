package br.com.ebac.biblioteca.util;

import br.com.ebac.biblioteca.dto.AutorDTO;
import br.com.ebac.biblioteca.dto.CategoriaDTO;
import br.com.ebac.biblioteca.dto.LivroDTO;
import br.com.ebac.biblioteca.dto.LivroRequestDTO;
import br.com.ebac.biblioteca.dto.LivroResponseDTO;
import br.com.ebac.biblioteca.model.Autor;
import br.com.ebac.biblioteca.model.Categoria;
import br.com.ebac.biblioteca.model.Livro;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class MapperUtil {

    private MapperUtil() {}

    public static Livro converterLivroRequestDtoParaLivro(LivroRequestDTO livroRequestDto, Autor autor, List<Categoria> categorias) {
        Livro livro = new Livro();
        livro.setTitulo(livroRequestDto.getTitulo());
        livro.setAutor(autor);
        categorias.forEach(livro::adicionarCategoria);
        return livro;
    }

    public static LivroResponseDTO converterLivroParaLivroResponseDto(Livro livro) {
        LivroResponseDTO livroResponseDto = new LivroResponseDTO();
        livroResponseDto.setId(livro.getId());
        livroResponseDto.setTitulo(livro.getTitulo());

        AutorDTO autorDto = new AutorDTO();
        autorDto.setId(livro.getAutor().getId());
        autorDto.setNome(livro.getAutor().getNome());
        livroResponseDto.setAutor(autorDto);

        List<CategoriaDTO> categoriasDto = new ArrayList<>();

        livro.getCategorias().forEach(l -> {

            CategoriaDTO categoriaDto = new CategoriaDTO();

            categoriaDto.setId(l.getId());
            categoriaDto.setNome(l.getNome());

            categoriasDto.add(categoriaDto);

        });

        livroResponseDto.setCategorias(categoriasDto);

        return livroResponseDto;
    }

    public static LivroDTO converterLivroParaLivroDto(Livro livro) {
        LivroDTO livroDto = new LivroDTO();
        livroDto.setId(livro.getId());
        livroDto.setTitulo(livro.getTitulo());

        return livroDto;
    }

    public static AutorDTO converterAutorParaAutorDto(Autor autor) {
        AutorDTO autorDto = new AutorDTO();
        autorDto.setId(autor.getId());
        autorDto.setNome(autor.getNome());
        autorDto.setLivros(
                autor.getLivros().stream()
                        .map(MapperUtil::converterLivroParaLivroDto)
                        .toList()
        );

        return autorDto;
    }

}
