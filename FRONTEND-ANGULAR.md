# 🅰️ Integração Frontend Angular - KidAI História Infantil

> Guia para desenvolvimento do frontend Angular que consumirá as APIs do backend Java Spring Boot

## 🎯 Visão Geral

Este documento fornece as informações necessárias para desenvolver o frontend Angular que consumirá as APIs REST do backend KidAI História Infantil.

## 📡 APIs Disponíveis

### Base URL
```
http://localhost:8090/api
```

### 🏠 Endpoints de Histórias

#### 1. Buscar Todas as Histórias
```typescript
GET /api/historias
```

**Resposta:**
```typescript
interface ListaHistoriasDTO {
  historias: HistoriaDTO[];
  totalHistorias: number;
  tagsDisponiveis: string[];
  faixasEtariasDisponiveis: string[];
  paginaAtual: number;
  tamanhoPagina: number;
  totalPaginas: number;
  temProximaPagina: boolean;
  temPaginaAnterior: boolean;
}
```

#### 2. Histórias em Destaque
```typescript
GET /api/historias/destaque
```

**Resposta:**
```typescript
HistoriaDTO[] // Array com 4 histórias mais recentes
```

#### 3. Buscar com Filtros
```typescript
GET /api/historias/buscar?termoBusca={termo}&faixaEtaria={faixa}&tags={tag1,tag2}&ordenacao={tipo}&direcao={asc|desc}
```

**Parâmetros:**
- `termoBusca` (opcional): Termo para buscar no título, descrição ou autor
- `faixaEtaria` (opcional): "3-5 anos", "6-8 anos", "9-12 anos"
- `tags` (opcional): Lista de tags separadas por vírgula
- `ordenacao` (opcional): "titulo", "autor", "data_criacao" (padrão)
- `direcao` (opcional): "asc", "desc" (padrão)

#### 4. Busca Rápida
```typescript
GET /api/historias/busca-rapida?termo={termo}
```

#### 5. História por Slug
```typescript
GET /api/historias/{slug}
```

#### 6. Verificar Existência
```typescript
GET /api/historias/{slug}/existe
```

#### 7. Metadados
```typescript
GET /api/historias/metadados
```

## 📋 Interfaces TypeScript

### HistoriaDTO
```typescript
interface HistoriaDTO {
  id: string;
  slug: string;
  titulo: string;
  autor: string;
  imagemCapa: string;
  licao: string;
  faixaEtaria: string;
  descricao: string;
  paginas: string[];
  tags: string[];
  ativa: boolean;
  criadaEm: string; // ISO 8601 format
  atualizadaEm: string; // ISO 8601 format
}
```

### BuscarHistoriasDTO
```typescript
interface BuscarHistoriasDTO {
  termoBusca?: string;
  faixaEtaria?: string;
  tags?: string[];
  ordenacao?: 'titulo' | 'autor' | 'data_criacao';
  direcao?: 'asc' | 'desc';
  pagina?: number;
  tamanhoPagina?: number;
}
```

## 🔧 Serviços Angular Recomendados

### HistoriaService
```typescript
import { Injectable } from '@angular/core';
import { HttpClient, HttpParams } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class HistoriaService {
  private readonly baseUrl = 'http://localhost:8090/api/historias';

  constructor(private http: HttpClient) {}

  buscarTodasHistorias(): Observable<ListaHistoriasDTO> {
    return this.http.get<ListaHistoriasDTO>(this.baseUrl);
  }

  buscarHistoriasDestaque(): Observable<HistoriaDTO[]> {
    return this.http.get<HistoriaDTO[]>(`${this.baseUrl}/destaque`);
  }

  buscarComFiltros(filtros: BuscarHistoriasDTO): Observable<HistoriaDTO[]> {
    let params = new HttpParams();
    
    if (filtros.termoBusca) {
      params = params.set('termoBusca', filtros.termoBusca);
    }
    if (filtros.faixaEtaria) {
      params = params.set('faixaEtaria', filtros.faixaEtaria);
    }
    if (filtros.tags && filtros.tags.length > 0) {
      params = params.set('tags', filtros.tags.join(','));
    }
    if (filtros.ordenacao) {
      params = params.set('ordenacao', filtros.ordenacao);
    }
    if (filtros.direcao) {
      params = params.set('direcao', filtros.direcao);
    }

    return this.http.get<HistoriaDTO[]>(`${this.baseUrl}/buscar`, { params });
  }

  buscarPorSlug(slug: string): Observable<HistoriaDTO> {
    return this.http.get<HistoriaDTO>(`${this.baseUrl}/${slug}`);
  }

  verificarExistencia(slug: string): Observable<boolean> {
    return this.http.get<boolean>(`${this.baseUrl}/${slug}/existe`);
  }

  buscarMetadados(): Observable<ListaHistoriasDTO> {
    return this.http.get<ListaHistoriasDTO>(`${this.baseUrl}/metadados`);
  }

  buscaRapida(termo: string): Observable<HistoriaDTO[]> {
    const params = new HttpParams().set('termo', termo);
    return this.http.get<HistoriaDTO[]>(`${this.baseUrl}/busca-rapida`, { params });
  }
}
```

