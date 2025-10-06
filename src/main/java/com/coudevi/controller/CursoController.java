package com.coudevi.controller;

import com.coudevi.dto.CursoRequest;
import com.coudevi.dto.CursoResponse;
import com.coudevi.service.CursoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/curso")
public class CursoController {
    private final CursoService cursoService;


    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @PostMapping
    public ResponseEntity<CursoResponse> crear (@RequestBody CursoRequest cursoRequest){
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(cursoService.crear(cursoRequest));
    }
}
