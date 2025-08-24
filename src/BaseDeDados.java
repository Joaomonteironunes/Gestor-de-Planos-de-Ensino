import Business.*;
import java.util.LinkedHashMap;

public class BaseDeDados {
    public static void carregarDados(Model model) {

        // Registrando usuários
        model.setUsuario("aluno", "552639","aluno", "aluno", false);
        model.setUsuario("Professor", "000001", "professor", "123", true);
        model.setUsuario("Administrador", "000000", "admin", "admin", false);


        // Adicionando cursos
        model.getUniversidade().addCurso("Engenharia de Software", new Curso("Engenharia de Software"));
        model.getUniversidade().addCurso("Ciência da Computação", new Curso("Ciência da Computação"));
        model.getUniversidade().addCurso("Engenharia de Produção", new Curso("Engenharia de Produção"));
        model.getUniversidade().addCurso("Engenharia Civil", new Curso("Engenharia Civil"));
        model.getUniversidade().addCurso("Engenharia Mecânica", new Curso("Engenharia Mecânica"));

        // Criando disciplinas separadamente
        Disciplina poo = new Disciplina("Campus Russas",
                "Engenharia de Software",
                "2018.1",
                "Programação Orientada á Objetos",
                "RUS0006",
                "Obrigatória",
                "Semestral",
                32,
                32,
                0,
                0,
                "O estudo das técnicas de programação constitui uma componente fundamental no aprendizado de " +
                        "engenharia de sistemas de software. É através da programação que os sistemas de " +
                        "software tornam-se produtos operacionais, passíveis de uso e comercialização. " +
                        "A Orientação a Objetos é um paradigma de programação maduro e largamente utilizado " +
                        "tanto na indústria quanto na academia. Um programa orientado a objetos é uma " +
                        "abstração do mundo real implementado através de um conjunto de objetos que interagem " +
                        "entre si para resolver, no universo computacional, um problema ou conjunto de " +
                        "problemas de um domínio de aplicação. Por esse motivo, o aprendizado das técnicas " +
                        "de programação orientada a objetos e, concomitantemente, a aplicação desse aprendizado " +
                        "através de uma linguagem de programação orientada a objetos, observando as boas " +
                        "práticas de desenvolvimento, torna-se uma necessidade e um fator diferencial.",
                "Introduzir o paradigma de Programação Orientada a Objetos (OO), juntamente com seus conceitos " +
                        "de classes, objetos, herança, encapsulamento e polimorfismo, além dos conceitos de " +
                        "Interfaces e exceções que são inerentes às linguagens de programação orientadas a " +
                        "objetos. Desenvolvimento de um pequeno sistema baseados no paradigma de programação OO.",
                "Objetivos Gerais:\n" +
                        "•Compreender os princípios da Orientação a Objetos;\n" +
                        "• Compreender o paradigma da Programação Orientada a Objetos.\n" +
                        "Objetivos específicos:\n" +
                        "• Desenvolver programas orientados a objetos em uma linguagem de programação (Java);\n" +
                        "• Entender noções básicas de reuso através de herança e biblioteca de classes;\n" +
                        "• Entender o conceito de separação de interesses e modularidade através do encapsulamento;\n" +
                        "• Utilizar e desenvolver bibliotecas de classes;\n" +
                        "• Noções básicas de teste de software e tratamento de erros.\n",
                "Bibliografia Básica (sugere-se a inclusão de, pelo menos, 03 títulos):\n" +
                        "1.DEITEL, H. M. Java: como programar. 8 ed. Prentice Hall, 2010. ISBN: 9788576055631\n" +
                        "2.HORSTMANN, Cay S. Core Java: volume I - fundamentos. 8. ed. São Paulo, SP: Pearson, 2009. xiii, 383 p. ISBN 9788576053576\n" +
                        "3.MANZANO, José Augusto N. G.; COSTA Jr., Roberto Affonso da. Java 7 - Programação de Computadores - Guia Prático de Introdução," +
                        "Orientação e Desenvolvimento. 1. ed. Editora Érica, 2011. ISBN: 9788536503745\n\n" +
                        "Bibliografia Complementar (sugere-se a inclusão de, pelo menos, 05 títulos – de acordo com instrumento de " +
                        "avaliação de Curso de Graduação, INEP/maio-2012 ou legislação posterior):\n" +
                        "•BARNES, D.J.; KOLLING, M. Programação orientada a objetos com Java: uma introdução prática usando BLUEJ.\n" +
                        "4 ed. Prentice Hall Brasil, 2009. ISBN: 9788576051879\n" +
                        "•SIERRA, K.; BATES, B., USE A CABEÇA! JAVA, 2 ed, 2007, ALTA BOOKS\n" +
                        "•DEITEL, H. M. C++ como programar. 5 ed. Prentice Hall, 2006. ISBN: 8576050560\n" +
                        "•MEYER, Bertrand. Object-Oriented Software Construction, Ed. Prentice Hall PTR, 1997.\n" +
                        "•RUMBAUGH, James; BLAHA, Michael. Modelagem e Projetos Baseados em Objetos, Editora Campus, 2006.");

        Disciplina lab = new Disciplina("Campus Russas",
                "Engenharia de Software",
                "2018.1",
                "Laboratório de Programação",
                "RUS0299",
                "Obrigatória",
                "Semestral",
                0,
                64,
                0,
                0,
                "A disciplina de Laboratório de Programação propicia a prática necessária para " +
                        "uma melhor compreensãode programação, através da implementação em uma linguagem de " +
                        "programação amplamente utilizada.",
                "Linguagem de Programação C: Introdução, Tipos de Dados, Operadores e Expressões, Entrada e Saída,Fluxo de Controle," +
                        " Funções e Estrutura de Programa, Apontadores e Vetores, Strings, Tipos Estruturados,Alocação Dinâmica, Arquivos." +
                        " Código Limpo (Boas Práti cas de Programação). Resolução de Problemas deProgramação. Depuração. Versionamento.",
                "Objetivo Geral:\n\n" +
                        "Desenvolver e aprofundar a práti ca de programação.\n\n" +
                        "Objetivos Específicos:\n\n" +
                        "O aluno, ao final do semestre, deverá ser capaz de:\n" +
                        "Desenvolver a habilidade dos alunos em programação estruturada na linguagem C, " +
                        "enfocando na construção de programas corretos, confi áveis, seguros, eficientes;\n" +
                        "Desenvolver programas com alocação dinâmica de dados;\n" +
                        "Aplicar boas práticas de programação em projetos pequenos.",
                "Bibliografi a Básica:\n\n" +
                        "1. KERNIGHAN, B. W.; RITCHIE, D. M. C: A Linguagem de Programação Padrão ANSI. 2ed. Rio de Janeiro.Elsevier. 1989;\n" +
                        "2. CELES, W.; CERQUEIRA, R.; RANGEL, J. L. Introdução a estrutura de dados: com técnicas de programaçãoem C. 2ed. Rio de Janeiro. Campus. 2004;\n" +
                        "3. PRINZ, P; CRAWFORD, T. C In a Nutshell: The Defi nive Reference. 2ed. O ́ Relly. 2016;\n" +
                        "4. SCHILDT, H. C – Completo e Total. 3ed. São Paulo. Makron Books. 1996.\n\n\n" +
                        "Bibliografi a Complementar:\n\n" +
                        "1. SKIENA, S. S.; REVILLA, M. A. Programming Challenges: The Programming Contest Training Manual. NewYork. Springer. 2003;\n" +
                        "2. MARTIN, R. C. Código Limpo: Habilidades Práti cas do Agile Soft ware. Rio de Janeiro. Alta Books. 2011;\n" +
                        "3. MEDINA, M.; FERTIG, C. Algoritmos e programação: teoria e práti ca 2ed. Novatec, 2004.ISBN:9788575220733/857522073X;\n" +
                        "4. ASCENCIO, A. F. G.;CAMPOS, E. A. V. Fundamentos da programação de computadores: algoritmos,\n" +
                        "20/10/24, 21:42 SEI/UFC - 5235112 - RUSSAS: Plano de Ensino de Disciplina\n" +
                        "https://sei.ufc.br/sei/controlador.php?acao=documento_imprimir_web&acao_origem=arvore_visualizar&id_documento=5722612&infra_sistema=1… 4/5\n" +
                        "Pascal, C/C++ e Java. 2 ed. Prenti ce Hall, 2007. ISBN: 978576051480;\n" +
                        "5. FORBELLONE, A. L. V. ; EBERSPACHER, H.F. Lógica de programação: a construção de algoritmos. 3 ed.Prenti ce Hall, 2005.");

        Disciplina fup = new Disciplina("Campus Russas",
                "Engenharia de Software",
                "2018.1",
                "Fundamentos de Programação",
                "RUS0001",
                "Obrigatória",
                "Semestral",
                64,
                0,
                0,
                0,
                "Justificativa da disciplina de Fundamentos de Programação!\nX\nX\nX\nX",
                "Ementa da disciplina de Fundamentos de Programação!\nX\nX\nX\nX",
                "Objetivos da disciplina de Fundamentos de Programação!\nX\nX\nX\nX",
                "Objetivos da disciplina de Fundamentos de Programação!\nX\nX\nX\nX");

        Disciplina matbas = new Disciplina("Campus Russas",
                "Engenharia de Software",
                "2018.1",
                "Matemática Básica",
                "RUS0002",
                "Obrigatória",
                "Semestral",
                64,
                0,
                0,
                0,
                "Justificativa da disciplina de Matemática Básica!\nX\nX\nX\nX",
                "Ementa da disciplina de Matemática Básica!\nX\nX\nX\nX",
                "Objetivos da disciplina de Matemática Básica!\nX\nX\nX\nX",
                "Bibliografia da disciplina de Matemática Básica!\nX\nX\nX\nX");

        Disciplina ed = new Disciplina("Campus Russas",
                "Engenharia de Software",
                "2018.1",
                "Estrutura de Dados",
                "RUS0014",
                "Obrigatória",
                "Semestral",
                64,
                0,
                0,
                0,
                "2. Justificativa\n" +
                        "A disciplina de Estrutura de Dados está situada na integralização curricular no terceiro semestre,\n" +
                        "onde os alunos já aprenderam os conceitos básicos da arte de programar na disciplina de\n" +
                        "Fundamentos de Programação, bem como expandiram os seus conhecimentos na disciplina de\n" +
                        "Laboratório de Programação com a programação orientada a objetos. Contudo, é na disciplina de\n" +
                        "Estrutura de Dados que os alunos irão começar a utilizar estruturas dinâmicas que permitem o\n" +
                        "desenvolvimento de aplicações mais eficientes, confiáveis e estruturadas.",
                "Noções de análise de algoritmos, Recursividade, Tipos Abstratos de Dados, Algoritmos de\n" +
                        "Ordenação, Listas Sequenciais e Encadeadas, Pilhas, Filas, Árvores.",
                "Objetivo Geral:\n" +
                        "● Ensinar os alunos os conceitos fundamentais das estruturas de dados mais empregadas.\n" +
                        "Objetivos Específicos:\n" +
                        "● Compreender a importância de algoritmos eficientes na construção de estruturas de dados;\n" +
                        "● Aprender a analisar algoritmos e decidir sobre qual a melhor escolha a ser feita durante a\n" +
                        "implementação de uma dada estrutura de dados;\n" +
                        "● Aprender a implementar estruturas de dados essenciais como listas, pilhas, filas e árvores\n" +
                        "binárias tendo em vista sempre a eficiência e a reusabilidade de código.",
                "Bibliografia Básica:\n\n" +
                        "1. FEOFILOFF, Paulo. . Algoritmos em linguagem C. Rio de Janeiro: Campus, 2008. 208p.\n" +
                        "ISBN 9788535232493 (broch.);\n" +
                        "2. DROZDEK, Adam. Estrutura de dados e algoritmos em C++. São Paulo: Thomson, 2002.\n" +
                        "579p ISBN 852210295 (broch.);\n" +
                        "3. ZIVIANI, Nivio; BOTELHO, Fabiano Cupertino. Projeto de algoritmos: com\n" +
                        "implementações em java e C++. São Paulo, SP: Thomson Learning, 2007. 620 p. ISBN\n" +
                        "8522105251 (broch.).\n\n\n" +
                        "Bibliografia Complementar:\n\n" +
                        "1. CORMEN, Thomas H. Algoritmos: teoria e prática. Rio de Janeiro: Elsevier, 2002. 916 p.\n" +
                        "ISBN 8535209263 (broch.);\n" +
                        "2. SZWARCFITER, Jayme Luiz; MARKENZON, Lilian. Estrutura de dados e seus algoritmos.\n" +
                        "Rio de Janeiro: LTC, 1994. 320 p. ISBN 8521610149;\n" +
                        "3. ASCENCIO, Ana Fernanda Gomes; CAMPOS, Edilene Aparecida Veneruchi de.\n" +
                        "Fundamentos da programação de computadores: algoritmos, Pascal, C/C++ e java. 2. ed. São\n" +
                        "Paulo, SP: Prentice Hall, 2007. 434 p. ISBN 8576051480 (broch.);\n" +
                        "4. JOYANES AGUILAR, Luis. Fundamentos de programação: algoritmos, estrutura de dados e\n" +
                        "objetos. São Paulo, SP: McGraw-Hill, 2008. 690 p. ISBN 9788586804960 (broch.);\n" +
                        "5. CELES, Waldemar; CERQUEIRA, Renato; RANGEL, José Lucas. Introdução a estrutura de\n" +
                        "dados: com técnicas de programação em C. Rio de Janeiro: Elsevier, 2004. 294 p. (Campus,\n" +
                        "Sociedade Brasileira de Computação) ISBN 8535212280 (broch.).");

        Disciplina grafos = new Disciplina("Campus Russas",
                "Engenharia de Software",
                "2018.1",
                "Algoritmos em Grafos",
                "RUS0300",
                "Obrigatória",
                "Semestral",
                64,
                0,
                0,
                0,
                "Além de constituir uma área de conhecimento em si mesma, a abstração algorítmica " +
                        "permeia todas as áreas da Computação. Por essa razão, a formação em Computação exige o " +
                        "desenvolvimento de habilidades na elaboração e análise de algoritmos. Nesse sentido, " +
                        "trabalha-se nesta disciplina tais habilidades no âmbito de problemas bem conhecidos e " +
                        "que possuem soluções bastante eficientes. A ênfase nesta disciplina é o desenvolvimento " +
                        "intuitivo de algoritmos e a sua análise teórica detalhada através de demonstrações " +
                        "matemáticas de corretude e complexidade dos algoritmos tratados.",
                "Conceitos e definições de grafos: isomorfismo, conectividade, árvores, " +
                        "grafos direcionados e não-direcionados. Representação de grafos: matriz e " +
                        "listas de adjacências. Algoritmos de percurso em grafos. Ordenação topológica. " +
                        "Árvore geradora mínima. Caminhos mínimos. Fluxo máximo e multifluxo.",
                "Introduzir algoritmos polinomiais eficientes para problemas em grafos de " +
                        "grande aplicação em várias áreas da computação e da engenharia de software.",
                "Bibliografia Básica (sugere-se a inclusão de, pelo menos, 03 títulos):\n" +
                        "● CORMEN, T.; LEISERSON, C.; RIVEST, R.; STEIN, C. Algoritmos - Teoria e Prática. 3a edição, Editora Campus, 2012. ISBN-13: 978-8535236996.\n" +
                        "● DASGUPTA, S.; PAPADIMITRIOU, C.; VAZIRANI, U. Algoritmos. McGraw Hill, 2009. ISBN-13: 978- 8577260324.\n" +
                        "● KLEINBERG, J.; TARDOS, E. Algorithm Design, Addison Wesley, 2005.\n\n" +
                        "Bibliografia Complementar (sugere-se a inclusão de, pelo menos, 05 títulos – de acordo com instrumentode avaliação de Curso de Graduação, INEP/maio-2012 ou legislação posterior):\n" +
                        "● GOLDBARG, E.; GOLDBARG, M. Grafos – Conceitos, algoritmos e aplicações. Elsevier Acadêmico, 2012. ISBN-13: 978-8535257168.\n" +
                        "● ZIVIANI, N. Projeto de Algoritmos com Implementações em Java e C++, Editora Cengage Learning, 2006.");

        Disciplina algebraLinear = new Disciplina("Campus Russas",
                "Engenharia de Software",
                "2018.1",
                "Álgebra Linear",
                "RUSS0077",
                "Optativa",
                "Semestral",
                64,
                0,
                0,
                0,
                "Muitos problemas da área de computação, ou que a demandam, " +
                        "são modelados por matrizes tanto por setratarem de uma forma " +
                        "compacta e legível de representação quanto de serem de fácil " +
                        "armazenamento eutilização na memória de computadores. " +
                        "Neste intuito a disciplina de algebra linear vem contribuirfortemente " +
                        "pois permite ao aluno entender a teoria necessária a posterior " +
                        "utilização de softwares necessários(como Octave) e implementação " +
                        "de algoritmos relacionados.",
                "Matrizes. Sistemas de equações lineares. Vetores. Produto interno. " +
                        "Dependência e independência linear.Espaços vetoriais. " +
                        "Bases de espaços vetoriais. Transformações lineares. " +
                        "Autovalores e autovetores.Diagonalização de operadores.",
                "Objetivos gerais:\n\n" +
                        "1. Fornecer ao aluno conhecimentos básicos sobre álgebra linear que potencializam o" +
                        "desenvolvimento de aplicações futuras que demandam operações envolvendo matrizes.\n\n\n" +
                        "Objetivos específicos:\n" +
                        "- Explorar conceitos e operações básicas com matrizes.\n" +
                        "- Estudar a representação e métodos de solução de sistemas lineares.\n" +
                        "- Estudar técnicas que permitem o cálculo de determinantes e matrizes inversas.\n" +
                        "- Estudar transformações lineares.\n" +
                        "- Apresentar os autovalores e autovetores.\n" +
                        "- Apresentar fundamentos de diagonalização de operadores e de produto interno.",
                "Bibliografia Básica:\n" +
                        "Álgebra Linear; Jose Luiz Boldrini; 3. Edição; Editora Harbra;\n" +
                        "Alfredo Steinbruch; Introduçao à Algebra Linear; Makron Books Editora; 1990;\n" +
                        "Seymour Lipschutz; Marc Lipson; Álgebra Linear; Coleção Schaum; Editora Bookman;\n" +
                        "20112;\n\n\n" +
                        "Bibliografia Complementar:\n" +
                        "Barbieri Filho, Plinio; Biscolla, Laura M. Da Cunha C. O.; Espinosa, Isabel C. O. N.;\n" +
                        "Fundamentos de Informática - Álgebra Linear para Computação; Editora LTC;\n" +
                        "Howard Anton,Chris Rorres; Álgebra Linear com Aplicações; Editora Bookman 2002;\n" +
                        "IEZZI, GELSON et al; Fundamentos de matemática elementar v.4: Sequências, matrizes,\n" +
                        "determinantes e sistemas, 8 ed., 2004, Saraiva.\n" +
                        "HAMILTON PRADO BUENO; Álgebra Linear; Sociedade Brasileira de Matemática-SBM;\n" +
                        "POOLE, DAVID. LINEAR ALGEBRA A MODERN INTRODUCTION. CENGAGE\n" +
                        "LEARNING INT, 2010. (ISBN: 0538735457)");

        Disciplina lip = new Disciplina("Campus Russas",
                "Engenharia de Software",
                "2018.1",
                "Linguagens de Programação",
                "RUS0059",
                "Obrigatória",
                "Semestral",
                64,
                0,
                0,
                0,
                "Esta disciplina faz o fechamento teórico de diversos conceitos vistos nas disciplinas de Fundamentos\n" +
                        "de Programação, Laboratório de Programação e Estruturas de Dados. O estudo das linguagens de\n" +
                        "programação capacita o aluno a escolher a linguagem que mais se adéque à solução de um\n" +
                        "determinado problema.",
                "Conceitos básicos de LP: domínios de aplicação, influências no projeto, paradigmas, métodos de\n" +
                        "implementação, critérios de avaliação, evolução das linguagens. Análise léxica e sintática. Variáveis:\n" +
                        "identificadores, vinculações, verificação de tipos, escopo. Tipos de dados. Expressões e a declaração\n" +
                        "de atribuição. Abstração de processos: subprogramas. Abstração de dados e orientação à objetos.\n" +
                        "Noções de programação funcional. Noções de programação lógica.",
                "Objetivo Geral:\n\n" +
                        "• O objetivo da disciplina visa capacitar o aluno a compreender os diferentes paradigmas de\n" +
                        "linguagens existentes assim como as principais características e peculiaridades das\n" +
                        "linguagens de programação.\n\n\n" +
                        "Objetivos Específicos:\n\n" +
                        "• Desenvolver no aluno o senso crítico na escolha da melhor linguagem de programação,\n" +
                        "levando em consideração os aspectos relevantes do problema a ser resolvido e a resolução ou\n" +
                        "estratégia de resolução adotada;\n" +
                        "• Generalizar e abstrair as principais características de cada paradigma de linguagem, visando\n" +
                        "desenvolver no aluno a competência",
                "Bibliografia Básica:\n\n" +
                        "1. SEBESTA, R.W. Conceitos de linguagens de programção. 9 ed. Bookman, 2011. ISBN:\n" +
                        "9788577807918;\n" +
                        "2. TUCKER, A. B.; NOONAN, R. Linguagens de programação: princípios e paradigmas. 2 ed.\n" +
                        "McGrawHill, 2008. ISBN: 9788577260447;\n" +
                        "3. WATT, D.A. Programming language: concepts and paradigms. Prentice Hall, 1990.\n\n\n" +
                        "Bibliografia Complementar:\n\n" +
                        "1. DEITEL, H. M. C++ como programar. 5 ed. Prentice Hall, 2006. ISBN: 8576050560;\n" +
                        "2. AHO, A. V.; SETHI, R.; ULLMAN, J. D. Compiladores: princípios, técnicas e ferramentas.\n" +
                        "2 ed. Pearson/Addison-Wesley, 2008. ISBN: 9788588639249;\n" +
                        "3. HOPCROFT, J. E.; ULLMAN, J. D.; MOTWANI, R. Introdução à teoria dos autômatos:\n" +
                        "linguagens e computação. Campus, 2002. ISBN:9788535210729;\n" +
                        "4. BARWISE, J. Language, proof and logic. Seven Bridges, 2002. ISBN: 9781575863740;\n" +
                        "5. MENEZES, P.B. Linguagens formais e autômatos. 5 ed. Sagra Luzzato, 2008. ISBN:\n" +
                        "9788577807659;\n" +
                        "6. BARNES, D.J.; KOLLING, M. Programação orientada a objetos com Java: uma introdução\n" +
                        "prática usando BLUEJ 4 ed. Prentice Hall Brasil, 2009. ISBN: 9788576051879;\n" +
                        "7. URUBATAN, R.Ruby on rails: desenvolvimento fácil e rápido. Novatec, 2009.");



        // Adicionando disciplinas
        model.getUniversidade().getCursos().get("Engenharia de Software").addDisciplina("Programação Orientada à Objetos", poo);
        model.getUniversidade().getCursos().get("Engenharia de Software").addDisciplina("Laboratório de Programação", lab);
        model.getUniversidade().getCursos().get("Engenharia de Software").addDisciplina("Fundamentos de Programação", fup);
        model.getUniversidade().getCursos().get("Engenharia de Software").addDisciplina("Matemática Básica", matbas);
        model.getUniversidade().getCursos().get("Engenharia de Software").addDisciplina("Estrutura de Dados", ed);
        model.getUniversidade().getCursos().get("Engenharia de Software").addDisciplina("Algoritmos em Grafos", grafos);
        model.getUniversidade().getCursos().get("Engenharia de Software").addDisciplina("Álgebra Linear", algebraLinear);
        model.getUniversidade().getCursos().get("Engenharia de Software").addDisciplina("Linguagens de Programação", lip);



        // Adicionando planos de ensino
        LinkedHashMap<String, String> calendarioAtv = new LinkedHashMap<String, String>();
        calendarioAtv.put("01/01/2026", "AULA 1 - INTRODUÇÃO À POO");
        calendarioAtv.put("03/01/2026", "AULA 2 - INTRODUÇÃO À JAVA");
        calendarioAtv.put("08/01/2026", "AULA 3 - INTRODUÇÃO AOS TIPOS");
        calendarioAtv.put("10/01/2026", "AULA 4 - INTRODUÇÃO À ESTRUTURAS DE FLUXO");
        calendarioAtv.put("12/01/2026", "AULA 5 - TIPAGEM ESTÁTICA VS TIPAGEM DINÂMICA");
        calendarioAtv.put("14/01/2026", "AULA 6 - ESTRUTURAS CONDICIONAIS");
        calendarioAtv.put("18/01/2026", "AULA 7 - HERANÇA");
        calendarioAtv.put("20/01/2026", "AULA 8 - POLIMORFISMO");
        calendarioAtv.put("26/01/2026", "AULA 9 - INTERFACES");
        calendarioAtv.put("28/01/2026", "AULA 10 - ARRAYLIST E HASHMAP");
        calendarioAtv.put("02/02/2026", "AULA 11 - ESTRUTURA MVC");
        calendarioAtv.put("04/02/2026", "AULA 12 - ATIVIDADE LABORATÓRIO 1");
        calendarioAtv.put("08/02/2026", "AULA 13 - REVISÃO PARA AV1");
        calendarioAtv.put("10/02/2026", "AULA 14 - AV1");
        calendarioAtv.put("14/02/2026", "AULA 15 - AGREGAÇÃO E REESCRITURA DE MÉTODOS");
        calendarioAtv.put("16/02/2026", "AULA 16 - ATIVIDADE LABORATÓRIO 2");
        calendarioAtv.put("20/02/2026", "AULA 17 - REALIZAÇÃO DO TRABALHO");
        calendarioAtv.put("22/02/2026", "AULA 18 - REALIZAÇÃO DO TRABALHO");
        calendarioAtv.put("28/02/2026", "AULA 19 - SEMINÁRIO");
        calendarioAtv.put("30/02/2026", "AULA 20 - REVISÃO AV2");
        calendarioAtv.put("04/03/2026", "AULA 21 - AV2");

        model.getUniversidade().getCursos().get("Engenharia de Software").getDisciplinas().get("Programação Orientada à Objetos").adicionarPlanoDeEnsino(
                "RUSSPOO2025",
                new PlanoDeEnsino(
                        "2025.1",
                        "RUSSPOO2025",
                        "Professor",
                        calendarioAtv,
                        "Conforme o Regimento Geral da UFC, a avaliação de rendimento do aluno far-se-á " +
                                "segundo os critérios de assiduidade e eficiência. Na verificação da assiduidade será " +
                                "aprovado o aluno que frequentar 75% (setenta e cinco por cento) ou mais da carga " +
                                "horária da disciplina, vedado o abono de faltas. A verificação da eficiência " +
                                "compreenderá, no mínimo, duas avaliações progressivas e uma avaliação final. " +
                                "Será aprovado por média o aluno que apresentar média aritmética das notas " +
                                "resultantes das avaliações progressivas igual ou superior a 07 (sete). " +
                                "O aluno que apresentar a média igual ou superior a 04 (quatro) e inferior a 07 (sete), " +
                                "será submetido à avaliação final. Nesse caso, o aluno será aprovado quando obtiver " +
                                "nota igual ou superior a 04 (quatro) na avaliação final e média final igual ou " +
                                "superior a 05 (cinco).\n\n" +
                                "A verificação do aprendizado será dividida em duas unidades, com as avaliações " +
                                "progressivas (AP1 e AP2), nas quais teremos a aplicação de alguns instrumentos: " +
                                "Provas (P1 – subdividida em P1_TEÓRICA e P1_PRÁTICA; " +
                                "e P2 – subdividida em P2_TEÓRICA e P2_PRÁTICA); Atividades em Grupo (AG1 e AG2) e " +
                                "Atividades Individuais (AI1 e AI2).\n\n" +
                                "As provas têm como objetivo avaliar a aprendizagem dos conceitos abordados por meio de " +
                                "questões objetivas e/ou abertas (duas provas teóricas), e questões de codificação " +
                                "em Java (duas provas prática). As atividades em grupo (realizadas por grupos de " +
                                "três até quatro pessoas), têm como objetivo trabalhar a interação entre os alunos, " +
                                "de modo que consigam aplicar os conceitos aprendidos por meio do desenvolvimento de " +
                                "soluções computacionais orientadas a objetos, e, ao final da disciplina, elaborem " +
                                "um pequeno sistema orientado a objetos. E os trabalhos individuais buscam aferir o " +
                                "aprendizado de cada participante da disciplina ao longo do semestre, permitindo a " +
                                "realização de intervenções individualizadas. As notas atribuídas em todas as " +
                                "verificações da aprendizagem seguem a padronização definida no Art. 111 do Regimento " +
                                "Geral da UFC, os resultados das verificações do rendimento serão expressos em notas " +
                                "na escala de 0 (zero) a 10 (dez), com, no máximo, uma casa decimal.\n\n" +
                                "UNIDADE 1:\nP1 = 2xP1_teorica + P1_pratica / 3\nAP1 = 2xP1 + 2xAl1 + AG1 / 5\n\n" +
                                "UNIDADE 2:\nP2 = P2_Teorica + 3xP2_Pratica / 4\nAP2 = 2xP2 + Al2 + 2xAG2 / 5\n\n" +
                                "MEDIA PARCIAL MP = AP1 + AP2 / 2",
                        "I. Acompanhar o conteúdo (por meio do AME);\n" +
                                        "II. Participar das aulas;\n" +
                                        "III. Realizar os exercícios propostos (individuais e em grupo no AME);\n" +
                                        "IV. Realizar as avaliações e trabalhos;\n" +
                                        "V. Realizar o acompanhamento de sua pontuação e frequência no SIGAA."
                        , "O conteúdo das aulas será ministrado presencialmente, com a utilização de " +
                                            "quadro branco, pincéis, projetor e vídeos (quando necessários). Serão disponibilizados os " +
                                            "seguintes materiais didáticos de apoio: vídeos, slides e listas de exercícios on-line. " +
                                            "Os livros continuam sendo o principal material de apoio. " +
                                            "Serão usados exemplos práticos e exercícios de fixação do conhecimento, " +
                                            "principalmente nas aulas práticas." +
                                            "Também será adotado o uso de sala de aula invertida, simulação e " +
                                            "gameficação, com utilização do Ambiente Multimeios de Ensino-Aprendizagem (AME), " +
                                            "disponível em https://ame2.russas.ufc.br e ferramentas de Inteligência Artificial (IA), " +
                                            "disponíveis na internet. As atividades contidas no AME contarão com questões objetivas e " +
                                            "questões de codificação com correção automática pela plataforma. " +
                                            "Todo e qualquer tipo de material da disciplina será disponibilizado " +
                                            "no AME, assim como a realização das atividades on-line (individuais e em grupo). " +
                                            "Os instrumentos avaliativos (provas) serão aplicados de forma presencial (avalições teórica e prática). " +
                                            "Quaisquer dúvidas adicionais, o professor pode ser contatado no seguinte " +
                                            "e-mail institucional: marcos.vinicius@ufc.br ou em seu gabinete na Unidade I do Campus Russas da UFC. " +
                                            "Também é possível contar com o apoio dos monitores da disciplina, de forma presencial em " +
                                            "horários disponibilizados no AME e virtualmente, por meio do grupo da disciplina no WhatsApp e no Discord."
                )
        );


        // Adicionando um pré requisito
        model.getUniversidade().getCursos().get("Engenharia de Software").getDisciplinas().get("Programação Orientada à Objetos").adicionarPreRequisito(
                "Laboratório de Programação", lab);

        model.getUniversidade().getCursos().get("Engenharia de Software").getDisciplinas().get("Algoritmos em Grafos").adicionarPreRequisito(
                "Estrutura de Dados", ed);

        model.getUniversidade().getCursos().get("Engenharia de Software").getDisciplinas().get("Laboratório de Programação").adicionarPreRequisito(
                "Fundamentos de Programação", fup);

        model.getUniversidade().getCursos().get("Engenharia de Software").getDisciplinas().get("Estrutura de Dados").adicionarPreRequisito(
                "Fundamentos de Programação", fup);

        model.getUniversidade().getCursos().get("Engenharia de Software").getDisciplinas().get("Álgebra Linear").adicionarPreRequisito(
                "Matemática Básica", matbas);


        // Adicionando uma equivalencia
        model.getUniversidade().getCursos().get("Engenharia de Software").getDisciplinas().get("Programação Orientada à Objetos").adicionarEquivalencia(
                "Programação Orientada à Objetos", poo);



    }
}