## 🎨 Componentes Sugeridos

### 1. Lista de Histórias
```typescript
// historia-lista.component.ts
export class HistoriaListaComponent implements OnInit {
  historias: HistoriaDTO[] = [];
  metadados: ListaHistoriasDTO | null = null;
  filtros: BuscarHistoriasDTO = {};
  carregando = false;

  constructor(private historiaService: HistoriaService) {}

  ngOnInit() {
    this.carregarHistorias();
    this.carregarMetadados();
  }

  carregarHistorias() {
    this.carregando = true;
    this.historiaService.buscarComFiltros(this.filtros)
      .subscribe({
        next: (historias) => {
          this.historias = historias;
          this.carregando = false;
        },
        error: (erro) => {
          console.error('Erro ao carregar histórias:', erro);
          this.carregando = false;
        }
      });
  }

  aplicarFiltros(novosFiltros: BuscarHistoriasDTO) {
    this.filtros = { ...this.filtros, ...novosFiltros };
    this.carregarHistorias();
  }
}
```

### 2. Detalhes da História
```typescript
// historia-detalhes.component.ts
export class HistoriaDetalhesComponent implements OnInit {
  historia: HistoriaDTO | null = null;
  carregando = false;
  paginaAtual = 0;

  constructor(
    private route: ActivatedRoute,
    private historiaService: HistoriaService
  ) {}

  ngOnInit() {
    const slug = this.route.snapshot.paramMap.get('slug');
    if (slug) {
      this.carregarHistoria(slug);
    }
  }

  carregarHistoria(slug: string) {
    this.carregando = true;
    this.historiaService.buscarPorSlug(slug)
      .subscribe({
        next: (historia) => {
          this.historia = historia;
          this.carregando = false;
        },
        error: (erro) => {
          console.error('Erro ao carregar história:', erro);
          this.carregando = false;
        }
      });
  }

  proximaPagina() {
    if (this.historia && this.paginaAtual < this.historia.paginas.length - 1) {
      this.paginaAtual++;
    }
  }

  paginaAnterior() {
    if (this.paginaAtual > 0) {
      this.paginaAtual--;
    }
  }
}
```

### 3. Filtros de Busca
```typescript
// historia-filtros.component.ts
export class HistoriaFiltrosComponent implements OnInit {
  @Output() filtrosAlterados = new EventEmitter<BuscarHistoriasDTO>();
  
  termoBusca = '';
  faixaEtariaSelecionada = '';
  tagsSelecionadas: string[] = [];
  
  tagsDisponiveis: string[] = [];
  faixasEtariasDisponiveis: string[] = [];

  constructor(private historiaService: HistoriaService) {}

  ngOnInit() {
    this.carregarMetadados();
  }

  carregarMetadados() {
    this.historiaService.buscarMetadados()
      .subscribe(metadados => {
        this.tagsDisponiveis = metadados.tagsDisponiveis;
        this.faixasEtariasDisponiveis = metadados.faixasEtariasDisponiveis;
      });
  }

  aplicarFiltros() {
    const filtros: BuscarHistoriasDTO = {
      termoBusca: this.termoBusca || undefined,
      faixaEtaria: this.faixaEtariaSelecionada || undefined,
      tags: this.tagsSelecionadas.length > 0 ? this.tagsSelecionadas : undefined
    };
    
    this.filtrosAlterados.emit(filtros);
  }

  limparFiltros() {
    this.termoBusca = '';
    this.faixaEtariaSelecionada = '';
    this.tagsSelecionadas = [];
    this.aplicarFiltros();
  }
}
```

## 🛣️ Rotas Sugeridas

```typescript
// app-routing.module.ts
const routes: Routes = [
  { path: '', redirectTo: '/historias', pathMatch: 'full' },
  { path: 'historias', component: HistoriaListaComponent },
  { path: 'historias/:slug', component: HistoriaDetalhesComponent },
  { path: 'buscar', component: HistoriaBuscaComponent },
  { path: '**', component: PaginaNaoEncontradaComponent }
];
```

