package com.example.exercicio_games.controller;

import com.example.exercicio_games.model.UsuarioGamer;
import com.example.exercicio_games.service.UsuarioGamerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioGamerController {

    private final UsuarioGamerService service;

    @GetMapping
    public List<UsuarioGamer> list(){
        return service.list();
    }
    @GetMapping("/{id}")
    public UsuarioGamer Buscarporld(@PathVariable Long id){
        return service.BuscarporId(id);
    }
    @PostMapping
    public UsuarioGamer salvar(@RequestBody UsuarioGamer usuario){
        return service.salvar(usuario);
    }
    @PutMapping("/{id}")
    public UsuarioGamer atualizar(
            @PathVariable Long id,
            @RequestBody UsuarioGamer usuario){
        return service.atualizar(id,usuario);
    }
    @DeleteMapping("/{id}")
    public void excluir(@PathVariable Long id){
        service.excluir(id);
    }
}
