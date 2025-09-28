# 📚 KidAI História Infantil - Backend Java Spring Boot

> Sistema de histórias infantis educativas desenvolvido com Clean Architecture e padrão MVC

## 🎯 Visão Geral

O **KidAI História Infantil** é uma aplicação backend desenvolvida em Java Spring Boot que fornece APIs REST para gerenciar histórias infantis educativas. O sistema permite busca, filtros e visualização de conteúdo apropriado para diferentes faixas etárias (3-5 anos, 6-8 anos, 9-12 anos).

### ✨ Características Principais

- 🏗️ **Clean Architecture** - Separação clara de responsabilidades
- 🎯 **Padrão MVC** - Organização estruturada do código
- 🌐 **APIs REST** - Endpoints bem documentados
- 🔍 **Sistema de Busca** - Filtros por termo, faixa etária e tags
- 🐳 **Docker** - Containerização completa
- 📊 **MySQL** - Banco de dados robusto
- 🔄 **Flyway** - Migrações versionadas
- 📖 **Swagger** - Documentação interativa da API
- 🔒 **Spring Security** - Segurança e CORS configurados

## 🏗️ Arquitetura

```
┌─────────────────────────────────────────────────────────────┐
│                    PRESENTATION LAYER                        │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────────────┐  │
│  │ Controllers │  │    DTOs     │  │      Mappers        │  │
│  │   (REST)    │  │ (Transfer)  │  │   (Conversão)       │  │
│  └─────────────┘  └─────────────┘  └─────────────────────┘  │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                   APPLICATION LAYER                         │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────────────┐  │
│  │ Use Cases   │  │    DTOs     │  │   Interfaces        │  │
│  │ (Business   │  │ (Data       │  │   (Contracts)       │  │
│  │  Logic)     │  │ Transfer)   │  │                     │  │
│  └─────────────┘  └─────────────┘  └─────────────────────┘  │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                     DOMAIN LAYER                            │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────────────┐  │
│  │  Entities   │  │ Value       │  │   Domain            │  │
│  │ (Business   │  │ Objects     │  │   Services          │  │
│  │  Rules)     │  │             │  │                     │  │
│  └─────────────┘  └─────────────┘  └─────────────────────┘  │
└─────────────────────────────────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────┐
│                 INFRASTRUCTURE LAYER                        │
│  ┌─────────────┐  ┌─────────────┐  ┌─────────────────────┐  │
│  │Repositories │  │   Database  │  │   Configuration     │  │
│  │(Data Access)│  │   (MySQL)   │  │   (Spring Boot)     │  │
│  └─────────────┘  └─────────────┘  └─────────────────────┘  │
└─────────────────────────────────────────────────────────────┘
```

## 🚀 Início Rápido

### Pré-requisitos

