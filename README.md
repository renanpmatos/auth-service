## 🧠 **Design do Microsserviço de Autenticação**

### 🧩 **Responsabilidades do Auth Service**

- Cadastro de usuários
- Login e autenticação
- Emissão e validação de tokens JWT
- Consulta ao perfil do usuário autenticado
- Controle de roles (ex: `ROLE_USER`, `ROLE_ADMIN`)
- Encapsulamento da lógica de segurança (isolando do restante do sistema)

---
## 🎯 **Padrões de Projeto Aplicados**

### 1. **Service Layer Pattern**

Organizamos a lógica de negócio dentro de classes `@Service`, separando-a do controller.  
✅ Evita controllers inflados  
✅ Facilita testes unitários  
✅ Boa separação de responsabilidades

---
### 2. **DTO Pattern (Data Transfer Object)**

Criamos objetos como `RegisterRequest`, `LoginRequest`, `AuthResponse` para receber e enviar dados.  
✅ Desacopla os dados da camada HTTP da entidade `User`  
✅ Evita expor atributos sensíveis ou desnecessários

---
### 3. **Repository Pattern (Spring Data JPA)**

Spring já implementa esse padrão por nós via `JpaRepository`.  
✅ Acesso a dados desacoplado da lógica de negócio  
✅ Filtros e queries organizadas

---
### 4. **Strategy Pattern (implícito via JWT e Spring Security)**

No uso de JWT com filtros e autenticação customizada, aplicamos o strategy:

- `JwtAuthenticationFilter` → estratégia de autenticação baseada em header
- `AuthenticationManager` → interface com múltiplas implementações ✅ Flexível, fácil de estender pra OAuth2, API Key etc.

---
### 5. **Builder Pattern**

Usado nas entidades e DTOs com Lombok `@Builder`.  
✅ Criação fluente de objetos complexos  
✅ Evita construtores gigantes

---
### 6. **Factory (parcialmente)**

A lógica de geração de tokens JWT pode ser vista como um "serviço fábrica de tokens".

---
## ⚙️ Fluxo de Autenticação com JWT

```text
1. /auth/register     -> Controller -> AuthService -> UserRepository.save()
2. /auth/login        -> Controller -> AuthService -> validate password
                                              |
                                              -> JwtService.generateToken()
3. Protected Endpoints -> JwtAuthFilter -> JwtService.validateToken()
```

---
## 🔒 Sobre Autorização
Spring Security + JWT nos permite validar o token no filtro antes de chegar na controller. Isso mantém o serviço stateless e escalável.
#### ✅ **Vantagens de segurança com esse modelo**

1. **Stateless** – Tokens eliminam necessidade de sessão no backend (ideal pra microsserviços)
2. **Não expõe senha** – A senha é transmitida uma vez (no login) e nunca mais
3. **Token assinado (JWT)** – Evita alteração do payload por terceiros (se você proteger bem a `jwt.secret`)
4. **Facilita autorização baseada em roles**
5. **Isolamento** – O microserviço de autenticação fica separado dos outros, minimizando o impacto de vulnerabilidades