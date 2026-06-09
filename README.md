# 🌍 Debris Risk Map API

Uma API REST completa para simulação, monitoramento e análise de detritos espaciais e riscos de colisão em órbita terrestre. Este projeto serve como backend para visualização de objetos orbitais (satélites e detritos), geração de alertas de colisão, zonas de risco e simulação do avanço no tempo (ex: Síndrome de Kessler).

## Integrantes

- Gustavo Atanazio, 559098
- Matheus Vinícius, 555177
- Dayana Quispe, 558023
- Nicolas Borges, 556617
- Gustavo Coelho, 556289

## 💡 Motivação

Com o aumento exponencial de lançamentos de satélites (como as constelações Starlink) e a acumulação de detritos de missões passadas, o espaço orbital da Terra está ficando cada vez mais congestionado. Este projeto foi concebido para fornecer uma plataforma de dados simulados que permite visualizar objetos no espaço, calcular riscos de impacto e entender o comportamento de satélites e "lixo espacial" através de simulações controladas no tempo.

## 🛠 Ferramentas Usadas

O projeto foi construído utilizando as mais recentes tecnologias do ecossistema Java:

* **Java 25**: Linguagem principal.
* **Spring Boot 4.0.6**: Framework principal da aplicação.
    * **Spring Web MVC**: Criação dos endpoints REST.
    * **Spring Data JPA**: Abstração de persistência e mapeamento objeto-relacional (ORM) com Hibernate.
    * **Spring Validation**: Validações de payload via especificações Jakarta.
* **PostgreSQL**: Banco de dados relacional.
* **Docker Compose**: Orquestração simplificada do banco de dados para ambiente de desenvolvimento.
* **Lombok**: Redução de boilerplate (Getters, Setters, Builders, etc).
* **Maven**: Gerenciamento de dependências e build.

## 📂 Organização do Projeto

O código segue a arquitetura em camadas padrão do Spring Boot:

* `models/`: Entidades JPA representando as tabelas do banco de dados e Enums do domínio (Ex: `Satellite`, `Debris`, `Alert`, `SimulationState`).
* `repositories/`: Interfaces do Spring Data JPA para comunicação direta com o banco.
* `services/`: Regras de negócio, tratamento transacional (`@Transactional`) e orquestração de chamadas.
* `controllers/`: Exposição da API REST, mapeamento de rotas (`@RestController`) e delegação para os serviços.
* `DTO/`: Data Transfer Objects (Records) para entrada e saída de dados, garantindo que as entidades do banco não vazem para a resposta REST. Separados por contexto (Ex: `AlertResponseDTO`, `SimulationAdvanceRequestDTO`).
* `exceptions/`: Tratamento global de erros (`GlobalExceptionHandler`) e classes customizadas (`ResourceNotFoundException`, etc), garantindo respostas JSON padronizadas.
* `config/`: Configurações gerais como regras de CORS (`CorsConfig`).

## 🛡️ Validações e Tratamento de Erros

* **Validação de Entrada**: O uso de anotações do pacote `jakarta.validation` (`@NotNull`, `@Min`, etc) garante que payloads malformados não alcancem os serviços. Exemplo na simulação: `SimulationAdvanceRequestDTO`.
* **Tratamento Global (`@RestControllerAdvice`)**: Qualquer exceção na aplicação (404 Not Found, 400 Bad Request por validação, 422 Unprocessable Content) é interceptada e convertida em um formato padrão `ErrorResponse`, facilitando a integração do Front-end.

## 🚀 Como Rodar o Projeto Localmente

### Pré-requisitos
* Java JDK 25 instalado
* Docker e Docker Compose instalados (para rodar o banco)

### Passo a passo

1. **Clone o repositório e acesse a pasta:**
   ```bash
   cd Debris-Risk-Map-API
   ```

2. **Inicie o Banco de Dados:**
   Como o projeto utiliza o `spring-boot-docker-compose`, ao rodar a aplicação, o Spring Boot cuidará de levantar os containers definidos no `compose.yaml` automaticamente. Se preferir rodar manualmente antes:
   ```bash
   docker-compose up -d
   ```

3. **Inicie a aplicação Spring Boot:**
   Utilize o Maven Wrapper já incluso no projeto:
   No Windows:
   ```cmd
   mvnw.cmd spring-boot:run
   ```
   No Linux/Mac:
   ```bash
   ./mvnw spring-boot:run
   ```

4. **População do banco:**
   Graças às configurações do `application.yaml`, as tabelas serão geradas automaticamente pelo Hibernate (`ddl-auto: create`) e dados iniciais serão injetados pelo arquivo `src/main/resources/db/data.sql`.

A API estará disponível em `http://localhost:8080`.

## 📡 Visão Geral da API

A aplicação expõe endpoints para:

* `/objects`, `/satellites`, `/debris`: Consulta paginada de objetos espaciais e filtros por risco e categoria.
* `/orbits`: Trajetórias orbitais baseadas em parâmetros keplerianos.
* `/alerts`: Notificações de eventos e riscos iminentes de colisão.
* `/risk-zones`: Mapeamento de zonas densamente ocupadas no globo.
* `/analytics/summary`: Métricas agregadas de toda a base.
* `/scenarios` e `/simulation`: Máquina de tempo para avançar a simulação e aplicar cenários extremos.

*A documentação detalhada (Schema e DTOs) de todos os endpoints está disponível no arquivo `api_specification.md` gerado nos artefatos da plataforma.*