- ☕ **Java 17+** - [Download](https://adoptium.net/)
- 📦 **Maven 3.8+** - [Download](https://maven.apache.org/download.cgi)
- 🐳 **Docker & Docker Compose** - [Download](https://www.docker.com/products/docker-desktop)

### Instalação e Execução

#### Windows
```bash
# Clone o repositório
git clone https://github.com/seu-usuario/kidai-historia-backend.git
cd kidai-historia-backend

# Execute o script de inicialização (como administrador recomendado)
iniciar-kidai.bat

# Para parar com segurança
parar-kidai.bat
```

#### Linux/macOS
```bash
# Clone o repositório
git clone https://github.com/seu-usuario/kidai-historia-backend.git
cd kidai-historia-backend

# Torne os scripts executáveis
chmod +x iniciar-kidai.sh parar-kidai.sh

# Execute o script de inicialização
./iniciar-kidai.sh

# Para parar com segurança
./parar-kidai.sh
```

#### Docker (Produção)
```bash
# Inicie todos os serviços
docker-compose up -d

# Verifique os logs
docker-compose logs -f app
```

### 🌐 Acesso aos Serviços

| Serviço | URL | Descrição |
|---------|-----|-----------|
| **API Backend** | http://localhost:8090 | Aplicação principal |
| **Swagger UI** | http://localhost:8090/swagger-ui.html | Documentação interativa |
| **MySQL Database** | localhost:3306 | Banco de dados (use DBeaver) |
| **Health Check** | http://localhost:8090/actuator/health | Status da aplicação |

### 🗄️ Conexão com DBeaver

| Parâmetro | Valor |
|-----------|-------|
| **Host** | localhost |
| **Porta** | 3306 |
| **Database** | kidai_historia |
| **Usuário** | kidai_usuario |
| **Senha** | kidai_senha_2024 |

## 📡 Endpoints da API

### 🏠 Histórias

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| `GET` | `/api/historias` | Buscar todas as histórias |
| `GET` | `/api/historias/destaque` | Histórias em destaque (4 primeiras) |
| `GET` | `/api/historias/metadados` | Tags e faixas etárias disponíveis |
| `GET` | `/api/historias/buscar` | Buscar com filtros |
| `GET` | `/api/historias/busca-rapida` | Busca rápida por termo |
| `GET` | `/api/historias/{slug}` | Buscar história por slug |
| `GET` | `/api/historias/{slug}/existe` | Verificar se história existe |

### 📋 Exemplos de Uso

#### Buscar todas as histórias
```bash
curl -X GET "http://localhost:8090/api/historias"
```

#### Buscar com filtros
```bash
curl -X GET "http://localhost:8090/api/historias/buscar?termoBusca=sereia&faixaEtaria=6-8%20anos&tags=aventura,coragem"
```

#### Buscar história específica
```bash
curl -X GET "http://localhost:8090/api/historias/a-pequena-sereia"
```

## 🗄️ Estrutura do Banco de Dados

### Tabelas Principais

- **`historias`** - Dados das histórias infantis
- **`historia_paginas`** - Páginas de cada história
- **`historia_tags`** - Tags das histórias
- **`usuarios`** - Usuários do sistema
- **`criancas`** - Crianças vinculadas aos usuários

### Modelo de Dados

```sql
-- Exemplo de estrutura da tabela histórias
CREATE TABLE historias (
    id VARCHAR(191) PRIMARY KEY,
    slug VARCHAR(191) UNIQUE NOT NULL,
    titulo VARCHAR(255) NOT NULL,
    autor VARCHAR(255) NOT NULL,
    imagem_capa VARCHAR(500) NOT NULL,
    licao TEXT NOT NULL,
    faixa_etaria VARCHAR(50) NOT NULL,
    descricao TEXT NOT NULL,
    ativa BOOLEAN DEFAULT TRUE,
    criada_em DATETIME DEFAULT CURRENT_TIMESTAMP,
    atualizada_em DATETIME DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP
);
```

## 🛠️ Desenvolvimento

### Estrutura do Projeto

```
src/
├── main/java/com/kidai/historia/
│   ├── dominio/                     # Camada de Domínio
│   │   ├── entidades/              # Entidades de negócio
│   │   ├── repositorios/           # Interfaces dos repositórios
│   │   └── servicos/               # Serviços de domínio
│   ├── aplicacao/                  # Camada de Aplicação
│   │   ├── dto/                    # Data Transfer Objects
│   │   ├── mappers/                # Conversores DTO ↔ Entidade
│   │   └── casos_uso/              # Casos de uso (Use Cases)
│   ├── infraestrutura/             # Camada de Infraestrutura
│   │   ├── repositorios/           # Implementações JPA
│   │   └── configuracao/           # Configurações Spring
│   └── apresentacao/               # Camada de Apresentação
│       └── controladores/          # Controllers REST
└── resources/
    ├── db/migration/               # Scripts Flyway
    └── application.yml             # Configurações da aplicação
```

### Comandos Úteis

```bash
# Compilar o projeto
mvn clean compile

# Executar testes
mvn test

# Executar aplicação
mvn spring-boot:run

# Executar migrações
mvn flyway:migrate

# Gerar JAR
mvn clean package

# Executar com perfil específico
mvn spring-boot:run -Dspring-boot.run.profiles=development
```

### Perfis de Configuração

- **`development`** - Desenvolvimento local com logs detalhados
- **`test`** - Testes com banco H2 em memória
- **`production`** - Produção com configurações otimizadas
- **`docker`** - Execução em containers Docker

## 🔧 Configuração

### Variáveis de Ambiente

```bash
# Banco de dados
DATABASE_URL=jdbc:mysql://localhost:3306/kidai_historia
DATABASE_USERNAME=kidai_usuario
DATABASE_PASSWORD=kidai_senha_2024

# Aplicação
SERVER_PORT=8090
SPRING_PROFILES_ACTIVE=development

# CORS
APP_CORS_ALLOWED_ORIGINS=http://localhost:3000,http://localhost:4200
```

### Docker Compose

O projeto inclui configuração otimizada do Docker Compose com:

- **MySQL 8.0** - Banco de dados principal (gerenciado via DBeaver)
- **Aplicação Spring Boot** - Backend da API (opcional, para produção)

## 🧪 Testes

```bash
# Executar todos os testes
mvn test

# Executar testes com relatório de cobertura
mvn test jacoco:report

# Executar apenas testes unitários
mvn test -Dtest="*UnitTest"

# Executar apenas testes de integração
mvn test -Dtest="*IntegrationTest"
```

## 📊 Monitoramento

### Health Checks

- **Aplicação**: http://localhost:8090/actuator/health
- **Banco de dados**: Verificação automática de conectividade
- **Docker**: Health checks configurados nos containers

### Métricas

- **Prometheus**: http://localhost:8090/actuator/prometheus
- **Métricas JVM**: http://localhost:8090/actuator/metrics

## 🔒 Segurança

- **CORS** configurado para desenvolvimento
- **Spring Security** com endpoints públicos para histórias
- **Validação** de entrada em todos os endpoints
- **Sanitização** de dados de busca

## 🚀 Deploy

### Produção com Docker

```bash
# Build da imagem
docker build -t kidai-historia-backend .

# Executar em produção
docker-compose -f docker-compose.prod.yml up -d
```

### CI/CD

O projeto está preparado para integração com:

- **GitHub Actions**
- **Jenkins**
- **GitLab CI**

## 🤝 Contribuição

1. Fork o projeto
2. Crie uma branch para sua feature (`git checkout -b feature/nova-funcionalidade`)
3. Commit suas mudanças (`git commit -am 'Adiciona nova funcionalidade'`)
4. Push para a branch (`git push origin feature/nova-funcionalidade`)
5. Abra um Pull Request

## 📝 Licença

Este projeto está licenciado sob a Licença MIT - veja o arquivo [LICENSE](LICENSE) para detalhes.

## 📞 Suporte

- **Email**: contato@kidai.com
- **Documentação**: http://localhost:8090/swagger-ui.html
- **Issues**: [GitHub Issues](https://github.com/seu-usuario/kidai-historia-backend/issues)

---

<div align="center">
  <p>Desenvolvido com ❤️ pela equipe KidAI</p>
  <p>© 2024 KidAI História Infantil. Todos os direitos reservados.</p>
</div>
