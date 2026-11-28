//Esse codigo serve para criar um cliente assim que a aplicação iniciar que irá consumir uma aplicação rest,que é que realizamos.

package com.produtoapi.runner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.produtoapi.model.Produto;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
@Component faz par com a interface CommandLineRunner, é preciso trabalhar com os 2 elementos juntos
Solicita ao SpringBoot Registrar essa classe como componente, dessa forma o Framework irá gerenciar e executar
No contexto do Spring chamamos de Bean

Bean: é um objeto controlado pelo Spring; @Component transforma a classe em um bean gerenciado, permitindo o uso de CommandLinerRunner.
 */
@Component
public class StartupRestClientRunner implements CommandLineRunner {
    @Override
    public void run(String... args) throws Exception{
        System.out.println("RestClient sendo executado");

        @SuppressWarnings("deprecation")
        RestTemplate restTemplate = new RestTemplate();
        String url = "http://localhost:8080/produtos";


        /*
        Produto[].class é utilizado para o conceito de reflexão em java, utilizado para apontar o TIPO do dado em vez da lista que o dado possui

        Nesse caso,sem o ".class", o java não consegue identificar claramente que você está se referindo à classe que define o array Produto[].
        Ele só enxerga o conteudo do array(os elementos), mas não tem como entender que você está se referindo à estrutura ou ao modelo (Produto[].class)
         */
        Produto[] produtoArray = restTemplate.getForObject(url,Produto[].class);
        List<Produto> listProduto = Arrays.asList(produtoArray);

        listProduto.forEach(produto -> {
            System.out.println("ID: " + produto.getId() + ", " + "Nome: " + produto.getNome() + ", " + "Preco: " + produto.getPreco());
        });

    }
}
