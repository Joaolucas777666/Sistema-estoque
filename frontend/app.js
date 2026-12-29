// Selecionando elementos do formulário e da lista de produtos
const formulario = document.getElementById('form-produto');
const lista= document.getElementById('lista-produtos');
const busca = document.getElementById('busca-produto');

// Array para armazenar os produtos
const produtos = [];

// Função para desenhar os produtos na lista
async function desenharProdutos() {
  const termo = busca.value.toLowerCase().trim();

  // Se o termo de busca estiver vazio, exibe uma mensagem padrão
  if (termo === "") {
    lista.innerHTML = "<li>Busque um produto pelo nome ou SKU.</li>";
    return;
  }

  // Obtém a lista de produtos do backend e filtra com base no termo de busca
  const produtos = await listarProdutos();
  const filtrados = produtos.filter(function (produto) {
    return produto.nome.toLowerCase().includes(termo) ||
           produto.sku.toLowerCase().includes(termo);
  });

  // Se não houver produtos filtrados, exibe uma mensagem de "produto não encontrado"
  if (filtrados.length === 0) {
    lista.innerHTML = "<li>Produto não encontrado.</li>";
    return;
  }
  // Transforma cada produto filtrado em um item <li> da lista,
  // com nome, SKU, descrição, preço, quantidade e o botão de baixa
  // (o data-sku guarda o SKU dentro do botão para o clique saber
  // de qual produto é a baixa)
  lista.innerHTML = filtrados.map(function (produto) {
    return "<li><strong>" + produto.nome + "</strong> (" + produto.sku + ") - " +
      produto.descricao + " | R$ " + produto.preco.toFixed(2) +
      " | Quantidade: " + produto.quantidade +
      ' <button class="botao-baixa" data-sku="' + produto.sku + '">Dar baixa</button></li>';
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
lista.addEventListener("click", async function (event) {
  if (event.target.classList.contains("botao-baixa")) {
    const sku = event.target.dataset.sku;
    const quantidade = parseInt(prompt("Digite a quantidade para dar baixa:"));

    if (quantidade > 0) {
      try {
        await darBaixa(sku, quantidade);
        desenharProdutos();
      } catch (erro) {
        alert("Não foi possível dar baixa. Confira se há estoque suficiente.");
      }
    }
  }
});
// Desenha a lista ao abrir a página (mostra a mensagem de orientação)
desenharProdutos();
