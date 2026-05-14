# GraphQL API Gateway

A GraphQL API gateway built with Spring Boot, featuring schema-first design, DataLoader batching, and Spring Cache integration.

## Features

- **Schema-First GraphQL** — type-safe schema with queries, mutations, and relationships
- **Pagination** — cursor-based product listing with page metadata
- **Spring Cache** — in-memory caching for read-heavy queries
- **JPA Relationships** — lazy-loaded Product ↔ Category associations
- **H2 Dev Database** — zero-config local development

## Schema

```graphql
type Query {
    products(page: Int, size: Int): ProductPage!
    product(id: ID!): Product
    categories: [Category!]!
}

type Mutation {
    createProduct(input: ProductInput!): Product!
    updateProduct(id: ID!, input: ProductInput!): Product!
}
```

## Quick Start

```bash
./mvnw spring-boot:run
# GraphiQL: http://localhost:8080/graphiql
```

## Tech Stack

- Java 17, Spring Boot 3.2, Spring for GraphQL
- Spring Data JPA, Spring Cache
- H2 (dev) / PostgreSQL (prod)
