# Lapr1-2526-DA03-Repo
# 🏜️ Modelação de Balanceamento de Carga com Sandpiles (LLBC)

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![ISEP](https://img.shields.io/badge/ISEP-LAPR1-blue?style=for-the-badge)
![Status](https://img.shields.io/badge/Status-Em%20Desenvolvimento-yellow?style=for-the-badge)

**Unidade Curricular:** Laboratório/Projeto I (LAPR1) - 2025/2026  
**Turma:** DA | **Grupo:** 03

---

## 📋 Sobre o Projeto

Este projeto consiste numa aplicação desenvolvida em **Java** para a empresa fictícia **Local Load Balancing Company (LLBC)**. O objetivo é simular e analisar o comportamento de redes de servidores distribuídos utilizando o **Modelo de Pilha de Areia Abeliana (Abelian Sandpile Model)**.

A aplicação modela uma rede de servidores como uma matriz, onde cada célula acumula tarefas (grãos de areia). Através de regras locais de "colapso" (toppling), estudamos como a carga se distribui, identificamos configurações estáveis e analisamos a resiliência do sistema.

### 🎯 Objetivos Principais
* **Simular** a distribuição de tarefas numa rede $n \times n$.
* **Visualizar** a propagação de carga através de **Mapas de Calor** (Heatmaps).
* **Analisar** a estabilidade do sistema usando o **Algoritmo de Burning de Dhar**.
* **Calcular** propriedades algébricas (Autovalores e Autovetores da Matriz Laplaciana Reduzida).

---
