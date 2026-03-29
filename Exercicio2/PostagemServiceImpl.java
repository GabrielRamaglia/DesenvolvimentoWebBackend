package com.ifsp.ex1.Exercicio2;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service // Configura a classe como um Spring Bean 
public class PostagemServiceImpl implements PostagemService {

    // Atributo para armazenar as postagens conforme solicitado 
    private List<Postagem> postagens = new ArrayList<>();

    @Override
    public void add(Postagem postagem) {
        postagens.add(postagem);
    }

    @Override
    public Postagem search(int id) {
        // Busca o post pelo ID usando Java Streams
        return postagens.stream()
                .filter(p -> p.getId() == id)
                .findFirst()
                .orElse(null);
    }

    @Override
    public List<Postagem> findAll() {
        return postagens;
    }

    @Override
    public boolean remove(int id) {
        return postagens.removeIf(p -> p.getId() == id);
    }

    @Override
    public Postagem update(int id, Postagem postAtualizado) {
        Postagem postExistente = search(id);
        
        if (postExistente != null) {
            // Atualiza os campos (exceto o ID, que geralmente é imutável)
            postExistente.setTitulo(postAtualizado.getTitulo());
            postExistente.setConteudo(postAtualizado.getConteudo());
            postExistente.setDataCriacao(postAtualizado.getDataCriacao());
            return postExistente;
        }
        
        return null;
    }
}