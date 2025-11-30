# GUIA RÁPIDO - API AUTOMANAGER
## Endpoints CRUD para Todas as Entidades

Base URL: `http://localhost:8080`

---

## 1. EMPRESA

### Criar Empresa
```http
POST /empresa/cadastro
Content-Type: application/json

{
  "razaoSocial": "Nome da Empresa LTDA",
  "nomeFantasia": "Nome Fantasia",
  "cadastro": "2025-11-28T10:00:00"
}
```

### Listar Todas as Empresas
```http
GET /empresa/empresas
```

### Buscar Empresa por ID
```http
GET /empresa/{id}
```

### Atualizar Empresa
```http
PUT /empresa/atualizar
Content-Type: application/json

{
  "id": 1,
  "razaoSocial": "Nome Atualizado LTDA",
  "nomeFantasia": "Nome Fantasia Atualizado",
  "cadastro": "2025-11-28T10:00:00"
}
```

### Deletar Empresa
```http
DELETE /empresa/excluir/{id}
```

---

## 2. MERCADORIA

### Criar Mercadoria
```http
POST /mercadoria/cadastro
Content-Type: application/json

{
  "nome": "Nome do Produto",
  "descricao": "Descrição do produto",
  "valor": 45.90,
  "quantidade": 50,
  "validade": "2026-12-31T00:00:00",
  "fabricao": "2025-01-01T00:00:00",
  "cadastro": "2025-11-28T10:00:00"
}
```

### Listar Todas as Mercadorias
```http
GET /mercadoria/mercadorias
```

### Buscar Mercadoria por ID
```http
GET /mercadoria/{id}
```

### Atualizar Mercadoria
```http
PUT /mercadoria/atualizar
Content-Type: application/json

{
  "id": 1,
  "nome": "Nome Atualizado",
  "descricao": "Descrição atualizada",
  "valor": 55.90,
  "quantidade": 75,
  "validade": "2026-12-31T00:00:00",
  "fabricao": "2025-01-01T00:00:00",
  "cadastro": "2025-11-28T10:00:00"
}
```

### Deletar Mercadoria
```http
DELETE /mercadoria/excluir/{id}
```

---

## 3. SERVIÇO

### Criar Serviço
```http
POST /servico/cadastro
Content-Type: application/json

{
  "nome": "Nome do Serviço",
  "descricao": "Descrição do serviço",
  "valor": 150.00
}
```

### Listar Todos os Serviços
```http
GET /servico/servicos
```

### Buscar Serviço por ID
```http
GET /servico/{id}
```

### Atualizar Serviço
```http
PUT /servico/atualizar
Content-Type: application/json

{
  "id": 1,
  "nome": "Nome Atualizado",
  "descricao": "Descrição atualizada",
  "valor": 200.00
}
```

### Deletar Serviço
```http
DELETE /servico/excluir/{id}
```

---

## 4. USUÁRIO

### Criar Usuário
```http
POST /usuario/cadastro
Content-Type: application/json

{
  "nome": "Nome Completo",
  "nomeSocial": "Nome Social",
  "perfis": ["CLIENTE"]
}
```

### Listar Todos os Usuários
```http
GET /usuario/usuarios
```

### Buscar Usuário por ID
```http
GET /usuario/{id}
```

### Atualizar Usuário
```http
PUT /usuario/atualizar
Content-Type: application/json

{
  "id": 1,
  "nome": "Nome Atualizado",
  "nomeSocial": "Nome Social Atualizado",
  "perfis": ["CLIENTE"]
}
```

### Deletar Usuário
```http
DELETE /usuario/excluir/{id}
```

---

## 5. VEÍCULO

### Criar Veículo
```http
POST /veiculo/cadastro
Content-Type: application/json

{
  "tipo": "SUV",
  "modelo": "Toyota RAV4",
  "placa": "ABC1234"
}
```

**Tipos de Veículo Válidos:** HATCH, SEDA, SUV, PICKUP, SW

### Listar Todos os Veículos
```http
GET /veiculo/veiculos
```

### Buscar Veículo por ID
```http
GET /veiculo/{id}
```

### Atualizar Veículo
```http
PUT /veiculo/atualizar
Content-Type: application/json

{
  "id": 1,
  "tipo": "SUV",
  "modelo": "Toyota RAV4 Hybrid",
  "placa": "ABC1234"
}
```

### Deletar Veículo
```http
DELETE /veiculo/excluir/{id}
```

---

## 6. VENDA

### Criar Venda
```http
POST /venda/cadastro
Content-Type: application/json

{
  "identificacao": "VND-2025-001",
  "cadastro": "2025-11-28T10:00:00"
}
```

### Listar Todas as Vendas
```http
GET /venda/vendas
```

### Buscar Venda por ID
```http
GET /venda/{id}
```

### Atualizar Venda
```http
PUT /venda/atualizar
Content-Type: application/json

{
  "id": 1,
  "identificacao": "VND-2025-001-UPDATED",
  "cadastro": "2025-11-28T10:00:00"
}
```

### Deletar Venda
```http
DELETE /venda/excluir/{id}
```

---

## CÓDIGOS DE RESPOSTA HTTP

| Código | Significado | Descrição |
|--------|-------------|-----------|
| 200 | OK | Operação bem-sucedida |
| 201 | Created | Recurso criado com sucesso |
| 302 | Found | Redirecionamento |
| 400 | Bad Request | Requisição inválida |
| 404 | Not Found | Recurso não encontrado |
| 409 | Conflict | Conflito (ex: ID já existe) |
| 500 | Internal Server Error | Erro no servidor |

---

## EXEMPLOS DE USO COM CURL

### Criar uma Empresa
```bash
curl -X POST http://localhost:8080/empresa/cadastro \
  -H "Content-Type: application/json" \
  -d '{"razaoSocial":"TechCorp LTDA","nomeFantasia":"TechCorp","cadastro":"2025-11-28T10:00:00"}'
```

### Listar Empresas
```bash
curl http://localhost:8080/empresa/empresas
```

### Buscar Empresa por ID
```bash
curl http://localhost:8080/empresa/1
```

### Atualizar Empresa
```bash
curl -X PUT http://localhost:8080/empresa/atualizar \
  -H "Content-Type: application/json" \
  -d '{"id":1,"razaoSocial":"TechCorp Updated","nomeFantasia":"TechCorp","cadastro":"2025-11-28T10:00:00"}'
```

### Deletar Empresa
```bash
curl -X DELETE http://localhost:8080/empresa/excluir/1
```

---

## NOTAS IMPORTANTES

1. Todos os endpoints esperam e retornam JSON
2. IDs são gerados automaticamente pelo sistema
3. Campos com `@Column(nullable = false)` são obrigatórios
4. Datas devem estar no formato ISO 8601: `YYYY-MM-DDTHH:mm:ss`
5. Alguns endpoints retornam status 302 (redirecionamento) mas funcionam normalmente
