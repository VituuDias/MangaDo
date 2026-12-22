# Requisitos: MangaDo

Versão 1.0 · 22 de dezembro de 2026

## 1. Visão geral

Sistema web pessoal para registrar os mangás, manhwas e manhuas que o usuário está lendo ou já leu. O objetivo é manter o histórico em um único lugar, para que ele não se perca quando uma plataforma de leitura sair do ar.

## 2. Escopo

**Incluído:** conta única com recuperação de senha, busca de obras no MyAnimeList (com capa), cadastro manual quando a obra não for encontrada, progresso de leitura, status, filtros, links das plataformas e backup.

**Fora desta versão:** leitura de capítulos dentro do sistema, captura automática do que é lido em outros sites, recursos sociais e aplicativo de celular.

**Premissas:** há um único usuário, dono do acervo. O MyAnimeList é apenas a fonte dos dados das obras; o progresso fica salvo no próprio sistema.

## 3. Requisitos funcionais

| ID | Requisito | Prioridade |
| --- | --- | --- |
| RF01 | Criar a conta única no primeiro acesso (usuário, e-mail e senha) | Alta |
| RF02 | Entrar e sair da conta | Alta |
| RF03 | Adicionar obra a partir do resultado da busca no MyAnimeList, preenchendo título, títulos alternativos, tipo e capa | Alta |
| RF04 | Editar e excluir obra | Alta |
| RF05 | Atualizar o último capítulo lido, com botão de +1 | Alta |
| RF06 | Alterar status: Lendo, Concluído, Pausado, Abandonado, Quero ler | Alta |
| RF07 | Buscar no acervo por título, incluindo títulos alternativos | Alta |
| RF08 | Filtrar por tipo e status e ordenar por título ou última leitura | Média |
| RF09 | Guardar um ou mais links de plataformas por obra e marcar os que caíram | Média |
| RF10 | Registrar nota (0 a 10) e anotações | Baixa |
| RF11 | Exportar e importar o acervo em arquivo JSON | Alta |
| RF12 | Buscar obras no MyAnimeList pelo título | Alta |
| RF13 | Cadastrar manualmente a obra não encontrada, com título, tipo e capa opcional por link | Alta |
| RF14 | Recuperar a senha por link enviado ao e-mail da conta | Alta |

## 4. Requisitos não funcionais

| ID | Categoria | Requisito |
| --- | --- | --- |
| RNF01 | Usabilidade | Interface responsiva, utilizável no navegador do celular |
| RNF02 | Usabilidade | Atualizar o capítulo em no máximo 2 cliques a partir da tela inicial |
| RNF03 | Segurança | Senha armazenada apenas como hash (bcrypt ou Argon2) |
| RNF04 | Segurança | Acesso por HTTPS e todas as telas do acervo protegidas por login |
| RNF05 | Desempenho | Lista com até 1.000 obras carregada em menos de 2 segundos |
| RNF06 | Confiabilidade | Dados em banco persistente, com backup exportável pelo usuário |

**Integrações:** a busca usa a [API oficial do MyAnimeList](https://myanimelist.net/apiconfig/references/api/v2), que exige registrar o app para obter um Client ID. O Client ID fica apenas no servidor. Se a API estiver fora do ar, o cadastro manual e o acervo continuam funcionando. O link de recuperação de senha expira em 30 minutos, vale uma única vez e depende de um serviço de envio de e-mail.

## 5. Regras de negócio

- **RN01:** o sistema permite apenas uma conta. Depois de criada, o cadastro é desativado.
- **RN02:** o título é obrigatório, e o sistema avisa quando já existe obra com o mesmo nome.
- **RN03:** o capítulo lido não pode ser negativo e aceita decimais (ex.: 10.5).
- **RN04:** marcar um link como fora do ar não apaga a obra nem o progresso.
- **RN05:** excluir uma obra exige confirmação.

**Regras da integração:** a mesma obra do MyAnimeList não pode ser adicionada duas vezes. Os dados importados são copiados para o sistema e podem ser editados.

## 6. Casos de uso principais

**UC01, Adicionar obra.** O usuário busca o título no MyAnimeList, escolhe o resultado, define status e capítulo e salva. Se não encontrar, escolhe “Cadastrar manualmente”.

**UC02, Atualizar progresso.** O usuário localiza a obra e toca em +1 ou digita o capítulo. O sistema salva o número e a data da leitura.

**UC03, Trocar de plataforma.** O usuário marca o link antigo como fora do ar e adiciona o novo. O progresso é mantido.

**UC04, Fazer backup.** O usuário escolhe “Exportar” e recebe um arquivo JSON com todo o acervo.

**UC05, Recuperar senha.** O usuário informa o e-mail, recebe o link e define uma nova senha.

## 7. Diagramas

### 7.1 Casos de uso

*Diagram: Um único ator usa todas as funções (casos de uso)*

+ Usuário
+ Entrar e recuperar senha
+ Adicionar obra (MAL ou manual)
+ Atualizar capítulo lido
+ Alterar status
+ Buscar e filtrar
+ Gerenciar links
+ Exportar e importar backup
+ Entrar e recuperar senha — Adicionar obra (MAL ou manual), Atualizar capítulo lido, Alterar status, Buscar e filtrar, Gerenciar links, Exportar e importar backup

### 7.2 Modelo de dados

*Diagram: A obra é o centro do modelo de dados (modelo de dados)*

+ Usuario · id, nome\_usuario, email · senha\_hash
+ Obra
  + id, usuario\_id, mal\_id (opcional)
  + titulo, tipo, capa\_url
  + status
  + capitulo\_atual (decimal)
  + nota, anotacoes
  + ultima\_leitura
  + criado\_em
+ Link · id, obra\_id · plataforma, url · fora\_do\_ar
+ TituloAlternativo · id, obra\_id, titulo
+ 1 : N
+ Usuario — Obra: 1 : N
+ Obra — Link
+ Obra — TituloAlternativo: 1 : N

### 7.3 Fluxo de registro de leitura

*Diagram: Registrar uma leitura leva poucos passos (fluxo de leitura)*

+ Entrar na conta
+ Buscar a obra
+ Existe?
+ Buscar no MAL ou criar
+ Tocar +1 ou digitar
+ Salvar capítulo e data
+ Entrar na conta → Buscar a obra
+ Buscar a obra → Existe?
+ Existe? → Tocar +1 ou digitar: sim
+ Existe? → Buscar no MAL ou criar: não
+ Buscar no MAL ou criar → Tocar +1 ou digitar
+ Tocar +1 ou digitar → Salvar capítulo e data

## 8. Pontos a confirmar

- Qual serviço será usado para enviar o e-mail de recuperação?
- Conferir os termos de uso da API do MyAnimeList ao registrar o app.

## 9. Tecnologias

| Camada | Tecnologia | Situação |
| --- | --- | --- |
| Front-end | Vue.js | Definida |
| Back-end | Java | Definida |
| Framework | Spring Boot (API REST, Spring Security) | Sugerida |
| Banco de dados | PostgreSQL | Sugerida |

O front-end em Vue.js conversa apenas com a API em Java. A API em Java acessa o banco, chama o MyAnimeList e envia o e-mail de recuperação.
