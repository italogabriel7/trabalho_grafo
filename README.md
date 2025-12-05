#  Grafo de Rotas Reais entre Cidades — BFS e Dijkstra

**Aluno:** Ítalo Gabriel Oliveira Gomes  
**Curso:** Engenharia de Software – UNIFSA  
**Disciplina:** Estrutura de Dados  
**Professor:** Anderson Soares  

---

##  Sobre o Projeto

Este projeto implementa uma **estrutura de grafo** em Java para representar **rotas reais entre cidades** do Piauí e Maranhão, utilizando distâncias rodoviárias reais (Google Maps).

O sistema permite:

- Criar e manipular um grafo de cidades  
- Adicionar e remover vértices (cidades)  
- Adicionar e remover arestas (rotas com distância em km)  
- Exibir o grafo completo  
- Executar algoritmos clássicos de grafos:
  - **BFS (Busca em Largura)**
  - **Dijkstra (menor caminho em grafos com peso)**

O grafo é **não-direcionado**, pois rotas entre cidades funcionam nos dois sentidos.

---

##  Cidades Utilizadas no Grafo

As cidades escolhidas são reais, com suas respectivas populações relevantes e distâncias rodoviárias verdadeiras:

- **Teresina (PI)**
- **Timon (MA)**
- **Altos (PI)**
- **Campo Maior (PI)**
- **União (PI)**

---

##  Rotas e Distâncias Reais (Google Maps)

| Rota | Distância |
|------|-----------|
| Teresina → Altos | 40 km |
| Altos → Campo Maior | 37 km |
| Teresina → Timon | 7 km |
| Teresina → União | 56 km |
| Altos → União | 45 km |
| Campo Maior → União | 76 km |

Todas essas informações foram usadas como **pesos do grafo** (double).

---

##  Estrutura do Grafo

A implementação usa:

```java
Map<String, Map<String, Double>>
Cada vértice (cidade) mapeia para uma lista de vizinhos com suas distâncias.

Funcionalidades Implementadas
 Requisitos mínimos
Representação do grafo (lista de adjacência)

Adicionar vértice

Adicionar aresta (não-direcionada)

Remover vértice

Remover aresta

Exibir o grafo

Caso de uso real (rotas entre cidades)

 Funcionalidades avançadas
BFS – ordem de visita + nível de cada cidade

Dijkstra – menor caminho com pesos reais

 Como Executar
Abra o projeto no Eclipse ou qualquer IDE Java.

Certifique-se de que as classes estão no pacote:


br.grafo.rotas
Execute o arquivo:

css

Main.java
Use o menu interativo no console.

 Exemplo de Execução
Carregar grafo real
makefile

Opção: 6
Grafo de exemplo carregado!
Exibir grafo
rust

=== GRAFO ATUAL ===
Timon -> Teresina(7.0)
Teresina -> Timon(7.0), Altos(40.0), Uniao(56.0)
Campo Maior -> Altos(37.0), Uniao(76.0)
Altos -> Teresina(40.0), Campo Maior(37.0), Uniao(45.0)
Uniao -> Teresina(56.0), Campo Maior(76.0), Altos(45.0)
===================
 BFS – Exemplo
Executando BFS a partir de Teresina:

yaml

Ordem de visita: [Teresina, Timon, Altos, Uniao, Campo Maior]
Níveis:
Teresina: 0
Timon: 1
Altos: 1
Uniao: 1
Campo Maior: 2
 Dijkstra – Menor Caminho
Origem: Teresina
Destino: União

rust

Teresina -> Uniao
Distância total: 56.0 km
 Mapa ASCII das Rotas


                     ┌───────────────────────┐
                     │     Campo Maior       │
                     └───────────────────────┘
                                ▲
                                │ 37 km
                                │
                     ┌───────────────────────┐
                     │         Altos         │
                     └───────────────────────┘
                        ▲                ▲
                        │ 40 km          │ 45 km
                        │                │
        ┌──────────────────────────┐    ┌───────────────────────┐
        │        Teresina          │----│         Uniao         │
        └──────────────────────────┘ 56 └───────────────────────┘
                   ▲
                   │ 7 km
                   ▼
         ┌──────────────────────────┐
         │          Timon           │
         └──────────────────────────┘
 Vídeo Demonstrativo
Link do vídeo:
(https://youtu.be/YWaecWmStVU)

No vídeo são demonstrados:

✔ Execução do menu
✔ Exibição do grafo
✔ BFS com níveis
✔ Menor caminho usando Dijkstra
✔ Explicação das distâncias reais entre cidades

📜 Licença / Autoria
Projeto desenvolvido por:
Ítalo Gabriel Oliveira Gomes – UNIFSA

Uso exclusivamente educacional e acadêmico.


