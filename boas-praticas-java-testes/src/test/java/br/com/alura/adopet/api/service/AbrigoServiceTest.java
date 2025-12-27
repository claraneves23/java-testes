package br.com.alura.adopet.api.service;

import br.com.alura.adopet.api.dto.CadastroAbrigoDto;
import br.com.alura.adopet.api.exception.ValidacaoException;
import br.com.alura.adopet.api.model.Abrigo;
import br.com.alura.adopet.api.repository.AbrigoRepository;
import br.com.alura.adopet.api.repository.PetRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.mockito.BDDMockito;
import org.mockito.InjectMocks;
import org.mockito.Mock;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.BDDMockito.given;
import static org.mockito.BDDMockito.then;


class AbrigoServiceTest {

    @InjectMocks
    private AbrigoService service;

    @Mock
    private AbrigoRepository repository;

    @Mock
    private Abrigo abrigo;

    @Mock
    private PetRepository petRepository;

    @Mock
    private CadastroAbrigoDto dto;

    @Test
    void deveriaChamarListaDeTodosOsAbrigos(){
        service.listar();

        then(repository).should().findAll();
    }

//    public void cadatrar(CadastroAbrigoDto dto) {
//        boolean jaCadastrado = abrigoRepository.existsByNomeOrTelefoneOrEmail(dto.nome(), dto.telefone(), dto.email());
//
//        if (jaCadastrado) {
//            throw new ValidacaoException("Dados já cadastrados para outro abrigo!");
//        }
//
//        abrigoRepository.save(new Abrigo(dto));
//    }

    @Test
    void deveriaCadastrarAbrigo(){
        service.cadatrar(dto);

        then(repository).should().save(new Abrigo(dto));

    }

    @Test
    void deveriaChamarListaDePetsDoAbrigoAtravesDoNome(){
        //Arrange
        String nome = "Miau";
        given(repository.findByNome(nome)).willReturn(Optional.of(abrigo));

        service.listarPetsDoAbrigo(nome);

        then(petRepository).should().findByAbrigo(abrigo);

    }





}