# App Gym

API de dieta e treino em Java 25, Spring Boot e PostgreSQL.

## Funcionalidades
- Cadastro, listagem, busca, edição e exclusão de alimentos
- Cadastro, listagem, busca, edição e exclusão de refeições
- Cadastro, listagem e busca de itens de uma refeição
- Cálculo do total de calorias de uma refeição

## Endpoints

| Método | Caminho | O que faz |
|---|---|---|
| GET | /alimentos | Lista os alimentos |
| GET | /alimentos/{id} | Busca um alimento |
| POST | /alimentos | Cadastra um alimento |
| PUT | /alimentos/{id} | Edita um alimento |
| DELETE | /alimentos/{id} | Apaga um alimento |
| GET | /refeicoes | Lista as refeições |
| GET | /refeicoes/{id} | Busca uma refeição |
| POST | /refeicoes | Cadastra uma refeição |
| PUT | /refeicoes/{id} | Edita o nome e a data de uma refeição |
| DELETE | /refeicoes/{id} | Apaga uma refeição |
| GET | /refeicoes/{id}/total | Calcula o total de kcal da refeição |
| GET | /itens | Lista os itens |
| GET | /itens/{id} | Busca um item |
| POST | /itens | Adiciona um alimento a uma refeição |

## Como rodar
1. Crie um banco PostgreSQL chamado `dieta`
2. As tabelas são criadas automaticamente pelo `schema.sql` ao iniciar
3. Ajuste o usuário em `application.properties`
4. Defina a variável `DB_PASSWORD`:
   ```bash
   read -rs DB_PASSWORD && export DB_PASSWORD
   ```
5. Rode `./mvnw spring-boot:run`

## Exemplo de uso

Adicionar 150 g de um alimento a uma refeição (use ids que existam no seu banco):

```bash
curl -X POST localhost:8080/itens -H "Content-Type: application/json" -d '{"refeicaoId":1,"alimentoId":2,"gramas":150}'
```

Consultar o total de calorias:

```bash
curl localhost:8080/refeicoes/1/total
```

## Limitações atuais
- Itens ainda não podem ser editados nem apagados
- Apagar uma refeição que tem itens pode falhar
- Apagar um alimento usado em algum item pode falhar