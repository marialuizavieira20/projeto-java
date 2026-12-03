# Projeto Individual - Biblioteca de Livros 📚

Aplicação de console em Java para gerenciar o acervo de uma biblioteca. Os livros são cadastrados, listados e buscados a partir de um banco de dados MySQL, e cada livro pertence a um gênero específico (Romance, Suspense ou Fantasia).

## Tecnologias 🛠️

- Java 25
- Maven
- MySQL 8
- JDBC (`mysql-connector-j` 8.3.0)

## Orientações Gerais 🚨

- O projeto utiliza **herança** e **polimorfismo**: a classe `Livro` é abstrata e cada gênero a especializa.
- Os atributos das classes são privados e acessados por getters (encapsulamento).
- O acesso ao banco de dados é isolado na classe `LivroDAO`, que utiliza `PreparedStatement` para evitar SQL Injection.
- A conexão com o banco é aberta e fechada a cada operação (`try-with-resources`).

## Estrutura do Projeto 📁

```
projeto-individual-livros
├── pom.xml
└── src/main/java/school/sptech
    ├── Main.java
    ├── Conexao.java
    ├── LivroDAO.java
    ├── Livro.java
    ├── Romance.java
    ├── Suspense.java
    └── Fantasia.java
```

## Diagrama de Classes 🧩

![Diagrama de classes](imagens/diagrama.png)

## Classe Livro 📖

Classe **abstrata** que representa um livro do acervo.

Atributos privados: `id` (int), `titulo` (String), `autor` (String) e `anoPublicacao` (int).

- **Construtor** `Livro(String titulo, String autor, int anoPublicacao)`: recebe os dados básicos do livro. O `id` não é informado, pois é gerado pelo banco ao inserir.
- **`getTipo()`**: método abstrato que retorna o tipo do livro como texto (`ROMANCE`, `SUSPENSE` ou `FANTASIA`). É implementado pelas subclasses.
- **`getDetalhe()`**: método abstrato que retorna a informação específica do gênero. É implementado pelas subclasses.
- **`getId()` / `setId(int id)`**: o `setId` é usado pelo `LivroDAO` para guardar o id gerado pelo banco.
- **`getTitulo()`, `getAutor()`, `getAnoPublicacao()`**: getters dos demais atributos.
- **`toString()`**: retorna o livro formatado para exibição, por exemplo: `[1] ROMANCE   | Título - Autor (2020) | Subgênero: Histórico`.

## Classe Romance 💕

Herda de `Livro`.

- Atributo adicional: `subgenero` (String).
- `getTipo()` retorna `"ROMANCE"`.
- `getDetalhe()` retorna `"Subgênero: " + subgenero`.

## Classe Suspense 🔍

Herda de `Livro`.

- Atributo adicional: `nivelTensao` (int).
- O construtor valida o nível de tensão: caso seja **menor que 1 ou maior que 5**, lança `IllegalArgumentException` com a mensagem *"Nível de tensão deve ser de 1 a 5."*.
- `getTipo()` retorna `"SUSPENSE"`.
- `getDetalhe()` retorna `"Nível de tensão: " + nivelTensao + "/5"`.

## Classe Fantasia 🐉

Herda de `Livro`.

- Atributo adicional: `universo` (String).
- `getTipo()` retorna `"FANTASIA"`.
- `getDetalhe()` retorna `"Universo: " + universo`.

## Classe Conexao 🔌

Responsável por abrir a conexão com o banco de dados MySQL.

- **`abrir()`**: método estático que retorna uma `Connection` com o banco `biblioteca` (URL `jdbc:mysql://localhost:3306/biblioteca`). Lança `SQLException` caso não consiga conectar.

> ⚠️ Antes de executar, ajuste o usuário e a senha na classe `Conexao` para os do seu MySQL local. **Não envie sua senha real para o repositório.**

## Classe LivroDAO 🗄️

Concentra todas as operações de banco de dados da aplicação (padrão DAO).

- **`inserir(Livro l)`**
  Insere o livro na tabela `livros`. Grava o tipo e os dados comuns e, de acordo com a subclasse do livro, preenche apenas a coluna do gênero (`subgenero`, `nivel_tensao` ou `universo`), deixando as demais como `NULL`. Após inserir, recupera o id gerado e o atribui ao livro.
- **`listar()`**
  Retorna uma lista com todos os livros, ordenados por título.
- **`buscar(String termo)`**
  Retorna uma lista com os livros cujo **título ou autor** contenham o termo informado, ordenados por título. Se nada for encontrado, retorna uma lista vazia.
- **`consultar(String sql, String termo)`** *(privado)*
  Executa a consulta e monta a lista de resultados, evitando repetição de código entre `listar` e `buscar`.
- **`mapear(ResultSet rs)`** *(privado)*
  Converte uma linha do banco no objeto correto (`Romance`, `Suspense` ou `Fantasia`) de acordo com a coluna `tipo`. Caso o tipo seja desconhecido, lança `SQLException`.

## Classe Main 🖥️

Contém o menu de console e a interação com o usuário.

```
=== BIBLIOTECA ===
1 - Cadastrar livro
2 - Listar livros
3 - Buscar (título ou autor)
0 - Sair
```

- **Cadastrar livro**: pergunta o tipo (1-Romance, 2-Suspense, 3-Fantasia), o título, o autor, o ano de publicação e a informação específica do gênero (subgênero, nível de tensão de 1 a 5 ou universo). Ao final, exibe o id gerado.
- **Listar livros**: exibe todos os livros cadastrados. Se não houver nenhum, exibe *"Nenhum livro encontrado."*.
- **Buscar**: pede um termo e exibe os livros cujo título ou autor o contenham.
- **Sair**: encerra o programa.

Tratamento de erros:

- Campos numéricos são lidos com validação: enquanto o usuário não digitar um número válido, a pergunta é repetida.
- Qualquer erro durante uma operação (ex.: nível de tensão inválido ou falha de conexão) é exibido como `Erro: <mensagem>` sem derrubar o programa.

## Banco de Dados 🛢️

Script para criar o banco e a tabela utilizados pela aplicação:

```sql
CREATE DATABASE IF NOT EXISTS biblioteca;
USE biblioteca;

CREATE TABLE IF NOT EXISTS livros (
    id             INT AUTO_INCREMENT PRIMARY KEY,
    tipo           VARCHAR(20)  NOT NULL,   -- ROMANCE, SUSPENSE ou FANTASIA
    titulo         VARCHAR(150) NOT NULL,
    autor          VARCHAR(100) NOT NULL,
    ano_publicacao INT          NOT NULL,
    subgenero      VARCHAR(80)  NULL,       -- usado apenas em Romance
    nivel_tensao   INT          NULL,       -- usado apenas em Suspense
    universo       VARCHAR(100) NULL        -- usado apenas em Fantasia
);
```

## Como Executar ▶️

1. Instale o **JDK 25** e o **MySQL**.
2. Execute o script SQL acima para criar o banco `biblioteca` e a tabela `livros`.
3. Ajuste o usuário e a senha do MySQL na classe `Conexao`.
4. Clone o repositório:
   ```bash
   git clone <url-do-repositorio>
   cd projeto-individual-livros
   ```
5. Compile e execute pela IDE (executando a classe `Main`) ou pelo Maven:
   ```bash
   mvn compile
   mvn exec:java -Dexec.mainClass="school.sptech.Main"
   ```

## Autor ✍️

Projeto individual desenvolvido por Maria Luiza Vieira da Silva.