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