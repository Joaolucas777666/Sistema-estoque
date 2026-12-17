// Selecionando elementos do formulário e da lista de produtos
const formulario = document.getElementById('form-produto');
const lista= document.getElementById('lista-produtos');
const busca = document.getElementById('busca-produto');

// Array para armazenar os produtos
const produtos = [];

// Função para adicionar um produto ao array e atualizar a lista
function desenharProdutos() {
  // Obtém o termo de busca e filtra os produtos
    const termo = busca.value.toLowerCase();
    const filtrados = produtos.filter(function (produto) {
    return produto.nome.toLowerCase().includes(termo) ||
           produto.sku.toLowerCase().includes(termo);
  });
  // desenha a lista de produtos filtrados
  lista.innerHTML = filtrados.map(function (produto) {
    return "<li><strong>" + produto.nome + "</strong> (" + produto.sku + ") - " +
      produto.descricao + " | R$ " + produto.preco.toFixed(2) +
      " | Quantidade: " + produto.quantidade + "</li>";
  }).join("");
}

// Evento de envio do formulário
formulario.addEventListener('submit', function (event) {
  // Evita o envio do formulário
    event.preventDefault(); 

    const produto = {
        nome: document.getElementById('nome-produto').value,
        sku: document.getElementById('sku-produto').value,
        descricao: document.getElementById('descricao-produto').value,
        preco: parseFloat(document.getElementById('preco-produto').value),
        quantidade: parseInt(document.getElementById('quantidade-produto').value)
    };
    produtos.push(produto); // Adiciona o produto ao array
    desenharProdutos(); // Atualiza a lista de produtos
    formulario.reset(); // Limpa os campos do formulário
});


busca.addEventListener("input", desenharProdutos)