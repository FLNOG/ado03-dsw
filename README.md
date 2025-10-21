# CarStore 🚗

Projeto de gerenciamento de carros, desenvolvido em **Spring Boot** com Thymeleaf e Bootstrap.  
Permite cadastrar, editar, remover e listar carros em uma interface administrativa e visualizar o catálogo publicamente.

---

## Tecnologias

- Java 17+
- Spring Boot 3.x
- Thymeleaf
- Bootstrap 5
- Maven
- H2 Database (ou qualquer banco configurado)
- Validation API (jakarta.validation)

---

## Estrutura do Projeto

```text
src/main/java/br/com/carstore
├── controller
│ ├── AdminController.java # Dashboard e CRUD admin
│ └── PublicController.java # Página pública
├── model
│ ├── Car.java
│ └── CarDTO.java
├── service
│ └── CarService.java # Lógica de negócio
└── repository
└── CarRepository.java # Acesso ao banco de dados

src/main/resources/templates
├── admin/
│ ├── dashboard.html
│ ├── car-form.html
│ └── car-edit.html
├── public/
│ └── home.html
├── fragments.html
└── index.html
```
---

## Funcionalidades

### Administração (`/admin/dashboard`)
- Listar todos os carros
- Adicionar novos carros (nome e cor)
- Editar carros existentes
- Remover carros

### Catálogo público (`/public/home`)
- Visualização da lista de carros disponível para qualquer usuário

---

## Rodando o Projeto

1. Clone o repositório:
```bash

git clone https://github.com/FLNOG/ado03-dsw.git
```

2. Entre na pasta do projeto:
```bash

cd carstore
```

3. Compile e rode:
```bash

mvn spring-boot:run
```

4. Acesse no navegador:
   - Admin: http://localhost:8080/admin/dashboard
   - Público: http://localhost:8080/public/home