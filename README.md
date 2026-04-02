# Java JDBC CRUD - Sistema de Usuários 🚀

Este projeto é um sistema de gerenciamento de usuários (CRUD) desenvolvido em **Java** utilizando **JDBC** para integração com banco de dados **MySQL**. Desenvolvido como parte do currículo da **EBAC**.

## 🛠️ Tecnologias Utilizadas
* **Linguagem:** Java (JDK 21)
* **Banco de Dados:** MySQL 8.0
* **Driver:** MySQL Connector/J 8.3.0
* **IDE:** IntelliJ IDEA

## 📋 Funcionalidades
- [x] **Create:** Inserção de novos usuários com nome e e-mail.
- [x] **Read:** Consulta e listagem de todos os registros no banco.
- [x] **Update:** Atualização de informações de usuários existentes.
- [x] **Delete:** Remoção de registros do sistema.

## ⚙️ Como executar o projeto
1. Certifique-se de ter o MySQL instalado e rodando.
2. Execute o script SQL no seu terminal MySQL:
   ```sql
   CREATE DATABASE Empresa;
   USE Empresa;
   CREATE TABLE usuarios (
       id INT AUTO_INCREMENT PRIMARY KEY,
       nome VARCHAR(100),
       email VARCHAR(100)
   );