# Interfaces Gráficas Desktop com Java Swing ☕🖥️

Repositório dedicado aos exercícios e projetos desenvolvidos a partir dos estudos e leituras da Unidade Curricular de **Desenvolvimento e Organização de Interface Gráfica para Aplicações Desktop**, do curso Técnico em Desenvolvimento de Sistemas do **Senac**.

---

## 📂 Projetos e Exercícios

### 01. Calculadora de IMC (`JOptionPane`)
Primeiro exercício prático desenvolvido após a leitura inicial da UC, utilizando **Java** e **Java Swing** no NetBeans. A aplicação solicita nome, peso e altura por meio de caixas de diálogo gráficas e exibe a classificação do Índice de Massa Corporal (IMC).

**Conceitos aplicados:**
* Entrada e saída de dados com `JOptionPane`
* Conversão de tipos (`String` para `double`)
* Estruturas condicionais (`if / else if / else`)

**Demonstração:**
<img width="1165" height="812" alt="image" src="https://github.com/user-attachments/assets/02238dcd-b184-4608-8e6e-d9559051419a" />

---

---

### 02. Janela Interativa de Boas-Vindas (`JFrame` + `ActionListener`)
Aplicação desktop com interface gráfica que captura o nome digitado pelo usuário em um campo de texto e exibe uma mensagem personalizada ao clicar no botão.

**Conceitos aplicados:**
* Criação de janela principal e componentes (`JFrame`, `JLabel`, `JTextField`, `JButton`)
* Organização visual com `FlowLayout`
* Separação da lógica de eventos em classe dedicada (`AcaoBotao implements ActionListener`)
* Sobrescrita (`@Override`) e implementação do método `actionPerformed` para executar a resposta ao clique
* Captura de dados com `getText()`

**Demonstração:**
<img width="830" height="931" alt="image" src="https://github.com/user-attachments/assets/49f0de20-9e88-4edb-ab41-1799f70dfe80" />

---

### 03. Calculadora de IMC com Interface Gráfica (`JFrame` + `ActionListener`)
Evolução do primeiro exercício, transformando a entrada via caixas sequenciais em uma janela única e interativa com múltiplos campos de entrada e botão de ação.

**Conceitos aplicados:**
* Construção de formulário completo com múltiplos `JLabel` e `JTextField`
* Separação de responsabilidades entre tela (`ImcTela`) e lógica do evento (`BotaoCalcular`)
* Captura e conversão de múltiplos dados (`getText()` + `Double.parseDouble()`)
* Cálculo e classificação condicional com exibição dinâmica via `JOptionPane`

**Demonstração:**
<img width="873" height="933" alt="image" src="https://github.com/user-attachments/assets/b652bf5f-0e6e-4f80-8728-fe63cb752da8" />

---

### 04. Cálculo de Venda com Desconto Condicional (`JFrame` + `JOptionPane`)
Aplicação desktop para cálculo de vendas que solicita um percentual de desconto via caixa de diálogo apenas quando o valor informado ultrapassa R$ 500,00.

**Conceitos aplicados:**
* Construção de interface com `JFrame`, `FlowLayout`, `JLabel`, `JTextField` e `JButton`
* Separação de responsabilidades entre tela (`LojaTela`) e evento (`AcaoBotao implements ActionListener`)
* Estrutura condicional (`if`) combinando entrada via janela principal e via `JOptionPane.showInputDialog`
* Conversão de tipos (`Double.parseDouble`) e cálculo percentual

**Demonstração:**
<img width="848" height="929" alt="image" src="https://github.com/user-attachments/assets/1ffacebb-1ef0-4b3c-a6d9-a6debf8f016c" />
<img width="973" height="937" alt="image" src="https://github.com/user-attachments/assets/589ee584-4f06-4256-b235-6c7eb8fac4a3" />
<img width="997" height="938" alt="image" src="https://github.com/user-attachments/assets/bd9a85b7-e833-42fb-8133-e4953e9c6969" />

---

### 05. Portal do Aluno (Arquitetura em Camadas + Multi-telas) 🚧 *(Em andamento)*

Aplicação desktop que simula um portal acadêmico, organizada em pacotes (`model` e `telas`) aplicando conceitos de Programação Orientada a Objetos, Tratamento de Exceções e Interface Gráfica no NetBeans.

**Conceitos aplicados até o momento:**

- Organização do projeto em pacotes (`model` com `Aluno` e `ListaAluno`; `telas` com `TelaInicial`, `Cadastro` e `Listagem`)
- Encapsulamento de dados na classe `Aluno` e armazenamento em memória com `ArrayList` (`ListaAluno`)
- Navegação entre janelas (`JFrame`) com botões de ação e retorno
- Construção de formulário de cadastro com `JLabel`, `JTextField`, `JComboBox` e `JButton`
- Validação de entradas e tratamento de exceções (`try / catch`)
- *(Próxima etapa)* Implementação da tabela dinâmica (`JTable` + `DefaultTableModel`) na tela `Listagem`

**Demonstração:** 
<img width="1915" height="1026" alt="Captura de tela 2026-12-29 222302" src="https://github.com/user-attachments/assets/59a9aad0-93c0-4b28-80bc-0dc2918e5aa2" />

