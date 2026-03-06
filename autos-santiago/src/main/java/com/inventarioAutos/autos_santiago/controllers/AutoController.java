package com.inventarioAutos.autos_santiago.controllers;

import com.inventarioAutos.autos_santiago.dto.AutoRequest;
import com.inventarioAutos.autos_santiago.dto.AutoResponse;
import com.inventarioAutos.autos_santiago.mapper.AutoMapper;
import com.inventarioAutos.autos_santiago.model.Auto;
import com.inventarioAutos.autos_santiago.repository.AutoRepository;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/autos")
public class AutoController {

    private final AutoRepository autoRepository;
    private final AutoMapper     autoMapper;

    public AutoController(AutoRepository autoRepository, AutoMapper autoMapper) {
        this.autoRepository = autoRepository;
        this.autoMapper     = autoMapper;
    }


    
    @GetMapping
    public ResponseEntity<List<AutoResponse>> listarAutos() {
        List<Auto> autos = autoRepository.findAll();
        List<AutoResponse> response = autoMapper.toResponseList(autos);
        return ResponseEntity.ok(response);
    }

    @PostMapping
    public ResponseEntity<AutoResponse> insertarAuto(@RequestBody AutoRequest request) {
        Auto auto  = autoMapper.toModel(request);
        int  filas = autoRepository.save(auto);

        if (filas > 0) {
            Auto autoCreado = autoRepository.findLastInserted();
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(autoMapper.toResponse(autoCreado));
        }

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> eliminarAuto(@PathVariable Long id) {
        int filas = autoRepository.deleteById(id);
        if (filas > 0) {
            return ResponseEntity.ok("Auto con ID " + id + " eliminado correctamente.");
        }
        return ResponseEntity
                .status(HttpStatus.NOT_FOUND)
                .body("No se encontró un auto con ID " + id + ".");
    }
}