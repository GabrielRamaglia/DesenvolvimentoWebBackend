package com.ifsp.ex1.Exercicio2;
import java.util.List;

public interface PostagemService {
    void add(Postagem NovaPostagem); 
    Postagem search(int id);
    List<Postagem> findAll ();
    boolean remove (int id);
    Postagem update (int id, Postagem post); 

}
