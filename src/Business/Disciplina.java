package Business;

import java.util.LinkedHashMap;
import java.util.ArrayList;


/*
 *  Classe conceitual das Disciplinas
 */
public class Disciplina {
    private String unidade;
    private String curso;
    private String estruturaCurricular;
    private String nome;
    private String codigo;
    private String carater;
    private String regimeDeOferta;
    private int cargaTotal;
    private int cargaTeorica;
    private int cargaPratica;
    private int cargaEaD;
    private int cargaExtensao;
    private final LinkedHashMap<String, Disciplina> preRequisitos = new LinkedHashMap<String, Disciplina>();
    private LinkedHashMap<String, Disciplina> coRequisitos = new LinkedHashMap<String, Disciplina>();
    private LinkedHashMap<String, Disciplina> equivalencias = new LinkedHashMap<String, Disciplina>();
    private final LinkedHashMap<String, Professor> professores = new LinkedHashMap<String, Professor>();
    private final LinkedHashMap<String, PlanoDeEnsino> planosDeEnsino = new LinkedHashMap<String, PlanoDeEnsino>();
    private String justificativa;
    private String ementa;
    private String objetivos;
    private String bibliografia;



    /*
     *   Construtores
     */
    public Disciplina() {

    }
    public Disciplina(String unidade, String curso, String estruturaCurricular,
                      String nome, String codigo, String carater, String regimeDeOferta,
                      int cargaTeorica, int cargaPratica, int cargaEaD, int cargaExtensao,
                      String justificativa, String ementa, String objetivos, String bibliografia) {
        setUnidade(unidade);
        setCurso(curso);
        setEstruturaCurricular(estruturaCurricular);
        setNome(nome);
        setCodigo(codigo);
        setCarater(carater);
        setRegimeDeOferta(regimeDeOferta);
        setCargaTeorica(cargaTeorica);
        setCargaPratica(cargaPratica);
        setCargaEaD(cargaEaD);
        setCargaExtensao(cargaExtensao);
        setCargaTotal();
        setJustificativa(justificativa);
        setEmenta(ementa);
        setObjetivos(objetivos);
        setBibliografia(bibliografia);
    }



    /*
     *   Getters e Setters
     */
    public void setUnidade(String unidade) {
        if (unidade != null) {
            this.unidade = unidade;
        }
    }

    public void setCurso(String curso) {
        if(curso != null) {
            this.curso = curso;
        }
    }

    public void setEstruturaCurricular(String estruturaCurricular) {
        if (estruturaCurricular != null) {
            this.estruturaCurricular = estruturaCurricular;
        }
    }

    public void setNome(String nome) {
        if(nome != null) {
            this.nome = nome;
        }
    }

    public void setCodigo(String codigo) {
        if(codigo != null) {
            this.codigo = codigo;
        }
    }

    public void setCarater(String carater) {
        if(carater != null) {
            this.carater = carater;
        }
    }

    public void setRegimeDeOferta(String regimeDeOferta) {
        if (regimeDeOferta != null) {
            this.regimeDeOferta = regimeDeOferta;
        }
    }

    public void setCargaTotal() {
        cargaTotal = cargaTeorica + cargaPratica + cargaEaD + cargaExtensao;
    }

    public void setCargaTeorica(int cargaTeorica) {
        if (cargaTeorica >= 0) {
            this.cargaTeorica = cargaTeorica;
        }
    }

    public void setCargaPratica(int cargaPratica) {
        if (cargaPratica >= 0) {
            this.cargaPratica = cargaPratica;
        }
    }

    public void setCargaEaD(int cargaEaD) {
        if (cargaEaD >= 0) {
            this.cargaEaD = cargaEaD;
        }
    }

    public void setCargaExtensao(int cargaExtensao) {
        if (cargaExtensao >=  0) {
            this.cargaExtensao = cargaExtensao;
        }
    }

    public void setJustificativa(String justificativa) {
        if (justificativa != null) {
            this.justificativa = justificativa;
        }
    }

    public void setEmenta(String ementa) {
        if (ementa != null) {
            this.ementa = ementa;
        }
    }

    public void setObjetivos(String objetivos) {
        if (objetivos != null) {
            this.objetivos = objetivos;
        }
    }

    public void setBibliografia(String bibliografia) {
        if (bibliografia != null) {
            this.bibliografia = bibliografia;
        }
    }

