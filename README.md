Sistema de Cadastro Java Swing (CRUD)

Este projeto é uma aplicação de desktop simples desenvolvida em Java Swing, utilizando o padrão MVC (Model-View-Controller, adaptado para Model-View-DAO) para gerenciamento de cadastros de Perfis, Usuários e Produtos. A aplicação se conecta a um banco de dados MySQL para persistência dos dados.

🚀 Tecnologias Utilizadas

•
Linguagem: Java

•
Interface Gráfica: Java Swing (com JFrame, JPanel, JTable, etc.)

•
Banco de Dados: MySQL

•
Conexão com Banco: JDBC (Java Database Connectivity)

🏗️ Estrutura do Projeto

O projeto segue uma estrutura de pacotes para separar as responsabilidades:

Pacote
Conteúdo
Descrição
com.avaliacao.model
Perfil.java, Produto.java, Usuario.java
Classes que representam as entidades de dados (Modelos).
com.avaliacao.dao
Conexao.java, PerfilDAO.java, ProdutoDAO.java, UsuarioDAO.java
Classes de Acesso a Dados (DAO) responsáveis pela comunicação com o banco de dados (CRUD).
com.avaliacao.view
TelaLogin.java, TelaPrincipal.java, TelaPerfil.java, TelaProduto.java, TelaUsuario.java
Classes que representam as interfaces gráficas (Views).


⚙️ Configuração do Banco de Dados

1. Criação do Banco

Crie um banco de dados MySQL chamado avaliacao_db.

2. Configuração da Conexão

O arquivo Conexao.java contém as credenciais de acesso. Você deve alterá-las para corresponder às suas configurações locais:

Java


// Arquivo: com.avaliacao.dao.Conexao.java
private static final String URL = "jdbc:mysql://localhost:3306/avaliacao_db?useTimezone=true&serverTimezone=UTC";
private static final String USER = "root"; // <-- ALTERE AQUI
private static final String PASSWORD = ""; // <-- ALTERE AQUI


3. Estrutura das Tabelas (Exemplo)

Embora o SQL de criação não esteja no projeto, as classes DAO esperam as seguintes estruturas de tabela:

Tabela
Colunas Chave
Colunas de Dados
perfil
id (PK)
nome, descricao
usuario
id (PK)
nome, login, senha, perfil_id (FK para perfil)
produto
id (PK)
nome, descricao, preco, estoque


🔑 Funcionalidades e Controle de Acesso

O sistema implementa um controle de acesso baseado em perfil: Administrador e Comum.

1. Login (TelaLogin.java)

•
Autentica o usuário e direciona para a TelaPrincipal.

•
Melhoria: A tela é aberta em modo maximizado (setExtendedState(JFrame.MAXIMIZED_BOTH)) e os campos de login são centralizados.

2. Tela Principal (TelaPrincipal.java)

•
Exibe o usuário e perfil logado.

•
Restrição:

•
Administrador: Acesso total a todos os botões de cadastro.

•
Comum: Os botões "Cadastro de Perfis" e "Cadastro de Usuários" são desabilitados.



3. Cadastros de Perfis e Usuários

Tela
Funcionalidade
Restrição de CRUD
TelaPerfil.java
CRUD de Perfis.
Botões Incluir, Editar, Excluir desabilitados para o perfil Comum.
TelaUsuario.java
CRUD de Usuários (com seleção de Perfil via JComboBox).
Botões Incluir, Editar, Excluir desabilitados para o perfil Comum.


4. Cadastro de Produtos (TelaProduto.java)

•
Acesso Total: O perfil Comum tem acesso total às operações de CRUD (Incluir, Editar, Excluir) nesta tela.

•
Melhorias Visuais:

•
A coluna "Descrição" foi adicionada à tabela.

•
O texto da coluna "Preço" é exibido centralizado na tabela.

•
A largura das colunas foi ajustada para melhor visualização.



🛠️ Alterações Recentes (Histórico de Desenvolvimento)

As seguintes alterações foram implementadas recentemente para melhorar a usabilidade e o controle de acesso:

1.
Remoção de "(CRUD X)" dos títulos dos botões na TelaPrincipal.

2.
Ajuste de Tabela de Produtos: Inclusão da coluna "Descrição" e ajuste de largura na TelaProduto.

3.
Controle de Acesso: Implementação de restrições de botões nas telas de Perfil e Usuário para o perfil "Comum".

4.
Acesso de Produtos para Comum: Remoção das restrições de CRUD na TelaProduto para permitir que o "Usuário Comum" gerencie produtos.

5.
Tela Cheia: Todas as janelas (TelaLogin, TelaPrincipal, TelaPerfil, TelaUsuario, TelaProduto) agora abrem em modo maximizado.

6.
Centralização de Login: Campos de login centralizados na TelaLogin.

7.
Centralização de Preço: Valores da coluna "Preço" centralizados na tabela de produtos.


Desenvolvido em Java Swing com JDBC e MySQL.

