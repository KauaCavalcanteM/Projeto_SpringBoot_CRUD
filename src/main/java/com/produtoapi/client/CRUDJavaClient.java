package com.produtoapi.client;

import org.springframework.http.HttpEntity; // Permitir enviar dados na requisição
import org.springframework.http.HttpHeaders; // Define informações extras como: tipo do conteudo e autenticação
import org.springframework.http.HttpMethod; // Informa se a requisição é : get,post,put,delete
import org.springframework.http.ResponseEntity; //vai pegar a resposta da requisição
import org.springframework.web.client.RestTemplate;

import com.produtoapi.model.Produto;
import java.util.List;
import java.util.Arrays;

public class CRUDJavaClient {
    private static final String BASE_URL= "http://localhost:8080/produtos";
    private RestTemplate restTemplate;

    public CRUDJavaClient(){
        this.restTemplate = new RestTemplate();
    }

    //Método para listar todos os produtos
    public void listarTodos(){
        ResponseEntity<Produto[]> response = restTemplate.getForEntity(BASE_URL,Produto[].class);
        List<Produto> listaProdutos = Arrays.asList(response.getBody());

        listaProdutos.forEach(produto -> {
            System.out.println("ID: " + produto.getId());
            System.out.println("Nome: " + produto.getNome());
            System.out.println("Preço: " + produto.getPreco());
            System.out.println("Quantidade: " + produto.getQuantidade());
            System.out.println("Status: " + produto.getStatus());
            System.out.println("---------XX-------------");
        });
    }

    //Metodo para salvar um novo produto
    public Produto salvar(Produto produto){
        HttpEntity<Produto> request = new HttpEntity<>(produto);
        return restTemplate.postForObject(BASE_URL,request,Produto.class);
    }

    //Método para deletar um produto pelo ID
    public void deletar(long id){
        restTemplate.delete(BASE_URL + "/" + id);
    }

    //Método para atualizar um produto existente
    public Produto atualizar(Long id,Produto produto){
        HttpHeaders headers = new HttpHeaders();
        HttpEntity<Produto> request = new HttpEntity<>(produto,headers);
        ResponseEntity<Produto> response = restTemplate.exchange(BASE_URL + "/" + id,HttpMethod.PUT,request,Produto.class);
        return response.getBody();
    }

    //Método para buscar um produto por ID
    public Produto findById(long id){
        ResponseEntity<Produto> response = restTemplate.getForEntity(BASE_URL + "/" + id,Produto.class);
        return response.getBody();
    }

    public static void main(String[] args) {
        CRUDJavaClient client = new CRUDJavaClient();
        /*
        //Criando um novo produto
        Produto NovoProduto = new Produto();
        NovoProduto.setNome("Skate");
        NovoProduto.setPreco(300.00);
        NovoProduto.setQuantidade(200);
        NovoProduto.setStatus("Disponivel");

        System.out.println("Criando um novo produto");
        client.salvar(NovoProduto);
        client.listarTodos(); //Listando todos os produtos
         */

        /*
        //Atualizar o produto
        Produto atualizarProduto = client.findById(10);
        atualizarProduto.setNome("Skate Infantil");
        atualizarProduto.setPreco(90.00);
        System.out.println("Atualizar um produto");
        client.atualizar(atualizarProduto.getId(),atualizarProduto);

        //Listar todos os produtos novamente
        client.listarTodos();
        */

        /*
        //Deletar um produto
        System.out.println("Deletar Produto");
        client.deletar(10);
        client.listarTodos();//Listar todos novamente
        */
    }
}
