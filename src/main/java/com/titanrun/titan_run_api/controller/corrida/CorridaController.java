package com.titanrun.titan_run_api.controller.corrida;

import com.titanrun.titan_run_api.dto.corrida.CorridaResponseDTO;
import com.titanrun.titan_run_api.dto.corrida.CorridaCreateDTO;
import com.titanrun.titan_run_api.dto.corrida.CorridaUpdateDTO;
import com.titanrun.titan_run_api.service.corrida.CorridaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/corridas")
public class CorridaController {

    private final CorridaService service;
    public CorridaController(CorridaService service){
        this.service = service;
    }

    //POST
    @PostMapping
    public ResponseEntity<CorridaResponseDTO> criar(@RequestBody CorridaCreateDTO dto){
        CorridaResponseDTO corridaCriada = service.criarCorrida(dto);

        return ResponseEntity.status(HttpStatus.CREATED).body(corridaCriada);
    }

    //Listar minhas corridas
    @GetMapping
    public List<CorridaResponseDTO> listarMinhasCorridas(){
        return service.listarMinhasCorridas();
    }

    //Atualizar corrida
    @PutMapping("/{id}")
    public ResponseEntity<CorridaResponseDTO> atualizar(
            @PathVariable Long id, 
            @RequestBody CorridaUpdateDTO dto) {

        CorridaResponseDTO corridaAtualizada = service.atualizaCorrida(id, dto);
        return ResponseEntity.ok(corridaAtualizada);
    }
}
