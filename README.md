```python
"""# Projeto Final - Lista de Tarefas com Spring Boot

Este projeto consiste no desenvolvimento de uma API REST completa para o gerenciamento de uma lista de tarefas (To-Do List).

---

## 📋 Resumo do Projeto

A aplicação é uma API robusta que permite gerenciar tarefas cotidianas através de operações completas de CRUD (Create, Read, Update, Delete). Além das funcionalidades obrigatórias, a API implementa melhorias de boas práticas e requisitos adicionais para otimização e controle.

### Funcionalidades Implementadas
* **Criar uma tarefa (POST):** Cadastro de tarefas contendo título e descrição.
* **Listar todas as tarefas (GET):** Retorna todas as tarefas armazenadas no banco de dados.
* **Atualizar tarefa (PUT):** Permite a edição da descrição da tarefa ou a alteração do seu status (marcar como concluída).
* **Excluir tarefa (DELETE):** Remoção definitiva de uma tarefa com base no seu ID único.
* **Validação de Dados (Opcional - Implementado):** Bloqueio de campos nulos ou em branco (`@NotBlank`) para garantir a integridade das informações.
* **Resumo de Tarefas via DTO (Opcional - Implementado):** Endpoint especial que utiliza o padrão de projeto DTO (Data Transfer Object) para retornar um contador dinâmico do total de tarefas e de tarefas concluídas.

---

## 🛠️ Tecnologias Utilizadas

* **Linguagem:** Java
* **Framework:** Spring Boot 3.x
* **Persistência:** Spring Data JPA / Hibernate
* **Banco de Dados:** H2 Database (Banco em memória para facilidade de testes)
* **Validação:** Spring Boot Starter Validation (Bean Validation)
* **Gerenciador de Dependências:** Maven

---

## 📁 Estrutura do Projeto

O código foi estruturado seguindo o padrão arquitetural em camadas recomendado para o ecossistema Spring:


```

```text
File README.md successfully generated.

```text
src/
└── main/
    ├── java/
    │   └── br/
    │       └── edu/
    │           └── listatarefas/
    │               ├── controller/
    │               │   └── TarefaController.java
    │               ├── dto/
    │               │   └── ResumoTarefasDTO.java
    │               ├── model/
    │               │   └── Tarefa.java
    │               ├── repository/
    │               │   └── TarefaRepository.java
    │               ├── service/
    │               │   └── TarefaService.java
    │               └── ListatarefasApplication.java
    └── resources/
        └── application.properties

```

---

## 🚀 Como Rodar o Projeto

### Pré-requisitos

* **Java JDK** instalado (versão 17 ou superior recomendada).
* **Visual Studio Code (VS Code)** com o pacote de extensões **Extension Pack for Java** e **Spring Boot Extension Pack** instalados.
* Extensão **Thunder Client** (ou Postman) instalada no VS Code para realização dos testes.

### Passo a Passo para Execução

1. Abra a pasta raiz do projeto no VS Code.
2. Aguarde o VS Code carregar e indexar os arquivos do Maven (uma barra de progresso Java aparecerá no canto inferior direito).
3. Abra o arquivo principal da aplicação localizado em:
`src/main/java/br/edu/listatarefas/ListatarefasApplication.java`
4. Clique no botão **Run** que aparece logo acima da declaração do método `public static void main` ou utilize o atalho de execução do VS Code.
* *Alternativa via Terminal:* Abra o terminal integrado e execute o comando:
```bash
./mvnw spring-boot:run

```




5. O console exibirá os logs do Spring Boot. A aplicação estará ativa e escutando requisições assim que a linha informando `Started ListatarefasApplication in ... seconds (JVM running for ...)` for exibida.
6. A API estará rodando no endereço: `http://localhost:8080`

---

## 🧪 Guia de Testes (Thunder Client / Postman)

Abaixo estão detalhadas as requisições configuradas para testar todos os endpoints da API REST.

### 1. Criar uma Nova Tarefa

* **Método:** `POST`
* **URL:** `http://localhost:8080/tarefas`
* **Headers:** `Content-Type: application/json`
* **Corpo da Requisição (JSON):**
```json
{
  "titulo": "Estudar Spring Boot",
  "descricao": "Concluir o projeto final de API REST para a disciplina de ADS"
}

```


* **Resposta Esperada:** Status `201 Created` e o JSON da tarefa contendo o `id` gerado automaticamente (ex: `1`) e o campo `concluida` como `false`.

> 💡 **Teste de Validação:** Tente enviar a requisição acima com o título ou a descrição vazios (`""`). A API irá recusar e retornará o Status `400 Bad Request`, provando que o validador opcional está funcionando.

### 2. Listar Todas as Tarefas

* **Método:** `GET`
* **URL:** `http://localhost:8080/tarefas`
* **Resposta Esperada:** Status `200 OK` e uma lista em JSON com todas as tarefas cadastradas.
```json
[
  {
    "id": 1,
    "titulo": "Estudar Spring Boot",
    "descricao": "Concluir o projeto final de API REST para a disciplina de ADS",
    "concluida": false
  }
]

```



### 3. Atualizar uma Tarefa existente

* **Método:** `PUT`
* **URL:** `http://localhost:8080/tarefas/1` *(substitua o 1 pelo ID da tarefa desejada)*
* **Headers:** `Content-Type: application/json`
* **Corpo da Requisição (JSON):**
```json
{
  "descricao": "Projeto concluído com sucesso e pronto para entrega",
  "concluida": true
}

```


* **Resposta Esperada:** Status `200 OK` e o objeto JSON atualizado refletindo as mudanças efetuadas na descrição e no status.

### 4. Obter Resumo Estatístico (Uso de DTO)

* **Método:** `GET`
* **URL:** `http://localhost:8080/tarefas/resumo`
* **Resposta Esperada:** Status `200 OK` trazendo o balanço de volumetria mapeado pelo DTO.
```json
{
  "totalTarefas": 1,
  "tarefasConcluidas": 1
}

```



### 5. Excluir uma Tarefa por ID

* **Método:** `DELETE`
* **URL:** `http://localhost:8080/tarefas/1` *(substitua pelo ID da tarefa que deseja remover)*
* **Resposta Esperada:** Status `204 No Content`.
* *Nota:* Como a tarefa foi inteiramente removida do banco de dados, o servidor responde com o código HTTP `204`, que indica sucesso sem corpo de dados de retorno. Por esse motivo, **a tela de resposta do Thunder Client/Postman aparecerá vazia**, o que confirma o sucesso absoluto da operação.



---