//==================================================================//

// feito por buda: sem esta configuracao, o navegador bloqueava
// a tela (porta 5500) de chamar o backend (porta 8080) por CORS,
// mesmo com @CrossOrigin no controller, porque o Spring Security
// intercepta a requisicao antes. Rotas de produto liberadas sem
// login por enquanto; quando o login existir, trocar permitAll
// por authenticated.

//==================================================================//


// Diz em qual pasta lógica esta classe mora: bkdev.estoque.config.
// O Spring só encontra a classe se o pacote bater com a pasta real.
package bkdev.estoque.config;

// Importa a anotação @Bean: marca um método cujo retorno vira
// uma peça gerenciada pelo Spring.
import org.springframework.context.annotation.Bean;

// Importa a anotação @Configuration: marca a classe como
// guardadora de configurações do sistema.
import org.springframework.context.annotation.Configuration;

// Importa o HttpSecurity: é o objeto onde você monta as regras
// de segurança das requisições HTTP.
import org.springframework.security.config.annotation.web.builders.HttpSecurity;

// Importa o SecurityFilterChain: a corrente de filtros por onde
// toda requisição passa antes de chegar no controller.
import org.springframework.security.web.SecurityFilterChain;

// Importa o CorsConfiguration: onde você declara quais origens,
// métodos e cabeçalhos o navegador pode usar.
import org.springframework.web.cors.CorsConfiguration;

// Importa o CorsConfigurationSource: a interface que entrega
// a configuração de CORS para a segurança consultar.
import org.springframework.web.cors.CorsConfigurationSource;

// Importa a implementação que liga a configuração de CORS
// a um padrão de endereço, tipo "/**" para tudo.
import org.springframework.web.cors.UrlBasedCorsConfigurationSource;

// Importa o List, para montar as listas de origens e métodos.
import java.util.List;

// Avisa ao Spring: "esta classe tem configurações, leia ela na subida".
@Configuration
public class SecurityConfig {

    // O retorno deste método vira uma peça do Spring:
    // é a corrente de filtros de segurança da aplicação inteira.
    @Bean
    public SecurityFilterChain filtroSeguranca(HttpSecurity http) throws Exception {
        // Começa a montar as regras sobre o objeto http.
        http
            // Liga o CORS dentro da segurança, usando as origens
            // definidas no método origensPermitidas() abaixo.
            // É esta linha que responde a pergunta de permissão
            // do navegador e destrava tua tela na porta 5500.
            .cors(cors -> cors.configurationSource(origensPermitidas()))
            // Desliga o CSRF, proteção contra formulário forjado.
            // API JSON com token não usa esse mecanismo;
            // sem desligar, todo POST levaria 403.
            .csrf(csrf -> csrf.disable())
            // Abre a parte de autorização: quem pode acessar o quê.
            .authorizeHttpRequests(auth -> auth
                // Rotas de produto liberadas sem login, por enquanto.
                // O /** cobre /produtos e tudo abaixo, tipo
                // /produtos/123/baixa. Quando o login existir,
                // permitAll vira authenticated.
                .requestMatchers("/produtos", "/produtos/**").permitAll()
                // Qualquer outra rota exige usuário autenticado.
                .anyRequest().authenticated());
        // Fecha a montagem e entrega a corrente pronta ao Spring.
        return http.build();
    }

    // Outro @Bean: a fonte que a segurança consulta para saber
    // quais origens o navegador pode usar.
    @Bean
    public CorsConfigurationSource origensPermitidas() {
        // Cria a configuração de CORS vazia.
        CorsConfiguration config = new CorsConfiguration();
        // Só tua tela no Live Server pode chamar a API pelo navegador.
        // Qualquer outra origem continua bloqueada.
        config.setAllowedOrigins(List.of("http://localhost:5500"));
        // Métodos HTTP permitidos: ler, criar, atualizar, apagar
        // e o OPTIONS, que é a pergunta de permissão do navegador.
        config.setAllowedMethods(List.of("GET", "POST", "PUT", "DELETE", "OPTIONS"));
        // Qualquer cabeçalho é aceito, incluindo o Authorization
        // que vai carregar o token quando o login existir.
        config.setAllowedHeaders(List.of("*"));
        // Cria o ligador que associa configuração a endereço.
        UrlBasedCorsConfigurationSource fonte = new UrlBasedCorsConfigurationSource();
        // Aplica esta configuração a todas as rotas da API.
        fonte.registerCorsConfiguration("/**", config);
        // Entrega a fonte pronta para a segurança usar.
        return fonte;
    }
}