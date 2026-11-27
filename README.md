# Baozi Store - API REST

# Davi de Lima Inácio - 5269930

## TRABALHO DE DESENVOLVIMENTO WEB - BACKEND

## REQUISITOS PARA EXECUÇÃO

- Java JDK 21
- MySQL Server
- Git

## 1. CONFIGURAÇÃO DO BANCO DE DADOS

Execute os seguintes comandos no MySQL:

```sql
CREATE DATABASE IF NOT EXISTS baozi_store;

CREATE USER 'baozi_app'@'localhost'
IDENTIFIED BY 'SUA_SENHA';

GRANT ALL PRIVILEGES ON baozi_store.*
TO 'baozi_app'@'localhost';
```

Substitua SUA_SENHA por uma senha de sua escolha.

As tabelas serão criadas automaticamente pelo Hibernate.

## 2. CONFIGURAR SENHA

Abra o Prompt de Comando (CMD) na pasta do projeto
e configure a variável de ambiente:

```cmd
set "DB_PASSWORD=SUA_SENHA"
```

Utilize a mesma senha definida para o usuário baozi_app.

## 3. EXECUTAR

Com o MySQL em funcionamento e o Java 21 configurado,
execute no mesmo Prompt de Comando:

```cmd
mvnw.cmd spring-boot:run
```

## 4. ACESSAR API

A API estará disponível em: http://localhost:8080

As requisições podem ser realizadas pelo Postman
utilizando os endpoints:

- /clientes
- /produtos
- /pedidos