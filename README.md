# Cadastro de Aluno de Academia (LPII - Java)

Aplicação desktop em Java Swing para cadastro de alunos de academia com persistência em **Microsoft SQL Server** e exibição dos dados da tela em formato **JSON**.
Esse trabalho foi desenvolvido por Guilherme Bertero e Guilherme Francisco.

O vídeo de execução da aplicação está disponível em:

https://drive.google.com/file/d/1aOQHdZ7UPJoEpU5onrkE-F3Ef0N88XHe/view?usp=sharing

## Estrutura do Projeto

```text
CadastroAcademia/
├── lib/                        # Coloque aqui o driver JDBC do SQL Server (mssql-jdbc-*.jar)
├── sql/
│   └── criar_banco.sql         # Script para criar o banco AcademiaDB e a tabela Aluno
├── src/
│   ├── app/
│   │   └── Main.java           # Ponto de entrada da aplicação
│   ├── dao/
│   │   ├── Conexao.java        # Configuração da conexão JDBC com SQL Server
│   │   └── AlunoDAO.java       # Inserção do aluno no banco (INSERT)
│   ├── model/
│   │   └── Aluno.java          # Classe modelo com os 5 campos obrigatórios
│   ├── util/
│   │   └── JsonConverter.java  # Conversão de Aluno para JSON
│   └── view/
│       └── TelaCadastroAluno.java  # Interface gráfica Swing
└── README.md
```

## Pré-requisitos

1. **JDK** instalado (Java 8 ou superior).
2. **Microsoft SQL Server** em execução.
3. **Driver JDBC do SQL Server (`mssql-jdbc`)**: baixe o `.jar` oficial da Microsoft (ex.: `mssql-jdbc-12.x.x.jre8.jar` ou `jre11.jar`) e coloque na pasta `lib/`.

## Configuração

1. Execute o script [criar_banco.sql](sql/criar_banco.sql) no SQL Server Management Studio (SSMS) ou Azure Data Studio.
2. Abra [Conexao.java](src/dao/Conexao.java) e ajuste `SERVIDOR`, `PORTA`, `BANCO`, `USUARIO` e `SENHA` conforme o seu ambiente.

## Compilação e Execução (linha de comando)

Na raiz da pasta `CadastroAcademia`:

```powershell
mkdir out -Force
javac -encoding UTF-8 -d out (Get-ChildItem -Recurse -Filter *.java src | ForEach-Object { $_.FullName })
java -cp "out;lib/*" app.Main
```

*(Em IDEs como NetBeans, Eclipse ou IntelliJ, basta abrir a pasta `CadastroAcademia` como projeto Java, marcar `src` como pasta de código-fonte e adicionar o `.jar` da pasta `lib/` nas bibliotecas do projeto.)*
