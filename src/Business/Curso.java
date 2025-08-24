package Business;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.Collections;


/*
 *  Classe conceitual dos Cursos
 */
public class Curso {
    private String nome;
    private String universidade;
    private HashMap<String, Disciplina> disciplinas = new HashMap<String, Disciplina>();
    private HashMap<String, Professor> professores = new HashMap<String, Professor>();


    /*
     *   Construtores
     */
    public Curso() {

    }
    public Curso(String nome) {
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

    public void setUniversidade(String universidade) {
        if(universidade != null) {
            this.universidade = universidade;
        }
    }

    public String getNome() {
        return nome;
    }

    public String getUniversidade() {
        return universidade;
    }


    /*
     *   Métodos ADD
     */
    public void addDisciplina(String nomeDisciplina, Disciplina disciplina) {
        if(disciplina != null && nomeDisciplina != null) {
            if(!disciplinas.containsKey(nomeDisciplina)) {
                disciplina.setCurso(nome);
                disciplinas.put(nomeDisciplina, disciplina);
            }
        }
    }

    public void addProfessor(String nomeProfessor, Professor professor) {
        if(professor != null && nomeProfessor != null) {
            if(!professores.containsKey(nomeProfessor)) {
                professores.put(nomeProfessor, professor);
            }
        }
    }


    /*
     *   Métodos de RETURN
     */
    public String listarDisciplinas() {
        String listaDisciplinas = "";
        for(String disciplina : disciplinas.keySet()) {
            listaDisciplinas = listaDisciplinas + String.format("- %s\n", disciplina);
        }
        return listaDisciplinas;
    }

    public String listarProfessores() {
        String listaProfessores = "";
        for(String professor : professores.keySet()) {
            listaProfessores = listaProfessores + String.format("- %s\n", professor);
        }
        return listaProfessores;
    }

    public ArrayList<String> getListDisciplinas() {
        ArrayList<String> listDisciplinas = new ArrayList<String>();
        listDisciplinas.addAll(disciplinas.keySet());
        Collections.sort(listDisciplinas);
        return listDisciplinas;
    }

    public HashMap<String, Disciplina> getDisciplinas() {
        return disciplinas;
    }
}