    public String getUnidade() {
        return unidade;
    }

    public String getCurso() {
        return curso;
    }

    public String getEstruturaCurricular() {
        return estruturaCurricular;
    }

    public String getNome() {
        return nome;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getCarater() {
        return carater;
    }

    public String getRegimeDeOferta() {
        return regimeDeOferta;
    }

    public int getCargaTotal() {
        return cargaTotal;
    }

    public int getCargaTeorica() {
        return cargaTeorica;
    }

    public int getCargaPratica() {
        return cargaPratica;
    }

    public int getCargaEaD() {
        return cargaEaD;
    }

    public int getCargaExtensao() {
        return cargaExtensao;
    }

    public String getJustificativa() {
        return justificativa;
    }

    public String getEmenta() {
        return ementa;
    }

    public String getObjetivos() {
        return objetivos;
    }

    public String getBibliografia() {
        return bibliografia;
    }



    /*
     *   Métodos ADD
     */
    public void adicionarPreRequisito(String nomeDisciplina, Disciplina disciplina) {
        if(disciplina != null && nomeDisciplina != null) {
            if(!preRequisitos.containsKey(nomeDisciplina)) {
                preRequisitos.put(nomeDisciplina, disciplina);
            }
        }
    }

    public void adicionarCoRequisito(String nomeDisciplina, Disciplina disciplina) {
        if(disciplina != null && nomeDisciplina != null) {
            if(!coRequisitos.containsKey(nomeDisciplina)) {
                coRequisitos.put(nomeDisciplina, disciplina);
            }
        }
    }

    public void adicionarEquivalencia(String nomeDisciplina, Disciplina disciplina) {
        if(disciplina != null && nomeDisciplina != null) {
            if(!equivalencias.containsKey(nomeDisciplina)) {
                equivalencias.put(nomeDisciplina, disciplina);
            }
        }
    }

    public void adicionarProfessor(String nomeProfessor, Professor professor) {
        if(professor != null && nomeProfessor != null) {
            if(!professores.containsKey(nomeProfessor)) {
                professores.put(nomeProfessor, professor);
            }
        }
    }

    public void adicionarPlanoDeEnsino(String codigoPlano, PlanoDeEnsino planoDeEnsino) {
        if(planoDeEnsino != null && codigoPlano != null) {
            if(!planosDeEnsino.containsKey(codigoPlano)) {
                planosDeEnsino.put(codigoPlano, planoDeEnsino);
            }
        }
    }


    /*
     *   Métodos REMOVE
     */
    public void removerPlanoDeEnsino(String codigoPlano) {
        if (codigoPlano != null) {
            planosDeEnsino.remove(codigoPlano);
        }
    }

    public void removerProfessor(String professor) {
        if (professor != null) {
            professores.remove(professor);
        }
    }



    /*
     *   Métodos RETURN
     */
    public String listarProfessores() {
        StringBuilder listaProfessores = new StringBuilder();
        for (String professor : professores.keySet()) {
            listaProfessores.append("- ").append(professor).append("\n");
        }
        return listaProfessores.toString();
    }

    public String toString() {
        return String.format("Disciplina: %s\nCodigo: %s\nCarga H. Total: %dh\nCaráter: %s\nProfessores: %s\n",
                nome, codigo, cargaTotal, carater, listarProfessores());

    }

    public LinkedHashMap<String, PlanoDeEnsino> getMapPlanosDeEnsino() {
        return planosDeEnsino;
    }

    public PlanoDeEnsino getPlanoDeEnsino(String key) {
        return planosDeEnsino.get(key);
    }

    public ArrayList<String> getPlanosDeEnsino() {
        return new ArrayList<String>(planosDeEnsino.keySet());
    }

    public ArrayList<String> getProfessores() {
        return new ArrayList<String>(professores.keySet());
    }

    public ArrayList<String> getPreRequisitos() {
        return new ArrayList<String>(preRequisitos.keySet());
    }

    public ArrayList<Disciplina> getPreRequisitosObjeto() {
        return new ArrayList<Disciplina>(preRequisitos.values());
    }

    public ArrayList<Disciplina> getCoRequisitosObjeto() {
        return new ArrayList<Disciplina>(coRequisitos.values());
    }

    public ArrayList<Disciplina> getEquivalenciasObjeto() {
        return new ArrayList<Disciplina>(equivalencias.values());
    }
}
