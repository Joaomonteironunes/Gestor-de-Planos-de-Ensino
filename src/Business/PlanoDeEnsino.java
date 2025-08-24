package Business;

import java.util.LinkedHashMap;


/*
 *  Classe conceitual dos Planos de Ensino
 */
public class PlanoDeEnsino {
    private String anoSemestre;
    private String codigo;
    private LinkedHashMap<String, String> calendarioDeAtividades;
    private String atividadesDiscente;
    private String sistemaAvalicao;
    private String metodologiaDeEnsino;
    private String professor;

    /*
     *   Construtores
     */
    public PlanoDeEnsino() {

    }

    public PlanoDeEnsino(String anoSemestre, String codigo, String professor,LinkedHashMap<String, String> calendarioAtv,
                         String sistemaAv, String atividadesDiscente , String metodologiaDeEnsino) {
        setAnoSemestre(anoSemestre);
        setCodigo(codigo);
        setProfessor(professor);
        setSistemaAvalicao(sistemaAv);
        setAtividadesDiscente(atividadesDiscente);
        setCalendarioDeAtividades(calendarioAtv);
        setMetodologiaDeEnsino(metodologiaDeEnsino);
    }



    /*
     *   Getters e Setters
     */
    public void setAnoSemestre(String anoSemestre) {
        if (anoSemestre != null) {
            this.anoSemestre = anoSemestre;
        }
    }

    public void setCodigo(String codigo) {
        if(codigo != null) {
            this.codigo = codigo;
        }
    }

    public void setProfessor(String professor) {
        if (professor != null) {
            this.professor = professor;
        }
    }

    public void setCalendarioDeAtividades(LinkedHashMap<String, String> calendarioDeAtividades) {
        if(calendarioDeAtividades != null) {
            this.calendarioDeAtividades = calendarioDeAtividades;
        }
    }

    public void setSistemaAvalicao(String sistemaAvalicao) {
        if(sistemaAvalicao != null) {
            this.sistemaAvalicao = sistemaAvalicao;
        }
    }

    public void setMetodologiaDeEnsino(String metodologiaDeEnsino) {
        if (metodologiaDeEnsino != null) {
            this.metodologiaDeEnsino = metodologiaDeEnsino;
        }
    }

    public void setAtividadesDiscente(String atividadesDiscente) {
        if (atividadesDiscente != null) {
            this.atividadesDiscente = atividadesDiscente;
        }
    }

    public String getAnoSemestre() {
        return anoSemestre;
    }

    public String getCodigo() {
        return codigo;
    }

    public String getProfessor() {
        return professor;
    }

    public String getSistemaAvalicao() {
        return sistemaAvalicao;
    }

    public LinkedHashMap<String, String> getCalendarioDeAtividades() {
        return calendarioDeAtividades;
    }

    public String getMetodologiaDeEnsino() {
        return metodologiaDeEnsino;
    }

    public String getAtividadesDiscente() {
        return atividadesDiscente;
    }
}
