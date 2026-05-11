# Baozi Store API

API REST simples desenvolvida com Spring Boot, JPA e MariaDB.

## Banco de dados

Para subir o MariaDB no Docker:

```bash
docker compose up -d
```

Configuracao padrao do projeto:

- URL JDBC: `jdbc:mariadb://localhost:3307/backend_db`
- Banco: `backend_db`
- Usuario: `backend_user`
- Senha: `backend123`

O projeto usa a porta `3307` por padrao para evitar conflito com instalacoes locais de MySQL/MariaDB que costumam ocupar a `3306`.

## Como rodar

```powershell
.\mvnw.cmd spring-boot:run
```

## Endpoints

### Clientes

- `POST /clientes`
- `GET /clientes`
- `GET /clientes/{id}`
- `DELETE /clientes/{id}`

Exemplo de JSON:

```json
{
  "nome": "Ana",
  "clienteDesde": "2024-03-10"
}
```

### Produtos

- `POST /produtos`
- `GET /produtos`
- `GET /produtos/{id}`
- `DELETE /produtos/{id}`

Exemplo de JSON:

```json
{
  "nome": "Baozi Tradicional",
  "preco": 12.50,
  "estoque": true
}
```

### Pedidos

- `POST /pedidos`
- `GET /pedidos`
- `GET /pedidos/{id}`
- `DELETE /pedidos/{id}`

Exemplo de JSON:

```json
{
  "clienteId": 1,
  "produtoId": 1,
  "quantidade": 3
}
```
