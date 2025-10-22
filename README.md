# 🚀 Java Spring SOLID principles demonstration

Descrição curta sobre o projeto. Aplicação **Java Spring Boot** de propósito geral, estruturada com **Arquitetura Hexagonal** e **DDD (Domain-Driven Design)**.

---

## 🛠 Tecnologias

- ☕ Java 21
- 🌱 Spring Boot 3.x
- ⚙️ Gradle
- 🧪 JUnit 5 / Mockito
- 🐳 Docker (opcional)
- 🗄 PostgreSQL/MySQL (opcional)

---

## 🏗 Arquitetura

### 🧩 Hexagonal (Ports & Adapters)

A aplicação segue o padrão hexagonal, separando:

- **Domain**: Entidades, agregados e regras de negócio.
- **Application**: Casos de uso e serviços de aplicação.
- **Adapters**:
    - **Inbound**: REST Controllers, GraphQL, CLI
    - **Outbound**: Repositórios, integração com APIs externas
- **Configuration**: Beans e configurações gerais do Spring  

[Controllers / API] -> [Application / Services] -> [Domain / Entities]
| ^
v |
[External Adapters / Repositories] -----

## S.O.L.I.D

🧱 S — Single Responsibility Principle (Responsabilidade Única)

Cada classe deve ter apenas um motivo para mudar.

No código:

PagamentoService só cuida da lógica de negócio de processar um pagamento.

PagamentoRepositoryMemory só lida com a persistência.

PagamentoController só expõe a API REST.

👉 Nenhuma classe mistura responsabilidades de camadas diferentes.
Se a regra de negócio mudar, mexe no service;
se mudar a persistência, mexe no repository;
se mudar o endpoint, mexe no controller.

🧩 O — Open/Closed Principle (Aberto para extensão, fechado para modificação)

O código deve permitir adicionar comportamentos novos sem alterar o existente.

No código:

O PagamentoService depende da interface PagamentoRepositoryPort.
Assim, se amanhã você quiser persistir no banco PostgreSQL, basta criar outro adapter:

@Repository
public class PagamentoRepositoryPostgres implements PagamentoRepositoryPort { ... }


Nenhuma linha do service precisa ser alterada.

Se quiser adicionar outro método de pagamento (ex: BOLETO), basta criar um novo valor em MetodoPagamento e ajustar a lógica de negócio — sem quebrar as estruturas existentes.

🧠 L — Liskov Substitution Principle (Substituição de Liskov)

Uma classe filha deve poder substituir a classe pai sem quebrar o comportamento esperado.

No código:

O PagamentoRepositoryMemory implementa PagamentoRepositoryPort.

Poderíamos trocar por outro repositório (banco real, API externa, etc.) sem alterar nada em ProcessarPagamentoService.

👉 Isso funciona porque o service só conhece a abstração (interface), não a implementação concreta.

🧩 I — Interface Segregation Principle (Segregação de Interfaces)

É melhor ter interfaces específicas e pequenas do que uma interface grande e genérica.

No código:

ProcessarPagamentoUseCase tem só um método: processar(Pagamento).

PagamentoRepositoryPort tem apenas o que um repositório precisa (salvar).

👉 Nada obriga as implementações a lidar com métodos inúteis.
Cada interface tem o tamanho exato da responsabilidade que precisa.

🔄 D — Dependency Inversion Principle (Inversão de Dependência)

O código de alto nível não deve depender de implementações concretas, e sim de abstrações (interfaces).

No código:

O PagamentoService depende de PagamentoRepositoryPort (interface), não da classe PagamentoRepositoryMemory.

O Spring injeta a implementação concreta via IoC (Inversion of Control).

```
@Service
public class PagamentoService implements ProcessarPagamentoUseCase {
private final PagamentoRepositoryPort pagamentoRepository;
...
}
```
👉 Assim, o serviço não sabe nem se o repositório é em memória, banco de dados, ou API — o que cumpre perfeitamente o “D” do SOLID.

💡 Resumo rápido:
Princípio	Onde aparece	O que garante
S	Controller, Service, Repository	Cada classe faz só uma coisa
O	Ports e adapters	Adicionar sem modificar código existente
L	Implementações de interfaces	Substituição livre sem quebrar comportamento
I	UseCase e RepositoryPort	Interfaces pequenas e focadas
D	Service depende de interface, não implementação	Baixo acoplamento e alta flexibilidade


---

## 📂 Estrutura de Pastas
```
src/
├── main/
│ ├── java/
│ │ └── com/seuprojeto/
│ │   ├── domain/ # 🧬 Entidades e regras de negócio
│ │   ├── application/ # ⚙️ Casos de uso e serviços
│ │   ├── adapters/
│ │   │ ├── inbound/ # 🌐 Controllers, APIs
│ │   │ └── outbound/ # 🔌 Repositórios, integrações externas
│ │   └── configuration/ # ⚙️ Beans e configurações do Spring
│ └── resources/ # 📁 Configurações, arquivos estáticos
└── test/
└── java/
└── com/seuprojeto/ # 🧪 Testes unitários e de integração
```

---

## 🏗 Como Compilar

```bash
./gradlew clean build
```

Windows:
```
gradlew.bat clean build
```
O .jar será gerado em build/libs.

▶️ Como Rodar
```
java -jar build/libs/nome-do-projeto-0.0.1-SNAPSHOT.jar
```

💡 Usando Docker:
```
docker build -t nome-do-projeto .
docker run -p 8080:8080 nome-do-projeto
```

🧪 Como Testar

Executar testes unitários e de integração:
```
./gradlew test
```
Relatórios estarão em build/reports/tests/test/index.html.

🚀 Como Implantar

1. Configurar variáveis de ambiente ou application.yml para banco, portas, etc.

2. Gerar o .jar via Gradle

3. Subir em servidor (Linux, Docker, Kubernetes, etc.):

```
scp build/libs/nome-do-projeto-0.0.1-SNAPSHOT.jar user@server:/app/
ssh user@server
java -jar /app/nome-do-projeto-0.0.1-SNAPSHOT.jar
```

Monitorar logs:

```
tail -f /app/logs/application.log
```

🤝 Contribuição

1. Fork do projeto
2. Criar branch feature/nome-da-feature
3. Commit e push
4. Abrir Pull Request

📄 Licença

MIT