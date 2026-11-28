function getProdutoFromForm(){
    const nome = document.getElementById("nome").value;
    const preco = document.getElementById("preco").value;
    const quantidade = document.getElementById("quantidade").value;
    const status = document.getElementById("status").value;
    return{nome,preco: parseFloat(preco),quantidade: parseInt(quantidade),status};
}