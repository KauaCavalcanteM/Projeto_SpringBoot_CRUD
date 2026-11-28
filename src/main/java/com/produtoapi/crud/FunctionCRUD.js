const BASE_URL = 'http://localhost:8080/produtos';

async function listarTodos(){
    const response = await fetch(BASE_URL);
    const produtos = await response.json();
    const lista = document.getElementById('lista-produtos');
    const total = document.getElementById('total-produtos');
    lista.innerHTML = '';

    produtos.forEach(produto => {
        const item = document.createElement('li');
        item.textContent = `ID: ${produto.id}, Nome: ${produto.nome}, Preço: ${produto.preco}, Quantidade: ${produto.quantidade},Status: ${produto.status}`;
        lista.appendChild(item);
    });
    total.textContent = `Total de produtos: ${produtos.length}`;
}

async function salvar(){
    const produto = getProdutoFromForm();
    await fetch(BASE_URL,{
        method: 'POST',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify(produto)
    });
    listarTodos();
}

async function atualizar(){
    const produto = getProdutoFromForm();
    const id = document.getElementById("id").value;
    await fetch(`${BASE_URL}/${id}`,{
        method:'PUT',
        headers: {'Content-Type': 'application/json'},
        body: JSON.stringify(produto)
    });
    listarTodos();
}

async function deletar(){
    const id = document.getElementById("id").value;
    await fetch(`${BASE_URL}/${id}`, {method:'DELETE'} );
    listarTodos();
}

function carregarCampos(){
    const id = document.getElementById("id").value;
    fetch(`${BASE_URL}/${id}`)
        .then(response => response.json())
        .then(produto => {
            document.getElementById('nome').value = produto.nome;
            document.getElementById('preco').value= produto.preco;
            document.getElementById('quantidade').value = produto.quantidade;
            document.getElementById('status').value= produto.status;
        }).catch(error => {
            console.erro('Error ao consultar produto: ',error);
    });
}

function limparCampos(){
    document.getElementById('id').value ='';
    document.getElementById('nome').value='';
    document.getElementById('preco').value='';
    document.getElementById('quantidade').value='';
    document.getElementById('status').value='';
}

document.addEventListener('DOMContentLoaded',listarTodos);
