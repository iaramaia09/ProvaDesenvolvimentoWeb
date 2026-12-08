PROJETO: API DE CHAMADOS DE MANUTENÇÃO

Sobre o projeto:
esse projeto foi feito para praticar o desenvolvimento de uma API REST com Java e Spring Boot. A API permite cadastrar categorias e criar, consultar, atualizar e excluir chamados de manutenção.
Cada chamado pertence a uma categoria. Quando um chamado é criado, o sistema define o status como ABERTO e preenche a data de abertura.

Tecnologias usadas
Java 17 ou superior
Spring Boot
Spring Data JPA
Jakarta Bean Validation
PostgreSQL
Maven

COMO PREPARAR E INICIAR NO WINDOWS
1. Instalar os programas
Instale o Java 17 ou superior e o PostgreSQL. O Maven não precisa ser instalado separadamente porque o projeto inclui o Maven Wrapper.
Para conferir se o Java está disponível, abra o terminal do VS Code e execute:
java -version

2. Criar o banco de dados
Abra o pgAdmin, conecte ao PostgreSQL e abra a ferramenta de consulta. Execute:
CREATE DATABASE manutencao;
A aplicação usa por padrão o banco manutencao, o usuário postgres, a senha postgres e a porta 5432.
Se a senha do PostgreSQL for diferente, abra o arquivo src/main/resources/application.properties e altere spring.datasource.password. Também dá para informar os dados no terminal antes de iniciar:
$env:DB_URL="jdbc:postgresql://localhost:5432/manutencao"
$env:DB_USERNAME="postgres"
$env:DB_PASSWORD="a senha que configurei no PostgreSQL"
Essas variáveis valem para o terminal atual. Se abrir outro terminal, será necessário informar novamente.

3. Abrir o projeto no VS Code
Abra a pasta do projeto no VS Code. Depois abra o terminal pelo menu Terminal > Novo Terminal.
No terminal, confirme que está na pasta onde ficam pom.xml e mvnw.cmd. Se não estiver, entre nela, por exemplo:
cd "C:\Users\Usuário\Downloads\ProvaIara"

4. Compilar e executar os testes
Execute:
.\mvnw.cmd clean test
Na primeira execução, o Maven Wrapper pode baixar o Maven e as dependências do projeto. É necessário ter acesso à internet.

5. Iniciar a API
Com o PostgreSQL em execução e o banco criado, execute:
.\mvnw.cmd spring-boot:run
Quando aparecer no terminal uma mensagem indicando que ManutencaoApplication iniciou, a API está disponível em:
http://localhost:8080
Para parar a aplicação, volte ao terminal onde ela está rodando e pressione Ctrl + C.
COMO TESTAR AS ROTAS
Abra o arquivo requisicoes.http no VS Code. Se a extensão REST Client estiver instalada, clique em Send Request acima de cada requisição.
Para testar o cadastro de chamado:
1. Envie primeiro o cadastro de categoria.
2. Confira o id que veio na resposta.
3. Use esse número em categoriaId no cadastro do chamado.
4. Consulte os chamados com GET http://localhost:8080/chamados.
O arquivo também tem exemplos de dados inválidos e de chamados ou categorias inexistentes.

ROTAS DISPONÍVEIS
POST /categorias - cadastrar categoriaA
GET /categorias - listar categorias
POST /chamados - cadastrar chamado
GET /chamados - listar chamados
GET /chamados/{id} - buscar chamado
PUT /chamados/{id} - atualizar chamado
DELETE /chamados/{id} - excluir chamado

CONFERIR OS DADOS NO BANCO
No pgAdmin, selecione o banco manutencao e execute:
SELECT * FROM categorias;
SELECT * FROM chamados;
As tabelas são criadas e atualizadas pelo Hibernate quando a aplicação inicia.
