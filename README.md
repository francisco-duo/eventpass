# EventPass
[![CI](https://github.com/francisco-duo/eventpass/actions/workflows/ci.yml/badge.svg)](https://github.com/francisco-duo/eventpass/actions/workflows/ci.yml)

Plataforma backend para venda de ingressos e check-in de eventos.

> 🚧 Em desenvolvimento — projeto de formação backend Java.

## Stack

Java 25 · Spring Boot 4 · PostgreSQL · RabbitMQ · Docker

## Como executar

### Pré-requisitos

- JDK 25
- Docker Desktop (ou Docker Engine com Compose)

### Infraestrutura local

1. Copie o arquivo de variáveis e defina uma senha:
   ```bash
   cp .env.example .env
   ```
2. Suba os serviços:
   ```bash
   docker compose up -d
   ```
3. Confira se o PostgreSQL está `healthy`:
   ```bash
   docker compose ps
   ```

### Aplicação

```bash
./mvnw spring-boot:run
```

No Windows, use `.\mvnw.cmd spring-boot:run`.

## Documentação

- Decisões arquiteturais: [`docs/adr/`](docs/adr/)

## Fluxo de contribuição

- Branches: `tipo/issue-descricao` (ex.: `feat/12-create-event`)
- Commits: [Conventional Commits](https://www.conventionalcommits.org/)
- Toda mudança entra na `main` via Pull Request com squash merge.
