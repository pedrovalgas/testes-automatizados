# 🧪 Testes Automatizados em um CRUD com Spring Boot

Este projeto é um estudo focado em **testes automatizados** de uma aplicação CRUD de usuários feita em Spring Boot.  
O objetivo principal não é o CRUD em si, mas sim praticar como escrever **testes unitários (Service)** e **testes de integração leve (Controller)**.

---

## 🚀 Tecnologias usadas
- Java 17+
- Spring Boot
- JUnit 5
- Mockito
- Spring MockMvc (para testes de Controller)
- Maven

---

## 📌 Estratégia de Testes

### 1. Testes de Service (Unitários)
- Usando **JUnit 5 + Mockito**.  
- O `UsuarioRepository` é **mockado**.  
- Estrutura:  
  - `@ExtendWith(MockitoExtension.class)` → habilita Mockito  
  - `@Mock` → simula dependências  
  - `@InjectMocks` → injeta os mocks no service  

**Cenários testados:**
- Criar usuário → chama `repository.save` e retorna DTO correto.  
- Buscar por ID existente → retorna DTO.  
- Buscar por ID inexistente → lança exceção genérica (`RuntimeException`).  
- Atualizar usuário → altera campos não-nulos, salva e retorna DTO.  
- Deletar usuário → chama `repository.deleteById`.  

---

### 2. Testes de Controller (MockMvc)
- Usando **MockMvc** para simular requisições HTTP.  
- O `UsuarioService` é **mockado**.  
- Estrutura:  
  - `@WebMvcTest(UsuarioController.class)`  
  - `@MockBean` no service  
  - `mockMvc.perform(...)` para executar requisições  

**Cenários testados:**
- `POST /usuarios` → retorna 200 OK com JSON esperado.  
- `GET /usuarios/{id}` → retorna 200 OK quando o service encontra.  
- `PUT /usuarios/{id}` → retorna 200 OK com dados atualizados.  
- `DELETE /usuarios/{id}` → retorna 204 No Content.  

⚠️ Observação: Como ainda **não existe tratamento de exceções configurado**, quando o usuário não é encontrado o retorno é **erro 500 (Internal Server Error)**.  

---

## ▶️ Como rodar os testes

```bash```
mvn test

## 📖 Aprendizados até aqui

- Como estruturar testes unitários para a camada Service.
- Como isolar o Controller com MockMvc e mockar o Service.
- Diferença entre testes que passam (200) e testes que geram 500 por falta de tratamento.
- Importância de adicionar futuramente:
- @ControllerAdvice para mapear exceções → permitir 404.
- @Valid nos DTOs → permitir 400 (Bad Request).

