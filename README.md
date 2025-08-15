# Desafio Técnico – Microsserviços (Spring Boot + Spring Cloud)

Quatro aplicações:
- **discovery-server** (Eureka) — porta `8761`
- **api-gateway** (Spring Cloud Gateway + filtro de token) — porta `8700`
- **product-service** — porta `8101` (H2, CRUD `/produtos`)
- **order-service** — porta `8201` (simulador de pedidos `/pedidos`)

## Como executar
1. Requisitos: Java 17+ e Maven 3.9+
2. Em terminais separados, iniciar na ordem:
   ```bash
   cd discovery-server && mvn spring-boot:run
   cd api-gateway && mvn spring-boot:run
   cd product-service && mvn spring-boot:run
   cd order-service && mvn spring-boot:run
   ```
3. Acessos:
   - Eureka: http://localhost:8761
   - API Gateway:
     - `GET/POST/PUT/DELETE http://localhost:8700/produtos`
     - `POST http://localhost:8700/pedidos`
   > **Autenticação**: enviar header `Authorization: Bearer secrettoken123` (fixo, apenas no gateway).
4. H2 Console (product-service): http://localhost:8101/h2-console (JDBC URL: `jdbc:h2:mem:produtosdb`, user: `sa`, senha em branco).

## Rotas via Gateway
- `/produtos/**` -> `product-service`
- `/pedidos/**` -> `order-service`

## Notas
- `order-service` usa `@LoadBalanced RestTemplate` para comunicação via Eureka.
- `product-service` persiste em `H2` em memória.
- O Gateway valida o token antes de rotear.
