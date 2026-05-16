# 📝 To-Do List  
Este projeto começou como uma forma de aprender Java de maneira prática.

A proposta era criar uma lista de tarefas no terminal que fosse além do básico, usando um banco de dados real e boas práticas de desenvolvimento.
Tecnologias
- Java
- SQLite
- JDBC  

## ✅Funcionalidades:
- Adicionar tarefas com título, descrição e status
- Listar todas as tarefas cadastradas
- Atualizar o status de uma tarefa (concluída ou não)
- Deletar tarefas
- Manter os dados salvos no banco, mesmo após fechar o programa

##  📖 O que aprendi:  
O projeto trouxe mais aprendizado do que eu esperava. Comecei sem conhecimento de banco de dados e fui entendendo, na prática, conceitos como orientação a objetos, encapsulamento e o padrão DAO. Conectar o Java ao SQLite com JDBC e ver como os dados persistem foi o ponto mais marcante do processo.

## ▶️Como rodar
1. Clone o repositório
2. Baixe o arquivo `sqlite-jdbc.jar` em https://github.com/xerial/sqlite-jdbc/releases
3. Adicione o `.jar` às dependências do projeto no IntelliJ
- File → Project Structure → Modules → Dependencies → + → JARs
4. Execute a classe `Principal`