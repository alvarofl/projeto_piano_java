

#esse projeto consiste em desenvolver um piano na linguagem java puro, com maven e principios de solid.
    ##foi aplicado o conceito de solid na construção do projeto
    ##foi dividido em três partes, ui, core, sound.

Um **piano interativo de console**, desenvolvido em **Java 21**, com princípios **SOLID**, usando **MIDI** para tocar sons reais.

Permite tocar notas em tempo real (sem apertar Enter) diretamente pelo teclado do PC.  
Desenvolvido com arquitetura modular e código limpo — ideal para estudos de Java avançado, Clean Code e design orientado a interfaces.

---

##  Tecnologias Utilizadas

- **Java 21**
- **Maven** (gerenciador de dependências)
- **JLine 3** (para leitura de teclado sem buffer)

- **javax.sound.midi** (para síntese de som)
- **Padrões SOLID** aplicados

---

## 🗂️ Estrutura do Projeto

 
piano-console/
│
├── pom.xml # Arquivo de build e dependências Maven
├── src/
│ └── main/
│ └── java/
│ └── com/example/piano/
│ ├── Main.java # Ponto de entrada da aplicação
│ │
│ ├── core/ #  Regras de negócio

│ │ ├── Piano.java # Orquestra as notas e controla o SoundPlayer
│ │ └── PianoKey.java # Representa uma nota (nome e número MIDI)
│ │
│ ├── sound/ #  Camada de som (infraestrutura)

│ │ ├── SoundPlayer.java # Interface genérica para tocar sons
│ │ └── MidiPlayer.java # Implementação real usando MIDI
│ │
│ └── ui/ #  Interface do usuário
│ └── ConsoleUI.java # Controla entrada de teclado e interação
##  Arquitetura SOLID

O projeto segue **boas práticas de design**:

| Princípio | Aplicação |
|------------|------------|
| **S (Single Responsibility)** | Cada classe tem apenas uma responsabilidade (UI, som, lógica, etc). |
| **O (Open/Closed)** | É fácil adicionar novos tipos de som sem modificar código existente. |
| **L (Liskov Substitution)** | `SoundPlayer` pode ser substituído por qualquer implementação concreta. |
| **I (Interface Segregation)** | A interface `SoundPlayer` é enxuta e específica. |
| **D (Dependency Inversion)** | A classe `Piano` depende da abstração `SoundPlayer`, não da implementação. |

---

##  Mapeamento das Teclas

| Tecla | Nota | MIDI |
|-------|------|------|
| A | C  | 60 |
| W | C# | 61 |
| S | D  | 62 |
| E | D# | 63 |
| D | E  | 64 |
| F | F  | 65 |
| T | F# | 66 |
| G | G  | 67 |
| Y | G# | 68 |
| H | A  | 69 |
| U | A# | 70 |
| J | B  | 71 |

Pressione **Q** para sair.
