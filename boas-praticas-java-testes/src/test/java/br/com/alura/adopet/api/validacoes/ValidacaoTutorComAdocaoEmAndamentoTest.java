package br.com.alura.adopet.api.validacoes;

import br.com.alura.adopet.api.dto.SolicitacaoAdocaoDto;
import br.com.alura.adopet.api.exception.ValidacaoException;
import br.com.alura.adopet.api.model.Adocao;
import br.com.alura.adopet.api.model.Pet;
import br.com.alura.adopet.api.model.StatusAdocao;
import br.com.alura.adopet.api.model.Tutor;
import br.com.alura.adopet.api.repository.AdocaoRepository;
import br.com.alura.adopet.api.repository.TutorRepository;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.BDDMockito;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Spy;
import org.mockito.junit.jupiter.MockitoExtension;


import java.util.ArrayList;
import java.util.List;


@ExtendWith(MockitoExtension.class)
class ValidacaoTutorComAdocaoEmAndamentoTest {


    @InjectMocks
    private ValidacaoTutorComAdocaoEmAndamento validacao;

    @Mock
    private AdocaoRepository adocaoRepository;

    @Mock
    private TutorRepository tutorRepository;

   @Mock
   private SolicitacaoAdocaoDto dto;

   @Mock
   private Pet pet;

   @Spy
   private Adocao adocao;

   @Mock
   private Tutor tutor;

   @Spy
   private List<Adocao> adocoes = new ArrayList<>();


   @Test
    void deveriaPermitirSolicitacaoDeAdocaoTutorSemAdocaoEmAndamento(){

       adocao = new Adocao(tutor, pet, "Motivo qualquer");
       adocao.marcarComoAprovada();
       adocoes.add(adocao);

       BDDMockito.given(tutorRepository.getReferenceById(dto.idTutor())).willReturn(tutor);
       BDDMockito.given(adocaoRepository.findAll()).willReturn(adocoes);

       Assertions.assertDoesNotThrow(() -> validacao.validar(dto));


   }

   @Test
    void naoDeveriaPermitirSolitacaoDeAdocaoTutorComAdocaoEmAndamento(){

       adocao = new Adocao(tutor, pet, "Motivo qualquer");
       adocoes.add(adocao);

       BDDMockito.given(tutorRepository.getReferenceById(dto.idTutor())).willReturn(tutor);
       BDDMockito.given(adocaoRepository.findAll()).willReturn(adocoes);

       Assertions.assertThrows(ValidacaoException.class, () -> validacao.validar(dto));

   }








}