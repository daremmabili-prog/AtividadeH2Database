package com.example.exercicio_games.service;

import com.example.exercicio_games.model.UsuarioGamer;
import com.example.exercicio_games.repository.UsuarioGamerRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

import static org.springframework.data.jpa.domain.AbstractPersistable_.id;

@Service
@RequiredArgsConstructor
public class UsuarioGamerService {

    private final UsuarioGamerRepository repository;

    public List<UsuarioGamer>list(){
        return repository.findAll();
    }
    public UsuarioGamer BuscarporId(Long id){
        return repository.findById(id).orElseThrow(()-> new RuntimeException("Usuário não encontrado"));
    }
    public UsuarioGamer salvar(UsuarioGamer usuarioGamer){
        return repository.save(usuarioGamer);
    }
    public UsuarioGamer atualizar(Long id, UsuarioGamer usuarioGamer){
        UsuarioGamer usuario = BuscarporId(id);
        usuario.setNickname(usuario.getNickname());
        usuario.setEmail(usuarioGamer.getEmail());
        usuario.setNivel(usuario.getNivel());
        usuario.setJogoFavorito(usuarioGamer.getJogoFavorito());

     return repository.save(usuarioGamer);
    }
    public void excluir(Long id){
        UsuarioGamer usuarioGamer = BuscarporId(id);
        repository.delete(usuarioGamer);
    }

}
