package com.coudevi.service;

import com.coudevi.dto.CursoRequest;
import com.coudevi.dto.CursoResponse;
import com.coudevi.event.CursoEventProducer;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CursoService {
    private final CursoEventProducer cursoEventProducer;

    public CursoService(CursoEventProducer cursoEventProducer) {
        this.cursoEventProducer = cursoEventProducer;
    }

    public CursoResponse crear(CursoRequest cursoRequest) {
        Long id = UUID.randomUUID().getMostSignificantBits();
        CursoResponse cursoResponse = new CursoResponse(id, cursoRequest.curso());
        cursoEventProducer.eventoCreacionCurso(cursoResponse);
        return cursoResponse;
    }
}
