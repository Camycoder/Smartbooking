# SmartBooking

## Status do Projeto

**Em desenvolvimento**

---

## Sobre o Projeto

O **SmartBooking** é um sistema desktop de gerenciamento de condomínios residenciais. Desenvolvido como Projeto Integrador do Curso Técnico em Desenvolvimento de Sistemas no SENAC, utilizando a arquitetura **MVC (Model-View-Controller)**.

---

## Tecnologias Utilizadas

| Tecnologia | Descrição |
|---|---|
| **Java SE** | Linguagem de programação principal |
| **Java Swing** | Interface gráfica desktop (camada View) |
| **MySQL** | Banco de dados relacional |
| **JDBC** | Conexão Java com banco de dados (camada DAO) |
| **NetBeans IDE** | Ambiente de desenvolvimento |
| **Git / GitHub** | Versionamento de código |

---

## Time de Desenvolvedores

| Nome | Função |
|---|---|
| **Camycoder** | Desenvolvedora Full Stack |

Projeto desenvolvido como **Projeto Integrador** do Curso Técnico em Desenvolvimento de Sistemas — **SENAC**.

---

## Objetivo do Software

O SmartBooking tem como objetivo facilitar a administração de condomínios residenciais, oferecendo um sistema centralizado para gerenciar moradores, espaços comuns, reservas, entregas, avisos e vistorias. O sistema busca substituir processos manuais por uma solução digital organizada, com controle de acesso por perfil de usuário.

---

## Funcionalidades do Sistema

### Autenticação e Controle de Acesso
- Login com e-mail e senha
- Controle de perfis: Morador, Concierge e Administrador
- Tela de boas-vindas com redirecionamento conforme perfil

### Gestão de Usuários
- Cadastrar, editar, desativar e listar moradores e concierge
- Controle de advertências por morador
- Associação de apartamento ao morador

### Gestão de Espaços Comuns
- Cadastrar, editar, excluir e listar áreas comuns do condomínio
- Informações de capacidade e disponibilidade

### Gestão de Reservas
- Criar, cancelar e listar reservas de espaços comuns
- Verificação de disponibilidade por data e turno (manhã, tarde, noite)
- Registro de check-in e check-out pelo Concierge
- Marcação de no-show
- Status: Confirmada, Cancelada, Concluída, No Show
- Moradores visualizam apenas suas próprias reservas
- Concierge/Admin visualiza todas as reservas

### Gestão de Entregas
- Registro de entregas recebidas para os moradores
- Notificação e controle de retirada

### Gestão de Avisos
- Publicação de comunicados do condomínio
- Listagem de avisos ativos por data de publicação
- Desativação de avisos

### Vistoria de Espaços
- Registro de vistorias com itens de avaliação
- Controle de conformidade dos espaços após uso

---

## Estrutura do Projeto (MVC)

```
src/
│
├── Main.java                    ← Ponto de entrada da aplicação
│
├── model/                       ← Entidades de dados
│   ├── Usuario.java
│   ├── Morador.java
│   ├── Concierge.java
│   ├── Administrador.java
│   ├── Espaco.java
│   ├── Reserva.java
│   ├── Entrega.java
│   ├── Aviso.java
│   ├── Vistoria.java
│   ├── ItemVistoria.java
│   ├── Penalidade.java
│   ├── StatusReserva.java
│   ├── TurnoReserva.java
│   └── TipoUsuario.java
│
├── controller/                  ← Regras de negócio e acesso ao banco
│   ├── Banco.java
│   ├── AuthController.java
│   ├── UsuarioController.java
│   ├── EspacoController.java
│   ├── ReservaController.java
│   ├── EntregaController.java
│   ├── AvisoController.java
│   └── VistoriaController.java
│
└── view/                        ← Interface gráfica (Swing)
    ├── Cores.java
    ├── TelaBemVindo.java
    ├── TelaLogin.java
    ├── TelaPrincipalAdmin.java
    ├── TelaPrincipalConcierge.java
    └── TelaPrincipalMorador.java
```

---

## Como Executar

### Pré-requisitos

1. **Java JDK 8+**
2. **NetBeans IDE**
3. **MySQL Community Server**
4. **MySQL Connector/J** (driver JDBC)

### Configurar o banco de dados

1. Abra o MySQL Workbench
2. Execute o arquivo `smartbooking.sql`
3. O banco será criado com dados iniciais

### Abrir no NetBeans

1. `File → Open Project` → selecione a pasta `Smartbooking`
2. Clique com botão direito em `Libraries → Add JAR/Folder`
3. Selecione o arquivo `mysql-connector-j-X.X.X.jar`
4. Se necessário, ajuste usuário/senha em `src/controller/Banco.java`
5. Execute com `Run Project (F6)`

---

## Comandos Git Utilizados

```bash
git init
git add .
git commit -m "feat: versao inicial do SmartBooking"
git remote add origin https://github.com/camycoder12/Smartbooking.git
git branch -M main
git push -u origin main

# Para atualizações futuras:
git pull origin main
git add .
git commit -m "descricao da alteracao"
git push origin main
```
