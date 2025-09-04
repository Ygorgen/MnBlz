package com.mnbeleza.Service;

import com.mnbeleza.Controller.Dto.ProfissionalDto;
import com.mnbeleza.Controller.Exceptions.OperacaoNaoPermitidaException;
import com.mnbeleza.Controller.Exceptions.RegistroDuplicadoException;
import com.mnbeleza.Controller.Mappers.ProfissionalMapper;
import com.mnbeleza.Model.Profissional;
import com.mnbeleza.Repository.ProfissionalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class ProfissionalService {

    @Autowired
    private ProfissionalRepository profissionalRepository;

    @Autowired
    private ProfissionalMapper mapper;

    public ResponseEntity<Profissional> salvarProfissional(ProfissionalDto profissionalDto){
        Profissional profissional = mapper.toEntity(profissionalDto);

        Optional<Profissional> profissionalExistente = profissionalRepository.findByNomeIgnoreCase(profissional.getNome());

        if (profissionalExistente.isPresent()){
            throw new RegistroDuplicadoException("Profissional já cadastrado!");
        }

        Profissional profissionalSalvo = profissionalRepository.save(profissional);
        return ResponseEntity.status(HttpStatus.CREATED).body(profissionalSalvo);

    }

    public List<Profissional> verTodosProfissionais(){
        return profissionalRepository.findAll();
    }

    public Optional<Profissional> listarPorId(Long id){
        return profissionalRepository.findById(id);
    }

    public ResponseEntity<Profissional>atualizarProfissional(ProfissionalDto profissionalDto){

        Optional<Profissional> optProfissional = profissionalRepository.findById(profissionalDto.id());

        if (optProfissional.isEmpty()){

            throw new OperacaoNaoPermitidaException("Dados do profissional não pode ser atualizado!");
        }

        Profissional profissionalExistente = optProfissional.get();

        profissionalExistente.setNome(profissionalDto.nome());
        profissionalExistente.setTelefone(profissionalDto.telefone());

        return ResponseEntity.ok(profissionalRepository.save(profissionalExistente));

    }

    public void deletarProfissional(Long id){
        Optional <Profissional> profissional = profissionalRepository.findById(id);

        if(profissional.isEmpty()){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND,"Profissional não encontrado!");
        }
        profissionalRepository.delete(profissional.get());
    }
}
