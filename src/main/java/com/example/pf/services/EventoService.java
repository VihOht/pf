package com.example.pf.services;

import com.example.pf.exceptions.BadRequestException;
import com.example.pf.exceptions.NotFoundException;
import com.example.pf.models.*;
import com.example.pf.repositories.EventoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventoService {

    @Autowired
    EventoRepository eventoRepository;

    public List<Evento> listEventos() {
        return eventoRepository.findAll();
    }

    public Evento getEvento(Long id) {
        return  eventoRepository.findById(id).orElseThrow(() -> new NotFoundException("Evento not found"));
    }

    public void registerEvento(RegisterEventoDTO request) {
        if (request.getNome().isEmpty() || request.getData() == null) {
            throw new BadRequestException("Name and Data is required");
        }
        Evento evento = new Evento();
        evento.setData(request.getData());
        evento.setNome(request.getNome());
        eventoRepository.save(evento);
    }

    public Evento updateEvento(UpdateEventoDTO request) {
        Evento evento = eventoRepository.findById(request.getEventoId()).orElseThrow(() -> new NotFoundException("Evento not found"));
        if (!request.getNome().isEmpty()) {
            evento.setNome(request.getNome());
        }
        if (!(request.getData() == null)) {
            evento.setData(request.getData());
        }
        eventoRepository.save(evento);
        return evento;
    }

    public void deleteEvento(Long id) {
        eventoRepository.deleteById(id);
    }
}
