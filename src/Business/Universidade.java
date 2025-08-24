package Business;

import java.util.HashMap;

/*
 *  Classe conceitual da Universidade
 */
public class Universidade {
    private String nome;
    private HashMap<String, Curso> cursos = new HashMap<String, Curso>();

    /*
     *  Construtores
     */
    public Universidade() {

    }

    public Universidade(String nome){
            setNome(nome);
    }



    /*
     *  Getters e Setters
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
     *  Métodos ADD
     */
    public void addCurso(String nomeCurso, Curso curso) {
        if(curso != null && nomeCurso != null) {
            if(!cursos.containsKey(nomeCurso)) {  // verifica se o curso já não está adicionado
                curso.setUniversidade(nome);  // envia o nome da universidade para o curso
                cursos.put(nomeCurso, curso);
            }
        }
    }

    public void adicionarCurso(String nomeCurso) {
        if(nomeCurso != null) {
            if(!cursos.containsKey(nomeCurso)) {  // verifica se o curso já não está adicionado
                Curso novoCurso = new Curso(nomeCurso);
                novoCurso.setUniversidade(nome);  // envia o nome da universidade para o curso
                cursos.put(nomeCurso, novoCurso);
            }
        }
    }



    /*
     *  Métodos RETURN
     */
    public String listarCursos() {
        String listaCursos = "";
        for(String curso : cursos.keySet()) {
            listaCursos = listaCursos + String.format("- %s\n", curso);
        }
        return listaCursos;
    }

    public HashMap<String, Curso> getCursos() {
        return cursos;
    }

}
