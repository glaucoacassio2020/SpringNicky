# Leque de Vagas — API

Projeto de Introdução ao Spring Boot. A API guarda empresas, vagas, pessoas e candidaturas.

## Como rodar

1. Use Java 21 e um projeto Supabase vazio e descartável.
2. Copie `.env.example` para `.env` e preencha os dados do Session pooler. Guarde a senha somente no arquivo local.
3. Execute `./mvnw spring-boot:run` na raiz. No Windows, use `mvnw.cmd spring-boot:run`.
4. Abra [requisicoes.http](requisicoes.http) e [idempotencia.http](idempotencia.http). Rode nessa ordem. Se o cliente HTTP não preencher as variáveis a partir das respostas nomeadas, use os IDs devolvidos nos POSTs.

A API usa a porta 8081. O Hibernate cria as tabelas e o arquivo [dados/iniciais.sql](src/main/resources/dados/iniciais.sql) insere o catálogo original em cada tabela que estiver vazia. Use outra base descartável para repetir o roteiro do zero.

## Divisão da equipe

| Frente | Responsável |
|---|---|
| Vagas e tecnologias | Eduarda |
| Empresas | Lucca |
| Pessoas | Glauco |
| Candidaturas | Lucca |
| Busca | Eduarda |
| Estatísticas | Glauco |

## Mudanças de contrato

- `GET /vagas?page=0&size=5&sort=id,asc` devolve `conteudo`, `pagina`, `tamanho`, `totalDeElementos` e `totalDePaginas`. O limite é 20.
- As vagas aceitam `tecnologias` como lista opcional de nomes. O PUT mantém os nomes ao omitir a lista e remove os vínculos ao receber uma lista vazia.
- `GET /empresas?nome=` filtra por trecho. `GET /empresas/{slug}/vagas` lista uma página das vagas. Excluir empresa com vagas retorna 409.
- A busca de vagas aceita `empresa` por slug e `tecnologia` por nome, além dos filtros anteriores.
- `GET /pessoas/{id}/candidaturas` lista candidaturas. O POST recebe `{"vagaId": 1}`. O DELETE termina com o ID da candidatura. O POST em `/pessoas/{id}/candidaturas/lote` recebe `{"vagaIds": [1, 2]}`.
- E-mail repetido no POST ou PUT retorna 409. Excluir uma pessoa apaga suas candidaturas. Excluir uma vaga com candidaturas retorna 409.

## Decisões

O banco gera os IDs e protege os valores únicos. Uma candidatura é uma entidade própria porque guarda a data do envio. O lote inteiro roda em uma transação. Os repositórios filtram, paginam e contam no banco. Os DTOs definem o JSON e o tratador de erros devolve Problem Details.

## Testes

`./mvnw test` roda os testes existentes com H2 em memória. As coleções HTTP devem ser conferidas com PostgreSQL.
