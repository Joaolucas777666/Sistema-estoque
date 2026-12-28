const form = document.getElementById('form-login');
const mensagem = document.getElementById('mensagem-login');

form.addEventListener('submit', async (event) => {
    event.preventDefault();
    const usuario = document.getElementById('usuario-login').value;
    const senha = document.getElementById('senha-login').value;
    try {
        const dados = await fazerLogin(usuario, senha);
        localStorage.setItem('token', dados.token);
        window.location.href = 'index.html';
    } catch (error) {
        mensagem.textContent = 'Usuário ou senha inválidos. Por favor, tente novamente.';
    }
});