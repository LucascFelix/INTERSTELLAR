# INTERSTELLAR: THE WAY HOME

# Documento 07 — Modelo de Domínio

Versão: 0.1

Status: ⚠ Em elaboração

---

# Aviso

Este documento representa apenas a visão atual do domínio do jogo.

Sua estrutura deverá ser revisada conforme novas funcionalidades forem implementadas.

As entidades, relacionamentos e responsabilidades poderão sofrer alterações durante o desenvolvimento.

---

# Objetivo

Registrar as principais entidades do universo do jogo e seus relacionamentos.

Este documento servirá como referência para a modelagem das classes Java.

---

# Entidades Principais

## Jogador

Responsável por representar Dominic Carter (Nick).

Possíveis responsabilidades:

- movimentação
- exploração
- combate
- interação
- inventário

---

## Nave

Responsável pelas viagens entre planetas.

Possíveis responsabilidades:

- armazenar recursos
- selecionar destino
- transportar o jogador

---

## Planeta

Representa um mundo explorável.

Possíveis responsabilidades:

- mapa
- criaturas
- recursos
- NPCs
- chefe

---

## Criatura

Representa qualquer ser vivo hostil.

---

## NPC

Representa personagens não controlados pelo jogador.

Exemplos:

- curandeiros
- comerciantes
- sobreviventes

---

## Item

Classe base para objetos coletáveis.

Exemplos:

- Cristais
- armas
- kits médicos
- equipamentos

---

## Arma

Especialização de Item.

---

## Cristal de Energia

Especialização de Item.

---

## Equipamento

Especialização de Item.

---

# Relacionamentos (visão inicial)

Nick

↓

Nave

↓

Planetas

↓

NPCs

↓

Criaturas

↓

Itens

---

# Observação

A estrutura definitiva será construída conforme o desenvolvimento do projeto.