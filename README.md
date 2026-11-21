# 📚 Sistema de Biblioteca — Aplicação desktop

Projeto acadêmico em **Java Swing e MySQL** para praticar interfaces gráficas, orientação a objetos e persistência com JDBC. Esta é a versão inicial da família de projetos de biblioteca.

## O que está implementado

| Módulo | Comportamento atual |
| --- | --- |
| Livros | Cadastro, consulta, edição e exclusão no MySQL; busca por título e autor |
| Usuários | Cadastro, consulta, edição e exclusão; busca por nome e e-mail |
| Login | Tela demonstrativa que aceita campos preenchidos |
| Empréstimos | Tabela com dados de exemplo; novo empréstimo ainda em desenvolvimento |
| Relatórios | Interface de seleção e confirmação simulada |

Essa separação ajuda a acompanhar a evolução do projeto sem confundir telas demonstrativas com operações persistidas.

## Tecnologias

Java · Swing · JDBC · MySQL · Apache Ant · NetBeans

As propriedades do projeto usam **Java 24** (`javac.source` e `javac.target`). Configure um JDK compatível com esse nível na IDE; a configuração atual não corresponde ao antigo requisito de Java 17.

## Como executar

### 1. Clonar

```bash
git clone https://github.com/Loadingzs/sistema-biblioteca.git
cd sistema-biblioteca
```

Abra a pasta como projeto no NetBeans.

### 2. Criar uma base local

Não há scripts SQL versionados. Para os módulos de livros e usuários, execute no MySQL o esquema mínimo abaixo:

```sql
CREATE DATABASE IF NOT EXISTS sistema_biblioteca CHARACTER SET utf8mb4;
USE sistema_biblioteca;

CREATE TABLE livros (
    id INT PRIMARY KEY AUTO_INCREMENT,
    titulo VARCHAR(200) NOT NULL,
    autor VARCHAR(100) NOT NULL,
    isbn VARCHAR(50) UNIQUE,
    disponivel BOOLEAN DEFAULT TRUE,
    data_cadastro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE usuarios (
    id INT PRIMARY KEY AUTO_INCREMENT,
    nome VARCHAR(100) NOT NULL,
    email VARCHAR(100) UNIQUE NOT NULL,
    telefone VARCHAR(20),
    data_cadastro TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

### 3. Configurar a conexão e o driver

- Em `src/conexao/ConnectionFactory.java`, ajuste `URL`, `USER` e `PASSWORD` para o banco local.
- Nas propriedades do projeto, resolva a referência ao **MySQL Connector/J**. O caminho em `nbproject/project.properties` aponta para a máquina do autor; selecione o JAR na sua máquina.
- Selecione um JDK compatível com Java 24.

### 4. Iniciar a interface

No NetBeans, execute **Limpar e Construir** e depois a classe **`biblioteca.Main`**, definida em `src/biblioteca/view/Main.java`.

O login atual verifica apenas se usuário e senha foram preenchidos. Não há autenticação por banco nessa tela.

Com Ant instalado e as referências resolvidas, é possível compilar pela raiz:

```bash
ant clean jar
```

## Estrutura

```text
src/
├── biblioteca/
│   ├── model/    # Modelos da versão inicial
│   └── view/     # Telas Swing e ponto de entrada Main
├── conexao/      # ConnectionFactory
├── dao/          # LivrosDAO e UsuariosDAO
└── modelo/       # Modelos utilizados pelos DAOs e telas de cadastro
```

Há modelos em dois pacotes (`model` e `modelo`), um dos pontos tratados pela versão refatorada.

## Verificação manual

1. Entre pela tela demonstrativa de login.
2. Cadastre um livro, altere um campo e confira a persistência após reabrir a tela.
3. Faça o mesmo com um usuário de teste.
4. Teste as buscas e a exclusão de registros de teste.

Não há suíte de testes automatizados nesta versão.

## Evolução do projeto

1. **Desktop:** este repositório — interface Swing e persistência inicial.
2. **[Refatoração](https://github.com/Loadingzs/sistema-biblioteca-web):** separação entre domínio, serviços e repositórios.
3. **[API e interface web](https://github.com/Loadingzs/biblioteca-api):** adaptação com Spring Boot.

## Próximos passos

Completar empréstimos e relatórios, implementar autenticação real e mover a configuração JDBC para fora do código.

## Licença

O README original declara licença MIT; o arquivo `LICENSE` ainda não está incluído no repositório.

## Autor

**Maykon Dias** · [GitHub](https://github.com/Loadingzs) · [LinkedIn](https://www.linkedin.com/in/maykondias/)
