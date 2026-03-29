package com.ifsp.ex1.Exercicio1;

import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;

@Service
public class UserServiceImpl implements UserService {
    private List<User> usuarios = new ArrayList<>(); 

    @Override
    public void add(User newUser){ 
        usuarios.add(newUser);
    }

    @Override
    public User find(String login){ 
        return usuarios.stream()
                .filter(u -> u.getLogin().equals(login))
                .findFirst()
                .orElse(null);
    }

    @Override
    public boolean remove(String login) {
        return usuarios.removeIf(u -> u.getLogin().equals(login));
    }
}
