// endereço do backend
const API = "http://localhost:8080";

// Função para listar produtos do backend
async function listarProdutos() {
  const resposta = await fetch(API + "/produtos");
  return resposta.json();
}

// Função para cadastrar um produto no backend
async function cadastrarProduto(produto) {
  const resposta = await fetch(API + "/produtos", {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(produto)
  });
  return resposta.json();
}

// função para login do usuário
async function fazerLogin(usuario, senha) {
  const resposta = await fetch(API + "/auth/login", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ usuario, senha })
  });
  if (!resposta.ok) {
    throw new Error("login recusado");
  }
  return resposta.json();
}

// função para dar baixa em um produto no backend
async function darBaixa(sku, quantidade) {
  const resposta = await fetch(API + "/produtos/" + sku + "/baixa", {
    method: "POST",
    headers: { "Content-Type": "application/json" },
    body: JSON.stringify({ quantidade })
  });
  if (!resposta.ok) {
    throw new Error("falha ao dar baixa no produto");
  }
  return resposta.json();
}