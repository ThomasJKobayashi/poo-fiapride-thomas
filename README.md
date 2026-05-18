# Projeto FiapRide - Thomas

## 📊 Informações do Aluno

- **Nome:** Thomas
- **RM:** [Seu RM]
- **Turma:** [Sua Turma]
- **Curso:** Análise e Desenvolvimento de Sistemas
- **GitHub:** [@ThomasFIAP](https://github.com/ThomasFIAP)

---

## 🎯 Descrição do Projeto

Este projeto é o resultado do aprendizado nas aulas 1-9 de Programação Orientada a Objetos, onde desenvolvemos o sistema **FiapRide** (aplicativo de mobilidade urbana). O sistema modela passageiros, veículos (carros e motos) e viagens, aplicando progressivamente os conceitos de POO desde a criação de classes básicas até o uso de interfaces.

---

## ✅ Checklist de Implementação

- [x] Aula 1 - Classes e Objetos
- [x] Aula 2 - Métodos
- [x] Aula 3 - Encapsulamento
- [x] Aula 4 - Construtores
- [x] Aula 5 - Associação
- [x] Aula 6 - Herança
- [x] Aula 7 - Polimorfismo
- [x] Aula 8 - Classes Abstratas
- [x] Aula 9 - Interfaces

---

## 🤔 Perguntas de Reflexão

### Aula 1 - Classes e Objetos

**Pergunta:** "Por que precisamos criar uma classe `Passageiro`? Não seria mais fácil apenas criar variáveis soltas no main, como `String nomeAna = "Ana"` e `double saldoAna = 50.0`?"

**Pense:** E se o FiapRide tiver 1 milhão de usuários? Como a Classe ajuda a resolver isso?

**Sua Resposta:**
Criar variáveis soltas até funciona quando temos um ou dois passageiros, mas em um sistema real como o FiapRide isso vira um pesadelo. Imagina ter que criar `String nomeUsuario1`, `String nomeUsuario2`... até 1 milhão. Sem contar que não existe nenhuma garantia de que todas essas variáveis estejam agrupadas corretamente — nada impede alguém de misturar o saldo da Ana com o CPF do Carlos. A classe resolve isso porque funciona como um molde: definimos uma única vez quais atributos um Passageiro tem (nome, cpf, saldo, nota) e criamos quantas instâncias precisarmos com `new Passageiro()`. Cada objeto é independente, tem seus próprios dados na memória, e o código fica organizado. É a diferença entre ter uma gaveta de meias organizada e ter meias jogadas por toda a casa. Além disso, com a classe podemos adicionar comportamentos (métodos) que atuam diretamente nos dados do próprio objeto, mantendo dados e lógica juntos.

---

### Aula 2 - Métodos

**Pergunta:** "Se nós podemos simplesmente fazer `passageiro.saldo = passageiro.saldo + 100` diretamente no código principal, por que dá tanto trabalho criar um método específico chamado `adicionarSaldo(valor)` para fazer isso? Quais seriam os riscos para a nossa startup de mobilidade se deixássemos qualquer programador alterar o saldo diretamente?"

**Sua Resposta:**
O problema não é a operação em si, é o que acontece quando não existe um ponto único de controle. Se qualquer trecho do código puder fazer `passageiro.saldo += 100`, qualquer programador novo no time pode, por engano ou descuido, fazer `passageiro.saldo -= 999999` ou `passageiro.saldo = -50`. No contexto de uma startup de mobilidade, isso é catastrófico: passageiros poderiam viajar sem pagar, saldos poderiam ficar negativos, e o financeiro da empresa quebraria. Com o método `adicionarSaldo(valor)`, centralizamos a lógica de negócio em um único lugar — validamos se o valor é positivo, podemos gerar logs, registrar auditoria, e ter certeza de que toda adição de saldo segue as mesmas regras. Se amanhã mudar uma regra (ex: limite máximo de recarga), alteramos em um lugar só, e não em 50 trechos espalhados pelo código.

---

### Aula 3 - Encapsulamento

**Pergunta:** "No nosso código, os atributos são `private`, mas os métodos `getSaldo()` e `getNome()` são `public`. Por que é seguro deixar o `get` público, mas perigoso deixar o atributo original público?

Pense bem: Qual a diferença entre dar a alguém uma CÓPIA de um documento seu, e entregar o documento ORIGINAL para a pessoa rasurar?"

**Sua Resposta:**
A analogia do documento é perfeita. Quando alguém acessa `passageiro.getSaldo()`, está recebendo uma cópia do valor — um `double` que é retornado por valor, não por referência. Pode olhar, pode usar pra calcular, mas não consegue alterar o saldo original do objeto. É como tirar uma foto do seu extrato bancário e mostrar pra alguém: a pessoa vê seu saldo, mas não consegue sacar nada. Agora, se o atributo `saldo` fosse `public`, qualquer código externo poderia fazer `passageiro.saldo = -1000.0` — seria como entregar a senha do banco e falar "faz o que quiser". O getter é um acesso controlado de leitura; o atributo público é acesso total e irrestrito. Encapsulamento garante que o objeto é dono dos seus próprios dados e decide como e quando eles podem ser modificados.

---

### Aula 4 - Construtores

**Pergunta:** "Na nossa classe `Veiculo`, nós tomamos duas decisões arquitetônicas muito importantes:
1. Nós **não** criamos o método `setModelo()`.
2. O `setPlaca()` foi criado como **privado**, e criamos um método público chamado `atualizarPlaca()` para acessá-lo.

Pensando no mundo real e no Clean Code: Por que é um erro gravíssimo clicar em 'Gerar Getters e Setters para tudo' automaticamente na sua IDE? Como as nossas duas decisões acima protegem o sistema de fraudes e falhas de lógica?"

**Sua Resposta:**
No mundo real, o modelo de um carro não muda. Um Civic não vira um Corolla. Se existisse `setModelo()`, qualquer programador poderia alterar o modelo de um veículo já cadastrado, o que seria uma inconsistência grave no sistema — imagine trocar o modelo de um carro que já fez 200 viagens, isso quebraria todo o histórico. Por isso não criamos setter pra modelo: ele é definido no construtor e pronto. Já a placa pode mudar (ex: mudança de cidade, placa Mercosul), mas é um processo regulado — no mundo real, você vai ao Detran, paga taxa, espera vistoria. No código, refletimos isso com `setPlaca()` privado e `atualizarPlaca()` público: o método público pode incluir validação, log de auditoria e regras de negócio antes de chamar o setter internamente. Gerar getters e setters pra tudo automaticamente destrói essas decisões de design, porque expõe atributos que deveriam ser imutáveis e permite modificações sem passar por nenhuma regra de negócio.

---

### Aula 5 - Associação

**Pergunta:** "No construtor da `Viagem`, nós exigimos o objeto inteiro (`Passageiro solicitante`). Se o nosso resumo só precisa imprimir o nome da pessoa, não seria mais fácil e mais leve pedir apenas a String do nome no construtor da Viagem (`String nomeDoPassageiro`) em vez do objeto todo?"

**Sua Resposta:**
Parece mais leve, mas quebra completamente a lógica do sistema. Quando a viagem termina, o sistema precisa descontar o valor da corrida do saldo do passageiro. Se a Viagem só tem a String "Ana Silva", ela não consegue chamar `solicitante.pagar(valorCorrida)` — é só um texto, não tem comportamento nenhum. A Viagem precisa do objeto Passageiro inteiro justamente porque precisa interagir com ele: descontar saldo, verificar nota, validar se o passageiro tem crédito suficiente. Isso é a essência da associação (TEM-UM): a Viagem TEM-UM Passageiro porque depende dele pra executar suas regras de negócio. Passar só a String seria como anotar o nome de um cliente num papel e depois tentar cobrar dele só pelo papel — impossível.

---

### Aula 6 - Herança

**Pergunta:** "No nosso código, a mãe `Veiculo` possui os atributos `placa` e `modelo` como `private`. Quando o `Carro` herda de `Veiculo`, ele recebe esses atributos, mas o código dentro de `Carro` NÃO consegue fazer `this.placa = "ABC"`. Ele é obrigado a usar o `super()` ou o `setPlaca()`.

Por que o Java não deixa a filha alterar as variáveis privadas da mãe diretamente? Qual o princípio das aulas passadas que isso está protegendo?"

**Sua Resposta:**
Isso protege o princípio do encapsulamento que aprendemos na aula 3. Se a filha pudesse acessar diretamente os atributos privados da mãe, o `private` perderia totalmente o sentido — seria o mesmo que `public`. O encapsulamento existe pra garantir que cada classe é dona dos seus próprios dados. A mãe `Veiculo` definiu que `placa` é privada e que a única forma de alterá-la é via `atualizarPlaca()`, que faz validação. Se o `Carro` pudesse fazer `this.placa = "ABC"` diretamente, estaria burlando toda essa proteção. É como se o pai trancasse o cofre e a filha simplesmente ignorasse a tranca. O Java respeita isso de propósito: herança te dá acesso ao comportamento da mãe (métodos `public` e `protected`), não aos dados internos dela. Pra inicializar, usa `super()` no construtor; pra alterar depois, usa os métodos que a mãe disponibilizou.

---

### Aula 7 - Polimorfismo

**Pergunta:** "No nosso loop `for (Veiculo veiculo : frota)`, a variável `veiculo` é do tipo genérico `Veiculo`. Se esquecêssemos de criar o método `calcularAutonomia()` lá na classe mãe `Veiculo`, nós conseguiríamos chamá-lo dentro do loop, mesmo sabendo que ele existe dentro do `Carro` e da `Moto`? Por que o contrato precisa existir na base da hierarquia?"

**Sua Resposta:**
Não, não conseguiríamos. O compilador Java verifica os métodos com base no tipo declarado da variável, não no tipo real do objeto em tempo de execução. Se a variável é do tipo `Veiculo` e `Veiculo` não tem `calcularAutonomia()`, o compilador acusa erro — ele não sabe (e nem tenta saber) que em runtime aquele objeto pode ser um `Carro` que tem o método. O contrato precisa existir na base porque é o tipo base que define o que pode ser chamado em contextos polimórficos. É como um contrato de trabalho: se não está escrito que o funcionário deve entregar relatórios, você não pode cobrar isso dele, mesmo que ele saiba fazer. O método na superclasse é o contrato. As subclasses sobrescrevem com suas próprias implementações, e o Java em tempo de execução chama a versão correta de cada uma — mas só se o contrato existir na base.

---

### Aula 8 - Classes Abstratas

**Pergunta:** "Pense no mundo real: Faz sentido existir um objeto que é APENAS 'Veículo' sem ser um tipo específico? Você já entrou em uma concessionária e comprou 'um veículo' genérico, sem ser carro, moto, caminhão ou nada disso?

Por que, então, no código, precisamos EXPLICITAMENTE dizer ao Java que `Veiculo` é `abstract`? Por que ele não deduz isso sozinho?

Pense: Se esquecermos de colocar `abstract`, qual o risco que corremos? Alguém pode criar `new Veiculo()` e quebrar a lógica do nosso sistema?"

**Sua Resposta:**
No mundo real, "veículo" é um conceito, não algo concreto. Você compra um carro, uma moto, um caminhão — nunca "um veículo genérico". Mas o Java não tem como deduzir isso sozinho porque ele é uma linguagem compilada que precisa de instruções explícitas — ele não entende semântica do mundo real. Se não colocarmos `abstract`, nada impede alguém de fazer `new Veiculo("X", "Y", 50.0)`, e esse objeto não teria implementação de `calcularAutonomia()` se o método for abstrato, ou usaria uma implementação genérica que pode não fazer sentido. É um risco real: no loop polimórfico da frota, um `Veiculo` genérico quebraria o cálculo de autonomia. O `abstract` é uma proteção de design — o programador diz explicitamente ao compilador: "esse tipo não pode ser instanciado, só serve como base para outros tipos". É uma decisão arquitetural que o Java respeita e obriga todos os programadores do time a respeitar também.

---

### Aula 9 - Interfaces

**Pergunta:** "Por que Java permite herança simples (apenas uma mãe), mas múltipla implementação de interfaces (vários contratos)?

Pense: Se `CarroEletrico` pudesse herdar de `Veiculo` E de `Bateria` ao mesmo tempo (herança múltipla), o que aconteceria se AMBAS as mães tivessem um método chamado `ligar()`?

Como as interfaces resolvem esse problema?"

**Sua Resposta:**
Se Java permitisse herança múltipla de classes, teríamos o famoso "problema do diamante". Imagina que `Veiculo` tem `ligar()` que liga o motor, e `Bateria` tem `ligar()` que ativa o circuito elétrico. Se `CarroEletrico` herda de ambos, qual `ligar()` seria chamado? O compilador não teria como decidir, e o comportamento ficaria ambíguo e imprevisível. Interfaces resolvem isso porque não têm implementação — são apenas contratos. A interface `Rastreavel` diz "quem me implementar deve ter `obterLocalizacao()` e `estaAtivo()`", mas não diz como fazer. Quem implementa é a própria classe (`Carro`, `Moto`), e como cada classe escreve sua própria implementação, não existe conflito. Uma classe pode implementar quantas interfaces quiser (`implements Rastreavel, Pagavel, Avaliavel`) porque está só se comprometendo a fornecer aqueles métodos — a lógica é dela. Herança simples garante uma cadeia clara de comportamento herdado; interfaces garantem flexibilidade de contratos sem ambiguidade.

---

## 🚀 Desafios Técnicos Implementados

### Desafio Pessoal (Seu Projeto)

**Qual foi o domínio que você escolheu para seu projeto pessoal?**
Sistema de mobilidade urbana (FiapRide) — aplicativo de transporte similar ao Uber/99, com gerenciamento de passageiros, veículos, viagens e rastreamento GPS.

**Quais classes você criou?**
Passageiro, Veiculo (abstract), Carro, Moto, Viagem, e a interface Rastreavel.

**Qual foi o maior desafio técnico que você enfrentou?**
O maior desafio foi entender a transição de Veiculo como classe concreta para abstrata na aula 8. No início, eu tinha um construtor padrão em Veiculo (`new Veiculo()`) que era usado em vários testes. Quando tornei a classe abstrata, todos esses trechos quebraram e eu tive que repensar a arquitetura inteira — criar os objetos sempre a partir de Carro ou Moto. Isso me fez entender na prática por que a decisão de tornar uma classe abstrata não é só teórica: ela tem impacto direto em como todo o código interage com aquela classe. Outro desafio foi implementar a interface Rastreavel de forma que fizesse sentido tanto pro Carro quanto pra Moto, retornando localizações diferentes e gerenciando o estado do GPS de cada veículo independentemente. A combinação de herança (extends Veiculo) com implementação de interface (implements Rastreavel) na mesma classe foi onde tudo se conectou.

---

## 🎓 Conclusão

**O que você aprendeu nestas 9 aulas?**
Aprendi que POO não é sobre decorar conceitos como encapsulamento, herança e polimorfismo — é sobre tomar decisões de design que protegem o sistema. Cada conceito resolve um problema real: classes organizam dados, métodos centralizam lógica, encapsulamento impede acesso indevido, construtores garantem inicialização segura, associação conecta objetos que dependem entre si, herança evita duplicação, polimorfismo permite tratar objetos diferentes de forma uniforme, classes abstratas impedem instanciação de conceitos genéricos, e interfaces definem contratos sem impor implementação. Essa progressão fez sentido porque cada aula construiu em cima da anterior.

**Qual conceito foi mais difícil de entender?**
Polimorfismo, sem dúvida. Entender que o compilador olha o tipo declarado da variável (tempo de compilação) mas o JVM chama o método da instância real (tempo de execução) levou tempo pra encaixar. O loop `for (Veiculo v : frota)` parecia mágico até eu entender que o contrato na superclasse é o que permite o compilador aceitar a chamada, e a sobrescrita na subclasse é o que o JVM usa pra escolher qual versão executar.

**O que você melhoraria no seu projeto se pudesse refazer?**
Adicionaria mais interfaces (ex: `Pagavel`, `Avaliavel`) para separar melhor as responsabilidades. Também implementaria uma classe `Motorista` separada de `Passageiro`, com seu próprio sistema de avaliação e histórico de corridas. A classe `Viagem` poderia ter um enum para status (SOLICITADA, EM_ANDAMENTO, FINALIZADA, CANCELADA) em vez de um boolean `finalizada`. E faria testes unitários com JUnit pra validar as regras de negócio automaticamente.
