package br.com.cotiinformatica.api_pedidos.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Contact;
import io.swagger.v3.oas.models.info.Info;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SwaggerConfig {

    @Bean
    public OpenAPI customOpenAPI() {

        return new OpenAPI()
                .info(new Info()
                        .title("API para gerenciamento de pedidos")
                        .version("v1")
                        .description("""
                            API REST desenvolvida com Java, Spring Boot e Spring Data
                            para cadastro e confirmação de pedidos realizados.

                            Projeto: api-pedidos

                            Funcionalidades:
                            - Cadastro de pedidos.
                            - Consulta e filtro de pedidos realizados
                            - Confirmação de pedido
                            - Cancelamento de pedido.

                            Projeto desenvolvido para fins educacionais
                            durante o curso Java Avançado - Formação Arquiteto DevOps.

                            Esta documentação apresenta os endpoints,
                            parâmetros, modelos de dados e respostas HTTP
                            disponibilizados pela aplicação.
                            """)
                        .contact(new Contact()
                                .name("COTI Informática")
                                .url("https://www.cotiinformatica.com.br")
                        )
                );
    }
}