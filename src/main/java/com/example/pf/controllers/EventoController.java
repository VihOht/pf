package com.example.pf.controllers;

import com.example.pf.exceptions.ForbiddenException;
import com.example.pf.models.*;
import com.example.pf.services.EventoService;
import com.example.pf.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/eventos")
public class EventoController {
    @Autowired
    UserService userService;

    @Autowired
    EventoService eventoService;

    @GetMapping
    public List<Evento> listEventos() {
        return eventoService.listEventos();
    }

    @GetMapping("/{id}")
    public Evento getUser(@PathVariable Long id) {
        return eventoService.getEvento(id);
    }

    @PostMapping
    public void registerEvento(@RequestBody RegisterEventoDTO request, @RequestHeader("X-USER-ID") Long userId) {
        if (userService.getUserPapel(userId).equals(UserPapel.ADMIN)) {
            eventoService.registerEvento(request);
            return;
        }
        throw new ForbiddenException("User not authorized");
    }

    @PutMapping
    public void updateEvento(@RequestBody UpdateEventoDTO request, @RequestHeader("X-USER-ID") Long userId) {
        if (userService.getUserPapel(userId).equals(UserPapel.ADMIN)) {
            eventoService.updateEvento(request);
            return;
        }
        throw new ForbiddenException("User not authorized");
    }

    @DeleteMapping("/{id}")
    public void deleteEvento(@PathVariable Long id, @RequestHeader("X-USER-ID") Long userId) {
        if (userService.getUserPapel(userId).equals(UserPapel.ADMIN)) {
            eventoService.deleteEvento(id);
            return;
        }
        throw new ForbiddenException("User not authorized");
    }
}
