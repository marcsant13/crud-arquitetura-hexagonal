Usuario CRUD - Spring Boot (Arquitetura Hexagonal + PostgreSQL)

Este projeto é um CRUD de Usuário desenvolvido com Spring Boot, seguindo os princípios da Arquitetura Hexagonal (Ports and Adapters) e utilizando PostgreSQL como banco de dados.

Tecnologias

Java

Spring Boot

Spring Web

Spring Data JPA

PostgreSQL

Arquitetura Hexagonal

Funcionalidades

Criar usuário

Buscar usuário por ID

Atualizar usuário

Listar usuários

Deletar usuário

Estrutura (Resumo)

domain: entidades e regras de negócio

application: casos de uso (ports)

infrastructure: adaptadores, controllers, repositories, configurações

config: arquivos de configuração

Banco de Dados

É necessário um banco PostgreSQL configurado com nome, usuário e senha definidos em application.properties (ou application.yml).
