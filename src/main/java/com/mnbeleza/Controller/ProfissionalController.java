package com.mnbeleza.Controller;

import com.mnbeleza.Controller.Dto.ProfissionalDto;
import com.mnbeleza.Model.Profissional;
import com.mnbeleza.Service.ProfissionalService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/profissionais")
public class ProfissionalController {

    @Autowired
    private ProfissionalService profissionalService;

    @PostMapping("/cadastro")
    public ResponseEntity<Profissional> cadastrarProfissional(@RequestBody @Valid ProfissionalDto profissionalDto) {
        return profissionalService.salvarProfissional(profissionalDto);
    }

    @GetMapping
    public List<Profissional> listaTodos() {
        return profissionalService.verTodosProfissionais();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Profissional> listarPorId(@PathVariable Long id) {
        Optional<Profissional> profissional = profissionalService.listarPorId(id);

        return profissional
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletarPorId(@PathVariable Long id){
        profissionalService.deletarProfissional(id);
        return ResponseEntity.ok().build();
    }
}
