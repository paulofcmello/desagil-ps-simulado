desagil-ps
==========

Prova Substitutiva (**Simulado 1**) da disciplina *Desenvolvimento Colaborativo Ágil* do Insper.

Simulado de treino, no mesmo formato das provas [intermediária](https://ensino.hashi.pro.br/desagil/prova/intermediaria/) e [final](https://ensino.hashi.pro.br/desagil/prova/final/). Não é material oficial da disciplina.


## Avisos

Na Questão 1, use o template de diagrama e o diagrams.net. Setas que não estão no template derrubam o conceito.

Nas Questões 2 e 3, código com erro de compilação (vermelho) recebe I ou D. Entre um arquivo incompleto e um arquivo com erro, entregue o incompleto.

Nas Questões 2 e 3, código com aviso de compilação (amarelo) dificilmente recebe conceito máximo.

Nas Questões 2, 3 e 4, usar recurso de Java que não foi dado em aula leva a I ou D.

Na Questão 4, leia o nível C da rubrica. A descrição do pull request é obrigatória, mesmo com o código perfeito.

Confira na página do seu repositório se tudo foi enviado. Sem push, a prova vale zero.


## Instruções

Primeiramente, clique no botão **Use this template** e selecione **Create a new repository** para criar uma cópia deste repositório.

Em seguida, dê um nome a essa cópia, selecione **Private** e clique em **Create repository**.

Clone a cópia (não clone o original).

Para as Questões 1, 2 e 3, fique na branch `main`, modifique o código no IDEA e registre no repositório. Faça quantos commits e pushs quiser, mas só vale o que estiver na `main` dentro do prazo.

Para a Questão 4, crie outra branch, modifique o código no IDEA e faça um pull request **para a sua cópia**. Só vale o último pull request aberto antes do final da prova.


## Regras

A duração da prova é de **240 minutos**. Cronometre.

Consulta só a uma folha A4 frente e verso, manuscrita por você.

Sem internet além deste enunciado, sem outras pessoas e sem inteligência artificial (desligue qualquer plugin de IA no IDEA).

Rascunho em papel ou na mesma máquina é permitido.


## Rubricas

As rubricas são as mesmas das provas reais. O texto oficial está na [página da prova intermediária](https://ensino.hashi.pro.br/desagil/prova/intermediaria/#rubricas). Resumo:

Os critérios são cumulativos: para atingir C você precisa atingir D, e assim por diante.

| | Questão 1 | Questões 2 e 3 | Questão 4 |
|---|---|---|---|
| **D** | Diagrama não-trivial e coerente com o enunciado. | Código não-trivial e coerente com o enunciado. | Proposta não-trivial (nada de só renomear ou mexer em espaços). |
| **C** | Maioria das classes, atributos, métodos e relações, todos os tipos de relação e critérios claros para incluir e direcionar. | Sem erro de compilação. Maioria das classes, atributos e métodos, incluindo os não-triviais, todas as heranças (Q2). Maioria das inicializações e asserções, todos os tipos de asserção (Q3). | Refatoração válida justificada por abstração (quais detalhes foram escondidos, qual conceito os substituiu) ou coesão (quais responsabilidades foram separadas). |
| **B** | Tudo desenhado, com no máximo problemas pontuais. | Tudo escrito, com no máximo problemas pontuais. Na Q3, sem mocks inadequados. | Descrição clara o bastante para entender sem ler os commits, e as ideias principais implementadas. |
| **A** | Sem problemas de arquitetura ou modelagem, no padrão de Java da disciplina, legível e consistente. | Sem avisos, sem problemas, no padrão da disciplina, sem código ineficiente ou complexo à toa. Na Q3, mocks sempre que adequado. | Implementado, no padrão de Java e de Git da disciplina. |


## Enunciados

### Questão 1

Desenhe o diagrama de classes do projeto streaming. Esse diagrama deve representar, quando houver:

* classes;

* atributos;

* métodos;

* associações;

* agregações;

* extensões,

a partir das especificações dadas em aula.

Métodos privados, getters, setters e construtores devem ser omitidos. Métodos devem ser escritos apenas na superclasse mais alta que os define. Não podem ser escritos em uma subclasse, mesmo que ela os sobrescreva.

Para desenhar, use o mesmo template das provas e o programa diagrams.net.

Copie apenas um arquivo de imagem (de preferência PNG) para a raiz (pasta mais alta) do projeto streaming. Não entregue PDF.

### Questão 2

Considere o projeto clinica. É um sistema open-source de agendamento de consultas médicas.

Você foi contratado para implementar uma parte da arquitetura básica dessa plataforma. Mais especificamente, a parte que representa os conceitos descritos abaixo.

```mermaid
classDiagram
    class Horario {
        -int hora
        -int minuto
        +minutos() int
    }
    class Consulta {
        -int id
        -Paciente paciente
        -Horario inicio
        -int duracao
        -Medico medico
        -boolean cancelada
        +fim() Horario
        +conflita(Consulta outra) boolean
        +cancela() void
    }
    class Pessoa {
        <<abstract>>
        -String nome
        -List~Consulta~ consultas
        -Map~Integer,String~ anotacoes
        +totalConsultas() int
        +getConsulta(int indice) Consulta
        +livre(Consulta consulta) boolean
        +adiciona(Consulta consulta) void
        +totalAnotacoes() int
        +getAnotacao(int id) String
        +recebeAnotacao(int id, String texto) void
        +outraParte(Consulta consulta)* Pessoa
        +anota(int indice, String texto) void
        +proxima(Horario agora) Consulta
    }
    class Paciente
    class Medico {
        -String crm
    }
    class Clinica {
        -String nome
        -List~Medico~ medicos
        +agenda(Consulta consulta) Medico
        +maisOcupado() Medico
    }
    Pessoa <|-- Paciente
    Pessoa <|-- Medico
    Consulta --> Horario
    Consulta --> Paciente
    Consulta --> Medico
    Pessoa o--> Consulta
    Clinica o--> Medico
```

Use os nomes de classes, métodos e atributos que estão no diagrama acima. Evite, em particular, acentos e cedilhas.

#### Horário (`Horario.java`)

Possui uma hora (inteiro) que pode ser lida por código de outras classes, não pode ser escrita por código de outras classes e deve ser recebida na construção… com uma ressalva: ela deve estar entre 0 e 23. Ou seja:

- se a hora recebida for menor que 0, ela deve ser corrigida para 0;
- se a hora recebida for maior que 23, ela deve ser corrigida para 23.

Possui um minuto (inteiro) que pode ser lido por código de outras classes, não pode ser escrito por código de outras classes e deve ser recebido na construção… com a mesma ressalva, mas entre 0 e 59.

Possui um método que não recebe nada e devolve a quantidade de minutos passados desde a meia-noite. Por exemplo, 14:30 devolve 870.

#### Consulta (`Consulta.java`)

Possui um identificador inteiro que pode ser lido por código de outras classes, não pode ser escrito por código de outras classes e deve ser recebido na construção.

Possui um paciente (objeto do tipo `Paciente`) que pode ser lido por código de outras classes, não pode ser escrito por código de outras classes e deve ser recebido na construção.

Possui um início (objeto do tipo `Horario`) que pode ser lido por código de outras classes, não pode ser escrito por código de outras classes e deve ser recebido na construção.

Possui uma duração em minutos (inteiro) que pode ser lida por código de outras classes, não pode ser escrita por código de outras classes e deve ser recebida na construção… com uma ressalva: ela deve estar entre 15 e 120, com a mesma lógica de correção do horário.

Possui um médico (objeto do tipo `Medico`) que pode ser lido e escrito por código de outras classes e deve ser inicializado como `null`.

Possui um booleano que indica se a consulta está cancelada. Esse booleano pode ser lido por código de outras classes, não pode ser escrito por código de outras classes e deve ser inicializado como `false`.

**Além disso, o construtor deve registrar a própria consulta (`this`) no paciente.** Cuidado: esse registro depende de outros atributos da consulta.

Possui um método `fim` que **já está incluído no repositório**. Você não precisa (nem pode) modificar esse método, mas precisa entendê-lo para implementar o próximo.

Possui um método que recebe outra consulta e devolve um booleano que indica se as duas conflitam. Duas consultas conflitam se:

- nenhuma das duas está cancelada; **e**
- os intervalos `[início, fim)` se sobrepõem, ou seja, o início de cada uma é menor que o fim da outra.

Note que uma consulta que termina 10:30 **não** conflita com uma que começa 10:30. Note também que `minutos()` facilita a comparação.

Possui um método que não recebe nada e não devolve nada. Esse método deve:

- se a consulta já está cancelada, lançar uma `IllegalStateException` com a mensagem `"consulta já cancelada"`;
- caso contrário, definir como cancelada.

#### Pessoa (`Pessoa.java`)

Possui um nome (deduza o tipo) que pode ser lido por código de outras classes, não pode ser escrito por código de outras classes e deve ser recebido na construção.

Possui uma lista de consultas que não pode ser lida nem escrita por código de outras classes e deve ser inicializada como vazia.

Possui um dicionário cujas chaves são identificadores de consulta e cujos valores são anotações (strings). Esse dicionário não pode ser lido nem escrito por código de outras classes e deve ser inicializado como vazio.

Possui um método que não recebe nada e devolve o total de consultas da lista.

Possui um método que recebe um índice e devolve a consulta correspondente a esse índice na lista.

Possui um método que recebe uma consulta e devolve um booleano que indica se a pessoa está livre para ela, ou seja, se **nenhuma** consulta da lista conflita com a consulta recebida.

Possui um método que recebe uma consulta e não devolve nada. Esse método deve:

- se a pessoa não está livre para essa consulta, lançar uma `IllegalArgumentException` com a mensagem `"conflito de horário"`;
- caso contrário, adicionar a consulta à lista.

Possui um método que não recebe nada e devolve o total de anotações do dicionário.

Possui um método que recebe um identificador de consulta e devolve a anotação correspondente no dicionário.

Possui um método que recebe um identificador de consulta e um texto e não devolve nada. Esse método deve:

- se o dicionário ainda não tem anotação para esse identificador, guardar o texto;
- se já tem, guardar a anotação antiga seguida de `" / "` e do texto novo. Por exemplo, `"febre"` seguido de `"tosse"` vira `"febre / tosse"`.

Possui um método que recebe uma consulta e devolve uma pessoa (um objeto do próprio tipo `Pessoa`). A ideia desse método é obter a outra parte da consulta. A implementação desse método deve ser definida em subclasses.

Possui um método que recebe um índice e um texto e não devolve nada. Esse método deve:

- obter a consulta correspondente a esse índice na lista;
- se essa consulta está cancelada, não fazer nada;
- obter a outra parte dela;
- se a outra parte for `null`, não fazer nada;
- caso contrário, fazer a outra parte receber o texto como anotação em relação ao identificador da consulta.

Possui um método que recebe um horário e devolve a próxima consulta, ou seja, a consulta **não cancelada** com o **menor** início entre as que começam **no mesmo minuto ou depois** do horário recebido. Se não houver nenhuma, devolve `null`. Se quiser, pode usar a constante `Integer.MAX_VALUE`.

#### Paciente (`Paciente.java`)

É um caso particular de pessoa. O construtor recebe apenas o nome.

Sobrescreve o método que recebe uma consulta e devolve uma pessoa. Para um paciente, a outra parte é o médico.

#### Médico (`Medico.java`)

É um caso particular de pessoa.

Possui um CRM (string) que pode ser lido por código de outras classes, não pode ser escrito por código de outras classes e deve ser recebido na construção, junto com o nome.

Sobrescreve o método que recebe uma consulta e a adiciona à lista. Esse método deve:

- se a consulta já tem médico, lançar uma `IllegalArgumentException` com a mensagem `"consulta já tem médico"`;
- se não tem:
  - seguir o comportamento original (`super`) de adicionar a consulta à lista;
  - **só depois disso**, definir o próprio médico (`this`) como o médico dela.

(Pense em por que a ordem importa: o que acontece se `super` lançar exceção?)

Sobrescreve o método que recebe uma consulta e devolve uma pessoa. Para um médico, a outra parte é o paciente.

#### Clínica (`Clinica.java`)

Possui um nome (deduza o tipo) que pode ser lido por código de outras classes, não pode ser escrito por código de outras classes e deve ser recebido na construção.

Possui uma lista de médicos que não pode ser lida nem escrita por código de outras classes e deve ser recebida na construção.

Possui um método que recebe uma consulta e devolve um médico. Esse método deve:

- percorrer os médicos na ordem da lista e, no **primeiro** que estiver livre para a consulta, adicionar a consulta e devolver esse médico;
- se nenhum estiver livre, lançar uma `IllegalStateException` com a mensagem `"nenhum médico disponível"`.

Possui um método que não recebe nada e devolve o médico mais ocupado, ou seja, o médico com mais consultas **não canceladas**. Em caso de empate, devolve o que aparece primeiro na lista. Se a lista estiver vazia, devolve `null`.


### Questão 3

Para verificar o funcionamento das classes acima, espera-se os casos de teste abaixo. Use mocks sempre que adequado. Quando a especificação diz "confirma que X recebeu/não recebeu", e X é um mock, use `verify`.

#### Testes de horário (`HorarioTest.java`)

- **abaixo:** Constrói um horário passando -1:-1 e verifica se ele foi construído com hora 0, minuto 0 e minutos 0.
- **acima:** Já está incluído no repositório. Você não precisa (nem pode) modificar esse teste.
- **normal:** Constrói um horário passando 14:30 e verifica se ele foi construído com hora 14, minuto 30 e minutos 870.

#### Testes de consulta (`ConsultaTest.java`)

- **constroi:** Cria uma consulta com início 10:45 e duração 30 e confirma que:
  - ela foi registrada no paciente recebido na construção;
  - o identificador, o paciente, o início e a duração são os que foram passados;
  - ela não tem médico;
  - ela não está cancelada;
  - o fim é 11:15.
- **duracao:** Cria uma consulta com duração 10 e outra com duração 200. Confirma que as durações são 15 e 120.
- **naoCancela:** Cria uma consulta, cancela, tenta cancelar de novo e confirma que uma `IllegalStateException` com a mensagem `"consulta já cancelada"` é lançada.
- **conflita:** Cria uma consulta 10:00 com duração 60 e outra 10:30 com duração 30. Confirma que elas conflitam **nos dois sentidos**.
- **naoConflita:** Confirma que:
  - uma consulta 10:00 com duração 30 e outra 10:30 com duração 30 não conflitam;
  - duas consultas 10:00 com duração 30 não conflitam se uma delas estiver cancelada.

#### Testes de paciente (`PacienteTest.java`)

- **constroi:** Cria um paciente e confirma que o nome é o que foi passado e que os totais de consultas e de anotações são zero.
- **recebe:** Cria um paciente e faz ele receber três anotações, duas delas para o mesmo identificador. Confirma que o dicionário tem o conteúdo e o tamanho esperados.
- **conflito:** Cria um paciente, registra nele uma consulta 10:00 com duração 60 e tenta registrar outra 10:30 com duração 30. Confirma que uma `IllegalArgumentException` com a mensagem `"conflito de horário"` é lançada e que o paciente continua com uma consulta só.
- **anota:** Cria um paciente, registra nele uma consulta não cancelada e com médico, e anota essa consulta a partir de seu índice. Confirma que o médico recebeu a anotação.
- **naoAnota:** Cria um paciente, registra nele uma consulta cancelada e com médico, e tenta anotar essa consulta a partir de seu índice. Confirma que o médico não recebeu a anotação.
- **proxima:** Cria um paciente com quatro consultas: 9:00, 11:00 (cancelada), 14:00 e 12:00, todas de 30 minutos. Confirma que:
  - a próxima a partir de 10:00 é a de 12:00;
  - a próxima a partir de 12:00 é a de 12:00;
  - a próxima a partir de 15:00 é `null`.

#### Testes de médico (`MedicoTest.java`)

- **registra:** Cria um médico, registra duas consultas e confirma que:
  - ele foi definido como médico em ambas;
  - a lista de consultas tem o conteúdo e o tamanho esperados.
- **naoRegistra:** Cria um médico, tenta registrar uma consulta que já tem médico e confirma que uma `IllegalArgumentException` com a mensagem `"consulta já tem médico"` é lançada.
- **naoRegistraConflito:** Cria um médico, registra uma consulta e tenta registrar outra que conflita com ela. Confirma que uma `IllegalArgumentException` com a mensagem `"conflito de horário"` é lançada e que o médico **não** foi definido na segunda consulta.
- **anota:** Cria um médico, registra nele uma consulta não cancelada e anota essa consulta a partir de seu índice. Confirma que o paciente dessa consulta recebeu a anotação.

#### Testes de clínica (`ClinicaTest.java`)

- **agenda:** Cria uma clínica com dois médicos, o primeiro ocupado e o segundo livre para uma consulta. Agenda a consulta e confirma que:
  - o médico devolvido é o segundo;
  - a consulta foi adicionada ao segundo;
  - a consulta não foi adicionada ao primeiro.
- **naoAgenda:** Cria uma clínica com dois médicos, ambos ocupados, e confirma que uma `IllegalStateException` com a mensagem `"nenhum médico disponível"` é lançada.
- **maisOcupado:** Cria uma clínica com dois médicos. O primeiro tem três consultas, duas delas canceladas. O segundo tem duas consultas não canceladas. Confirma que o mais ocupado é o segundo.



### Questão 4

Abra o projeto loja e faça um pull request para seu repositório (a cópia, não o original) que identifica e aproveita uma oportunidade de abstração ou uma oportunidade de melhorar coesão nesse projeto. Pode ser só abstração ou só coesão. Não é obrigatório identificar ambas.

Apresente essa oportunidade como descrição do pull request (não do commit). O texto deve destacar o conceito (abstração ou coesão) e especificar como esse conceito se aplica à proposta. A descrição deve ser suficiente para permitir entendimento da refatoração sem necessidade de ler commits.

Ao corrigir, considere apenas o último pull request aberto. Feche os outros.

#### Aviso

Você deve supor que algum código está usando a versão atual e não pode ser quebrado. Isso significa que nenhum método ou construtor pode ser apagado ou mudar de assinatura. Por outro lado, você pode usar sobrecarga para criar uma nova versão de um método ou construtor, sem apagar a versão original.
