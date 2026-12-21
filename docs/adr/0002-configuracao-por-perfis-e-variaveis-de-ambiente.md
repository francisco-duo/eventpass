# ADR-0002: Configuração por perfis e variáveis de ambiente

- **Status:** Aceito
- **Data:** 2026-12-21

## Contexto:

Precisamos que nossa aplicação possa ser executada sem alterar o código ao mudar de ambiente.
Dessa forma, a aplicação deve ser executada com sucesso mesmo em ambientes de desenvolvimento, teste ou produção.

## Decisão

Adotamos três conjuntos de configuração.

- `application-dev.yaml` conjunto de configuração para o ambiente de desenvolvimento: carrega as variáveis de ambiente do `.env` para ser executada junto com um banco de desenvolvimento;
- `application-prod.yaml` conjunto de configuração para o ambiente de produção: esconde os detalhes do health check;
- `application-test.yaml` conjunto de configuração para o ambiente de testes: usa valores fixos e fictícios, sem depender de um banco;
- `application.yaml` conjunto de configuração padrão do nosso sistema: se o perfil não é definido no momento da execução, a aplicação executa o perfil de desenvolvimento por padrão. Além disso, o `datasource` evita que credenciais sensíveis sejam salvas no histórico do Git e permite usar o mesmo código-fonte em ambientes diferentes, alterando apenas as variáveis externas.

## Alternativas consideradas

- Definir as variáveis no terminal antes de rodar: Descartada por ser necessário repetir a cada terminal novo;
- Configurar as variáveis na IDE: Descartada por ficar apenas na máquina do desenvolvedor, e outro desenvolvedor teria que descobrir as variáveis sozinho;

## Consequências

- (+) O formato `CHAVE=VALOR` do `.env` é compatível com o formato `.properties` do Java.
- (-) Precisa ser restrito ao perfil de desenvolvimento.
