// Selecionando elementos do formulário e da lista de produtos
const formulario = document.getElementById('form-produto');
const lista= document.getElementById('lista-produtos');
const busca = document.getElementById('busca-produto');

// Array para armazenar os produtos
const produtos = [];

// Função para desenhar os produtos na lista
async function desenharProdutos() {
  // referencia a função listarProdutos do arquivo api.js
  const produtos = await listarProdutos();
  const termo = busca.value.toLowerCase();
  const filtrados = produtos.filter(function (produto) {
    return produto.nome.toLowerCase().includes(termo) ||
           produto.sku.toLowerCase().includes(termo);
  });
  
  // Atualiza a lista de produtos no HTML
  // Mapeia os produtos filtrados para elementos <li> e atualiza o innerHTML da lista
  lista.innerHTML = filtrados.map(function (produto) {
    return "<li><strong>" + produto.nome + "</strong> (" + produto.sku + ") - " +
      produto.descricao + " | R$ " + produto.preco.toFixed(2) +
      " | Quantidade: " + produto.quantidade + "</li>";
  }).join("");
}

// Evento de envio do formulário
formulario.addEventListener('submit', async function (event) {
  event.preventDefault();

  // utiliza 
  const produto = {
    nome: document.getElementById('nome-produto').value,
    sku: document.getElementById('sku-produto').value,
    descricao: document.getElementById('descricao-produto').value,
    preco: parseFloat(document.getElementById('preco-produto').value),
    quantidade: parseInt(document.getElementById('quantidade-produto').value)
  };

  await cadastrarProduto(produto);
  desenharProdutos();
  formulario.reset();
});

// Evento de input no campo de busca
busca.addEventListener("input", desenharProdutos)