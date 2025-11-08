# -Atividade-Programa-o-em-Java1
 Este repositório contém a implementação de sete programas em Java desenvolvidos para praticar entrada de dados, condições, loops, classes e operações matemáticas.
# Sistema de Gerenciamento de Veículos – Programação Orientada a Objetos

Este projeto implementa um sistema simples de gerenciamento de veículos utilizando conceitos essenciais de **Programação Orientada a Objetos (POO)**, incluindo:

- Classes abstratas 
- Herança 
- Encapsulamento 
- Métodos de acesso (getters/setters) 
- Sobrescrita de métodos

---

# Descrição das Classes

### **1. Veiculo (abstrata)**
Atributos:
- marca (public)
- modelo (public)
- ano (private)

Métodos:
- `getAno()` 
- `setAno(int ano)` 
- `informacoesVeiculo()` (abstrato)

---

### **2. Carro**
Herdado de Veiculo. 
Atributo adicional:
- `numeroPortas` (public)

Implementa:
- `informacoesVeiculo()` 
 → retorna marca, modelo, ano e número de portas.

---

### **3. Moto**
Herdado de Veiculo. 
Atributo adicional:
- `cilindrada` (private) 
- getters/setters

Implementa:
- `informacoesVeiculo()` 
 → retorna marca, modelo, ano e cilindrada.

---

### **4. Main**
Instancia um Carro e uma Moto, define os atributos e imprime suas informações.

---

# Como Executar

1. Entre na pasta `src/`
2. Compile os arquivos:
