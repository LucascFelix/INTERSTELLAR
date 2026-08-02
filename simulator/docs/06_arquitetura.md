# INTERSTELLAR: THE WAY HOME

# Documento 06 — Arquitetura do Projeto

Versão: 1.0

Status: Documento Interno de Desenvolvimento

---

# 1. Objetivo deste documento

Este documento define a arquitetura geral do projeto.

Seu objetivo é orientar a organização do código durante o desenvolvimento, mantendo uma estrutura simples, organizada e preparada para futuras expansões.

A arquitetura poderá evoluir conforme o projeto crescer, mas sempre deverá preservar a separação de responsabilidades.

---

# 2. Princípios Arquiteturais

Durante o desenvolvimento deverão ser respeitados os seguintes princípios:

* Cada classe deve possuir uma única responsabilidade.
* O código deve ser organizado por domínio.
* Evitar dependências desnecessárias.
* Priorizar composição quando apropriado.
* Implementar herança apenas quando existir uma relação "é um".
* Separar lógica de negócio da interface gráfica.

---

# 3. Organização Geral do Projeto

A estrutura inicial do projeto será:

```
src/
└── br/com/interstellar/
    │
    ├── app/
    ├── model/
    ├── controller/
    ├── service/
    ├── repository/
    ├── world/
    ├── combat/
    ├── item/
    ├── map/
    ├── util/
    └── ui/
```

---

# 4. Responsabilidade de Cada Pacote

## app

Responsável por iniciar o jogo.

Exemplo:

* Main

---

## model

Representa as entidades do universo.

Exemplos:

* Personagem
* Nick
* Criatura
* NPC
* Nave
* Planeta
* Item

Essas classes representam o domínio.

---

## controller

Coordena as ações do jogo.

Exemplos:

* GameController
* CombatController
* WorldController
* InventoryController

Os controllers organizam o fluxo do jogo.

---

## service

Implementa regras de negócio.

Exemplos:

* Sistema de combate
* Sistema de experiência
* Sistema de viagem
* Sistema de cura

Services não representam objetos do jogo.

Eles executam comportamentos.

---

## repository

Reservado para futuras necessidades.

Inicialmente poderá permanecer vazio.

No futuro poderá armazenar:

* saves
* arquivos
* banco de dados
* configurações

---

## world

Representa o universo do jogo.

Exemplos:

* Mundo
* SistemaPlanetario
* Planeta
* Região

---

## combat

Tudo relacionado ao combate.

Exemplos:

* Ataque
* Defesa
* Dano
* Habilidades

---

## item

Representa objetos coletáveis.

Exemplos:

* Armas
* Escudos
* Cristais
* Itens médicos

---

## map

Representa os mapas do jogo.

Exemplos:

* Tile
* Mapa
* Portal
* Obstáculo

---

## util

Classes auxiliares.

Exemplos:

* Constantes
* Geradores
* Utilitários

---

## ui

Interface gráfica.

Inicialmente poderá permanecer vazia.

Posteriormente poderá conter:

* menus
* HUD
* telas
* inventário
* animações

---

# 5. Separação de Responsabilidades

Exemplo correto:

Nick sabe atacar.

CombatService calcula o dano.

GameController controla o fluxo.

Map sabe onde estão os objetos.

Cada classe faz apenas sua parte.

---

# 6. Evolução da Arquitetura

O projeto será desenvolvido em etapas.

Primeira etapa:

* domínio
* combate
* exploração

Segunda etapa:

* mapas

Terceira etapa:

* interface gráfica

Quarta etapa:

* animações

Quinta etapa:

* áudio

---

# 7. Escalabilidade

A arquitetura deverá permitir adicionar:

* novos planetas;
* novas criaturas;
* novos equipamentos;
* novas armas;
* novos NPCs;

sem alterar significativamente as classes existentes.

---

# 8. Controle do Mundo

O jogo possuirá uma entidade responsável por controlar o universo.

Essa entidade será responsável por:

* iniciar mapas;
* controlar a troca entre planetas;
* controlar NPCs;
* controlar criaturas;
* controlar eventos.

O nome definitivo dessa classe será definido durante a modelagem do domínio.

Possíveis nomes:

* GameManager
* WorldManager
* UniverseManager

---

# 9. Organização do Código

Sempre que uma nova funcionalidade for criada, deve-se responder:

* A quem essa responsabilidade pertence?
* Essa classe realmente precisa existir?
* Essa responsabilidade já existe em outra classe?

Caso a resposta indique duplicação, a arquitetura deverá ser revisada.

---

# 10. Princípio Arquitetural

O código deve ser organizado para facilitar sua compreensão.

A arquitetura deve crescer junto com o jogo.

Código limpo, organizado e bem documentado é parte fundamental do projeto.