## 🎨 Estilos e UX

### Recomendações de Design
- **Cards responsivos** para exibir histórias
- **Filtros laterais** ou em dropdown
- **Paginação** ou scroll infinito
- **Loading states** durante requisições
- **Estados vazios** quando não há resultados
- **Breadcrumbs** para navegação
- **Carrossel** para histórias em destaque

### Bibliotecas UI Recomendadas
- **Angular Material** - Componentes prontos
- **PrimeNG** - Componentes ricos
- **Bootstrap** - Grid system e utilitários
- **Tailwind CSS** - Utilitários CSS

## 🔧 Configuração HTTP

### Interceptor para CORS
```typescript
// cors.interceptor.ts
@Injectable()
export class CorsInterceptor implements HttpInterceptor {
  intercept(req: HttpRequest<any>, next: HttpHandler): Observable<HttpEvent<any>> {
    const corsRequest = req.clone({
      setHeaders: {
        'Content-Type': 'application/json',
        'Accept': 'application/json'
      }
    });
    
    return next.handle(corsRequest);
  }
}
```

### Tratamento de Erros
```typescript
// error.interceptor.ts
@Injectable()
export class ErrorInterceptor implements HttpInterceptor {
  intercept(req: HttpRequest<any>, next: HttpHandler): Observable<HttpEvent<any>> {
    return next.handle(req).pipe(
      catchError((error: HttpErrorResponse) => {
        let errorMessage = 'Erro desconhecido';
        
        if (error.error instanceof ErrorEvent) {
          errorMessage = `Erro: ${error.error.message}`;
        } else {
          switch (error.status) {
            case 404:
              errorMessage = 'Recurso não encontrado';
              break;
            case 500:
              errorMessage = 'Erro interno do servidor';
              break;
            default:
              errorMessage = `Erro ${error.status}: ${error.message}`;
          }
        }
        
        return throwError(() => errorMessage);
      })
    );
  }
}
```

## 🚀 Comandos para Início

```bash
# Criar novo projeto Angular
ng new kidai-historia-frontend
cd kidai-historia-frontend

# Adicionar Angular Material (opcional)
ng add @angular/material

# Gerar serviços
ng generate service services/historia

# Gerar componentes
ng generate component components/historia-lista
ng generate component components/historia-detalhes
ng generate component components/historia-filtros
ng generate component components/historia-card

# Instalar dependências adicionais
npm install @angular/common/http
```

## 📱 Responsividade

### Breakpoints Recomendados
- **Mobile**: < 768px
- **Tablet**: 768px - 1024px
- **Desktop**: > 1024px

### Grid Layout
```scss
.historias-grid {
  display: grid;
  gap: 1rem;
  
  @media (min-width: 768px) {
    grid-template-columns: repeat(2, 1fr);
  }
  
  @media (min-width: 1024px) {
    grid-template-columns: repeat(3, 1fr);
  }
  
  @media (min-width: 1200px) {
    grid-template-columns: repeat(4, 1fr);
  }
}
```

## 🔍 SEO e Acessibilidade

### Meta Tags Dinâmicas
```typescript
// Usar Angular Meta service para SEO
constructor(private meta: Meta, private title: Title) {}

atualizarMetaTags(historia: HistoriaDTO) {
  this.title.setTitle(`${historia.titulo} - KidAI História`);
  this.meta.updateTag({ name: 'description', content: historia.descricao });
  this.meta.updateTag({ property: 'og:title', content: historia.titulo });
  this.meta.updateTag({ property: 'og:description', content: historia.descricao });
  this.meta.updateTag({ property: 'og:image', content: historia.imagemCapa });
}
```

### Acessibilidade
- **Alt text** em todas as imagens
- **ARIA labels** em botões e controles
- **Navegação por teclado**
- **Contraste adequado**
- **Texto legível**

## 📊 Analytics (Opcional)

```typescript
// Tracking de eventos
trackHistoriaVisualizada(historia: HistoriaDTO) {
  // Google Analytics, Mixpanel, etc.
  gtag('event', 'historia_visualizada', {
    historia_id: historia.id,
    historia_titulo: historia.titulo,
    faixa_etaria: historia.faixaEtaria
  });
}
```

---

<div align="center">
  <p>🅰️ <strong>Frontend Angular</strong> para KidAI História Infantil</p>
  <p>Desenvolvido para consumir APIs REST do backend Java Spring Boot</p>
</div>
