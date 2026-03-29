package com.ifsp.ex1.Exercicio1;

public interface UserService {
    void add(User newUser);  
    User find(String login);  
    boolean remove(String login);
}