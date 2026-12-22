# 👨‍💼 Sistema de Gerenciamento de Funcionários e Setores

API REST desenvolvida com **Java e Spring Boot** para realizar o gerenciamento de funcionários e setores de uma empresa.

O projeto permite cadastrar, consultar, atualizar e excluir funcionários e setores, além de oferecer recursos de pesquisa e geração de relatórios.

## 🚀 Tecnologias utilizadas

- Java 21
- Spring Boot
- Spring Data JPA
- Hibernate
- MariaDB
- Maven
- Bean Validation
- Swagger / OpenAPI


## ⚙️ Funcionalidades

### 👤 Funcionários
- Cadastro de funcionários.
- Listagem de funcionários.
- Busca por nome.
- Atualização de dados.
- Exclusão de funcionários.
- Associação de funcionários a setores.
- Validação dos dados recebidos.

### 🏢 Setores
- Cadastro de setores.
- Listagem de setores.
- Atualização de setores.
- Exclusão de setores.
- Relacionamento entre setores e funcionários.

### 📊 Relatórios
- Consulta da quantidade de funcionários.
- Consulta da quantidade de setores.

### 🛠️ Outros recursos
- DTOs para requisições e respostas.
- Tratamento global de exceções.
- Validação de dados com Bean Validation.
- Documentação da API com Swagger.
- Paginação de resultados.
- Relacionamentos entre entidades com JPA.

## 🗂️ Estrutura do projeto

```text
funcionario/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── setor/
│   │   │       └── funcionario/
│   │   │           ├── Controller/
│   │   │           ├── Dto/
│   │   │           ├── Entity/
│   │   │           ├── Exception/
│   │   │           ├── Repository/
│   │   │           └── Service/
│   │   └── resources/
│   │       └── application.yml
│   └── test/
├── pom.xml
└── README.md
```

## ▶️ Como executar o projeto

**1. Clone o repositório**

```bash
git clone https://github.com/gabrielbindasdev/gerenciamento-funcionarios-setores.git
```

**2. Entre na pasta do projeto**

```bash
cd gerenciamento-funcionarios-setores/funcionario
```

**3. Configure o banco de dados**

Configure as credenciais do MariaDB no arquivo `application.yml` ou utilize variáveis de ambiente.

**4. Execute a aplicação**

```bash
./mvnw spring-boot:run
```

No Windows:

```bash
mvnw.cmd spring-boot:run
```

A API será executada na porta **8081**.

## 📚 Documentação da API

Após iniciar a aplicação, acesse:

```text
http://localhost:8081/swagger-ui/index.html
```

## 🎯 Objetivo do projeto

Projeto desenvolvido com o objetivo de praticar e aprofundar conhecimentos em desenvolvimento back-end com Java e Spring Boot, aplicando conceitos de APIs REST, persistência de dados, relacionamentos entre entidades, validações, tratamento de exceções e organização em camadas.

## 👨‍💻 Desenvolvedor

**Gabriel Bindas**

- GitHub: [@gabrielbindasdev](https://github.com/gabrielbindasdev)
- LinkedIn: [Meu perfil](https://www.linkedin.com/)

---

⭐ Se este projeto foi útil ou interessante, considere deixar uma estrela no repositório!
