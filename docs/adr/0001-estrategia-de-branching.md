# ADR-0001: Estratégia de branching e fluxo de integração

- **Status:** Aceito
- **Data:** 2026-12-19

## Contexto

O EventPass é uma API com entrega contínua, sem múltiplas versões
simultâneas em produção. Precisamos de um fluxo que mantenha a `main`
sempre implantável, permita revisão de código e minimize conflitos.

## Decisão

Adotamos **GitHub Flow** (trunk-based com branches de curta duração):

- `main` é protegida: sem push direto, sem force push, histórico linear.
- Toda mudança nasce de uma Issue e é feita em uma branch
  `tipo/issue-descricao`.
- Commits seguem Conventional Commits, em inglês.
- Integração exclusivamente via Pull Request com **squash merge**.
- Branches devem viver no máximo poucos dias.

## Alternativas consideradas

- **Git Flow:** adequado a releases espaçadas e versões paralelas;
  a branch `develop` atrasaria a integração sem benefício para uma API.
- **Trunk-based com commits diretos na `main`:** exige CI muito madura
  e dispensa revisão prévia; inadequado para um projeto de formação.

## Consequências

- (+) Histórico linear e fácil de reverter (um commit por PR).
- (+) Toda mudança passa por revisão e, a partir da Aula 0.6, pela CI.
- (−) Os commits intermediários da branch são condensados no squash.
- (−) Funcionalidades grandes precisam ser quebradas em PRs pequenos.
