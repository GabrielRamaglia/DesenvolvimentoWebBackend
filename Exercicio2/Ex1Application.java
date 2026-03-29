package com.ifsp.ex1.Exercicio2;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Ex1Application {

    public static void main(String[] args) {
        SpringApplication.run(Ex1Application.class, args);
    }

}

// conforme slide da aula4 pagina 18 : 
// Especificação da API
// Em OpenAPI devemos definir
// 1. Declarar a versão da especificação;
// 2. Declarar o servidor da API;
// 3. Declarar as informações sobre a API;
// 4. Declarar tags para ajudar na organização da descrição da API;
// 5. Declaração dos paths da API;
// 6. Definição dos componentes para serem reutilizados no documento,
// tais como schemas (modelo de dados), respostas HTTP, parâmetros,
// etc.