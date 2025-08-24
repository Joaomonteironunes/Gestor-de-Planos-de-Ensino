package Business;

import java.util.HashMap;


/*
 *  Classe conceitual dos Professores
 */
public class Professor {
    private String nome;
    private HashMap<String, Curso> cursos = new HashMap<String, Curso>();
    private HashMap<String, Disciplina> disciplinas = new HashMap<String, Disciplina>();



    /*
     *   Construtores
     */
    public Professor() {

    }
    public Professor(String nome) {
        setNome(nome);
    }



    /*
     *   Getters e Setters
     */
    public void setNome(String nome) {
        if(nome != null) {
            this.nome = nome;
        }
    }

    public String getNome() {
        return nome;
    }


    /*
     *   Métodos ADD
     */
    public void addCurso(String nomeCurso, Curso curso) {
        if(curso != null && nomeCurso != null) {
            if(!cursos.containsKey(nomeCurso)) {
                cursos.put(nomeCurso, curso);
            }
        }
    }

    public void addDisciplina(String nomeDisciplina, Disciplina disciplina) {
        if(disciplina != null && nomeDisciplina != null) {
            if(!disciplinas.containsKey(nomeDisciplina)) {
                disciplinas.put(nomeDisciplina, disciplina);
            }
        }
    }




    /*
     *   Métodos RETURN
     */
    public String getCursos() {
        String listaCursos = "";
        for(String curso : cursos.keySet()) {
            listaCursos = listaCursos + String.format("- %s\n", curso);
        }
        return listaCursos;
    }

    public String getDisciplinas() {
        String listaDisciplinas = "";
        for(String disciplina : disciplinas.keySet()) {
            listaDisciplinas = listaDisciplinas + String.format("- %s\n", disciplina);
        }
        return listaDisciplinas;
    }
}
