# ADR-0002: Configuração por perfis e variáveis de ambiente

- **Status:** Aceito
- **Data:** 2026-12-21

## Contexto

Precisamos que nossa aplicação possa ser executada sem alterar o código ao mudar de ambiente.
Dessa forma, a aplicação deve ser executada com sucesso mesmo em ambientes de desenvolvimento, teste ou produção.
E sem guardar as credenciais no repositório.

## Decisão

Adotamos os seguintes conjuntos de configuração.

- `application-dev.yaml` conjunto de configuração para o ambiente de desenvolvimento: lê as variáveis de ambiente do `.env` para ser executada junto com um banco de desenvolvimento;
- `application-prod.yaml` conjunto de configuração para o ambiente de produção: esconde os detalhes do health check;
- `application-test.yaml` conjunto de configuração para o ambiente de testes: usa valores fixos e fictícios, sem depender de um banco;
- `application.yaml` conjunto de configuração padrão do nosso sistema: se o perfil não é definido no momento da execução, a aplicação executa o perfil de desenvolvimento por padrão. Além disso, o `datasource` evita que credenciais sensíveis sejam salvas no histórico do Git e permite usar o mesmo código-fonte em ambientes diferentes, alterando apenas as variáveis externas.

## Alternativas consideradas

- Definir as variáveis no terminal antes de rodar: Descartada por ser necessário repetir a cada terminal novo;
- Configurar as variáveis na IDE: Descartada por ficar apenas na máquina do desenvolvedor, e outro desenvolvedor teria que descobrir as variáveis sozinho;

## Consequências

- (+) o mesmo JAR roda em qualquer ambiente;
- (+) o .env é a fonte única de configuração local, para o Compose e para a aplicação;
- (+) em produção, uma variável esquecida derruba a aplicação na inicialização, e não horas depois;
- (−) antes do primeiro uso, o desenvolvedor precisa criar o .env;
- (−) o teste de contexto, por enquanto, não valida a conexão com o banco.
