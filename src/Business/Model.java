package Business;

import java.util.HashMap;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import View.*;


/*
 *  MODEL - DADOS E SERVIÇOS
 */
public class Model {
    //core data
    private HashMap<String, Usuario> usuarios = new HashMap<String, Usuario>();
    private Usuario usuarioAutenticado;
    private Universidade universidade;
    private ArrayList<Observer> observers = new ArrayList<Observer>();
    private static Model instanciaUnica; // instancia do padrão Singleton


    /*
     *   CONSTRUTOR PARA PADRÃO SINGLETON
     */
    private Model() {
        super();
    }


    /*
     *   ACESSO ÚNICO
     */
    public void setUniversidade(Universidade universidade) {
        if(this.universidade == null) {
            if(universidade != null) {
                this.universidade = universidade;
            }
        }
    }


    /*
     *  RETORNA A UNIVERSIDADE DO SISTEMA
     */
    public Universidade getUniversidade() {
        return universidade;
    }


    /*
     *  RETORNA O NOME DA UNIVERSIDADE DO SISTEMA
     */
    public String getUniversidadeNome() {
        return universidade.getNome();
    }


    /*
     *  VERIFICAÇÃO PADRÃO SINGLETON
     */
    public static Model  getInstancia() {
        if(instanciaUnica == null) {
            instanciaUnica = new Model();
        }
        return instanciaUnica;
    }

    /*
     *  NOTIFICA OBSERVERS
     */
    public void notifica() {
        for(Observer o : observers) {
            o.update();
        }
    }


    /*
     *  RETORNA O NOME DO USUÁRIO A PARTIR DE LOGIN
     */
    public String getNomeUsuario(String login) {
        if(login != null) {
            Usuario usuario = usuarios.get(login);
            if(usuario != null) {
                return usuario.getNome();
            }
        }
        return "";
    }


    /*
     *  VERIFICA SE EXISTE USUÁRIO COM O LOGIN PASSADO
     */
    public boolean loginExiste(String login) {
        if (login != null) {
            return usuarios.containsKey(login);
        }
        return false;
    }


    /*
     *  VERIFICA SE EXISTE USUÁRIO COM A MATRÍCULA PASSADA
     */
    public boolean matriculaExiste(String matricula) {
        if (matricula != null) {
            for (Usuario u : usuarios.values()) {
                if (u.getMatricula().equals(matricula)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }


    /*
     *  FORNECE O LOGIN DO USUÁRIO AUTENTICADO
     */
    public String getUsuarioAutenticadoNome() {
        if(usuarioAutenticado != null) {
            return usuarioAutenticado.getNome();
        }
        return "";
    }


    /*
     *  FORNECE USUÁRIO AUTENTICADO
     */
    public String getUsuarioAutenticadoLogin() {
        if(usuarioAutenticado != null) {
            return usuarioAutenticado.getLogin();
        } else {
            return "";
        }
    }


    /*
     *  INFORMA SE O USUÁRIO É PROFESSOR
     */
    public boolean userIsProfessor(String login) {
        return usuarios.get(login).isProfessor();
    }


    /*
     *  REGISTRA UM NOVO USUÁRIO NA MODEL
     */
    public void setUsuario(String nome, String matricula ,String login, String senha, boolean isProfessor) throws
            RegistroInvalidoException {
        if(nome.isEmpty() || login.isEmpty() || senha.isEmpty() || matricula.isEmpty()) {
                throw new RegistroInvalidoException();
        }

        if (matricula.length() != 6) {
            throw new RegistroInvalidoException();
        }

        if (loginExiste(login) || matriculaExiste(matricula)) {
            throw new RegistroInvalidoException();
        }

        Usuario u = new Usuario(nome, matricula, login, senha, isProfessor);
        usuarios.put(login, u);
    }


    /*
     *   VERIFICA SE O PROFESSOR PODE EDITAR/EXCLUIR O PLANO DE ENSINO
     */
    public boolean planoPertenceProfessor(String codigoPlanoDeEnsino, String curso, String disciplina) {
        if (usuarioAutenticado.getNome().equals(universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getPlanoDeEnsino(codigoPlanoDeEnsino).getProfessor())) {
            return true;
        } else {
            return false;
        }
    }


    /*
     *  VERIFICA SE EXISTE PLANO DE ENSINO COM O CÓDIGO PASSADO
     */
    public boolean codigoValido(String codigo, String curso, String disciplina) throws CodigoInvalidoException{
        if (universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getMapPlanosDeEnsino().get(codigo) != null) {
            throw new CodigoInvalidoException();
        }
        return true;
    }


    /*
     *  VERIFICA SE EXISTE DISCIPLINA COM O MESMO NOME/CÓDIGO
     */
    public boolean disciplinaNaoExiste(String curso, String disciplina, String codigoDisciplina) {
        if (!universidade.getCursos().get(curso).getDisciplinas().containsKey(disciplina)) {
            for(Disciplina d : universidade.getCursos().get(curso).getDisciplinas().values()) {
                if (d.getCodigo().equals(codigoDisciplina)) {
                    return false;
                }
            }
            return true;
        }
        return false;
    }


    /*
     *  REGISTRA UM NOVO CURSO
     */
    public void registrarCurso(String curso) throws CursoInvalidoException {
        if (curso == null) {
            throw new CursoInvalidoException();
        }

        if (universidade.getCursos().get(curso) != null) {
            throw new CursoInvalidoException();
        }

        universidade.adicionarCurso(curso);
    }

    /*
     *  REGISTRA UMA DISCIPLINA NO CURSO
     */
    public boolean adicionarDisciplina(
            String curso, String unidade, String estruturaCurricular,
            String disciplina, String codigo, String carater, String regimeDeOferta,
            int cargaTeorica, int cargaPratica, int cargaEaD, int cargaExtensao,
            String justificativa, String ementa, String objetivos, String bibliografia,
            ArrayList<String> preReq, ArrayList<String> coReq, ArrayList<String> equiv) {
        if (estruturaCurricular.length() == 6) {
            universidade.getCursos().get(curso).addDisciplina(disciplina, new Disciplina(
                    unidade, curso, estruturaCurricular, disciplina, codigo, carater,
                    regimeDeOferta, cargaTeorica, cargaPratica, cargaEaD, cargaExtensao,
                    justificativa, ementa, objetivos, bibliografia)
            );
            for (String d : preReq) {
                Disciplina preRequisito =  universidade.getCursos().get(curso).getDisciplinas().get(d);
                universidade.getCursos().get(curso).getDisciplinas().get(disciplina).adicionarPreRequisito(
                        preRequisito.getNome(), preRequisito);
            }
            for (String d : coReq) {
                Disciplina coRequisito =  universidade.getCursos().get(curso).getDisciplinas().get(d);
                universidade.getCursos().get(curso).getDisciplinas().get(disciplina).adicionarCoRequisito(
                        coRequisito.getNome(), coRequisito);
            }
            for (String d : equiv) {
                Disciplina equivalencia =  universidade.getCursos().get(curso).getDisciplinas().get(d);
                universidade.getCursos().get(curso).getDisciplinas().get(disciplina).adicionarEquivalencia(
                        equivalencia.getNome(), equivalencia);
            }
            return true;
        }
        return false;
    }


    /*
     *  REGISTRA UM NOVO PLANO DE ENSINO NA DISCIPLINA
     */
    public boolean registrarPlanoDeEnsino(String curso, String disciplina, String anoSemestre,
                                          String codigo, String professor, String metodologiaEnsino,
                                          String atividadesDiscente, String sistemaAv,
                                          LinkedHashMap<String, String> calendarioAtv) throws PlanoInvalidoException{
        if (anoSemestre.length() != 6) {
            throw new PlanoInvalidoException();
        }


        universidade.getCursos().get(curso).getDisciplinas().get(disciplina).adicionarPlanoDeEnsino(
                codigo, new PlanoDeEnsino(anoSemestre, codigo, professor, calendarioAtv,
                                              sistemaAv, atividadesDiscente, metodologiaEnsino
                )
        );
        return true;
    }


    /*
     *  EDITA UM PLANO DE ENSINO
     */
    public void editarPlanoDeEnsino(String curso, String disciplina, String anoSemestre,
                                          String codigo, String metodologiaEnsino,
                                          String atividadesDiscente, String sistemaAv,
                                          LinkedHashMap<String, String> calendarioAtv)
                                    throws PlanoInvalidoException, CodigoInvalidoException {
        if (codigoValido(codigo, curso, disciplina)) {
            throw new CodigoInvalidoException();
        }

        if (anoSemestre.length() != 6) {
            throw new PlanoInvalidoException();
        }

        PlanoDeEnsino p = universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getMapPlanosDeEnsino().get(codigo);
        p.setAnoSemestre(anoSemestre);
        p.setMetodologiaDeEnsino(metodologiaEnsino);
        p.setAtividadesDiscente(atividadesDiscente);
        p.setSistemaAvalicao(sistemaAv);
        p.setCalendarioDeAtividades(calendarioAtv);

    }


    /*
     *  REMOVE UM PLANO DE ENSINO A PARTIR DO CÓDIGO
     */
    public void removerPlanoDeEnsino(String curso, String disciplina, String codigoPlano) {
        universidade.getCursos().get(curso).getDisciplinas().get(disciplina).removerPlanoDeEnsino(codigoPlano);
    }


    /*
     *  ADICIONA PROFESSOR À DISCIPLINA
     */
    public void adicionarProfessorDisciplina(String curso, String disciplina, String professor) {
        if (!getDisciplinaProfessores(curso, disciplina).contains(professor)) {
            universidade.getCursos().get(curso).getDisciplinas().get(disciplina).adicionarProfessor(professor, new Professor());
        }
    }


    /*
     *  VERIFICA SE HÁ PLANOS DESTE PROFESSOR NAQUELA DISCIPLINA (Ñ - REMOVE PROFESSOR)
     */
    public void removerProfessorDisciplina(String curso, String disciplina) {
        for (PlanoDeEnsino p : universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getMapPlanosDeEnsino().values()) {
            if (p.getProfessor().equals(getUsuarioAutenticadoNome())) {
                return;
            }
        }
        universidade.getCursos().get(curso).getDisciplinas().get(disciplina).removerProfessor(usuarioAutenticado.getNome());
    }



    /*
     *  RETORNOS DE DISCIPLINA
     */
    // Retorna a unidade da disciplina
    public String getDisciplinaUnidade(String curso, String disciplina) {
        if (curso != null && disciplina != null) {
            return universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getUnidade();
        }
        return "";
    }
    // Retorna a estrutura curricular da disciplina
    public String getDisciplinaEstruturaCurricular(String curso, String disciplina) {
        if (curso != null && disciplina != null) {
            return universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getEstruturaCurricular();
        }
        return "";
    }
    // Retorna o nome de uma disciplina
    public String getDisciplinaNome(String curso, String nomeDisciplina) {
        return universidade.getCursos().get(curso).getDisciplinas().get(nomeDisciplina).getNome();
    }
    // Retorna o código de uma disciplina
    public String getDisciplinaCodigo(String curso, String nomeDisciplina) {
        return universidade.getCursos().get(curso).getDisciplinas().get(nomeDisciplina).getCodigo();
    }
    // Retorna a carga horária TOTAL da disciplina
    public int getDisciplinaCargaTotal(String curso, String disciplina) {
        if (curso != null && disciplina != null) {
            return universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getCargaTotal();
        }
        return 0;
    }
    // Retorna a carga teorica da disciplina
    public int getDisciplinaCargaTeorica(String curso, String disciplina) {
        if (curso != null && disciplina != null) {
            return universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getCargaTeorica();
        }
        return 0;
    }
    // Retorna a carga pratica da disciplina
    public int getDisciplinaCargaPratica(String curso, String disciplina) {
        if (curso != null && disciplina != null) {
            return universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getCargaPratica();
        }
        return 0;
    }
    // Retorna a carga EAD da disciplina
    public int getDisciplinaCargaEad(String curso, String disciplina) {
        if (curso != null && disciplina != null) {
            return universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getCargaEaD();
        }
        return 0;
    }
    // Retorna a carga de Extensão da disciplina
    public int getDisciplinaCargaExtensao(String curso, String disciplina) {
        if (curso != null && disciplina != null) {
            return universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getCargaExtensao();
        }
        return 0;
    }
    // Retorna o caráter da disciplina
    public String getDisciplinaCarater(String curso, String disciplinaNome) {
        return universidade.getCursos().get(curso).getDisciplinas().get(disciplinaNome).getCarater();
    }
    // Retorna o regime de oferta da disciplina
    public String getDisciplinaRegimeDeOferta(String curso, String disciplina) {
        if (curso != null && disciplina != null) {
            return universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getRegimeDeOferta();
        }
        return "";
    }
    // Retorna os planos de ensino da disciplina
    public ArrayList<String> getDisciplinaPlanosDeEnsino(String curso, String nomeDisciplina) {
        return universidade.getCursos().get(curso).getDisciplinas().get(nomeDisciplina).getPlanosDeEnsino();
    }
    // Retorna a ementa da disciplina
    public String getDisciplinaEmenta(String curso, String disciplina) {
        if (curso != null && disciplina != null) {
            return universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getEmenta();
        }
        return "";
    }
    // Retorna os objetivos da disciplina
    public String getDisciplinaObjetivos(String curso, String disciplina) {
        if (curso != null && disciplina != null) {
            return universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getObjetivos();
        }
        return "";
    }
    // Retorna os professores da disciplina
    public ArrayList<String> getDisciplinaProfessores(String curso, String nomeDisciplina) {
        ArrayList<String> professores = new ArrayList<String>();
        for(PlanoDeEnsino p : universidade.getCursos().get(curso).getDisciplinas().get(nomeDisciplina).getMapPlanosDeEnsino().values()) {
            if (!professores.contains(p.getProfessor())) {
                professores.add(p.getProfessor());
            }
        }
        return professores;
    }
    // Retorna os pré requisitos da disciplina na forma CODIGO - DISCIPLINA
    public ArrayList<String> getDisciplinaPreRequisitos(String curso, String disciplina) {
        return universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getPreRequisitos();
    }
    // Retorna os pré requisitos da disciplina na forma CODIGO - DISCIPLINA
    public String getDisciplinaCodigoPreRequisitos(String curso, String disciplina) {
        String listaPreRequisitos = "";
        for(Disciplina d : universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getPreRequisitosObjeto()) {
            listaPreRequisitos = d.getCodigo() + " - " + d.getNome() + " ";
        }
        return listaPreRequisitos;
    }
    // Retorna os co requisitos da disciplina na forma CODIGO - DISCIPLINA
    public String getDisciplinaCodigoCoRequisitos(String curso, String disciplina) {
        String listaCoRequisitos = "";
        for(Disciplina d : universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getCoRequisitosObjeto()) {
            listaCoRequisitos = d.getCodigo() + " - " + d.getNome() + " ";
        }
        return listaCoRequisitos;
    }
    // Retorna as equivalencias da disciplina na forma CODIGO - DISCIPLINA
    public String getDisciplinaEquivalencias(String curso, String disciplina) {
        String listaEquivalencias = "";
        for(Disciplina d : universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getEquivalenciasObjeto()) {
            listaEquivalencias = d.getCodigo() + " - " + d.getNome() + " ";
        }
        return listaEquivalencias;
    }
    // Retorna a justificativa da disciplina
    public String getDisciplinaJustificativa(String curso, String disciplina) {
        if (curso != null && disciplina != null) {
            return universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getJustificativa();
        }
        return "";
    }
    // Retorna a bibliografia da disciplina
    public String getDisciplinaBibliografia(String curso, String disciplina) {
        return universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getBibliografia();
    }


    /*
     *   RETORNOS DE PLANO DE ENSINO
     */
    // Retorna o ano/semestre do plano
    public String getDisciplinaPlanoAnoSemestre(String curso, String disciplina, String codigoPlano) {
        return universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getMapPlanosDeEnsino().get(codigoPlano).getAnoSemestre();
    }
    // Retorna o codigo do plano de ensino
    public String getDisciplinaPlanoCodigo(String curso, String disciplina, String codigoPlano) {
        return universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getMapPlanosDeEnsino().get(codigoPlano).getCodigo();
    }
    // Retorna Atividades discente do plano
    public String getDisciplinaPlanoAtividadeDiscente(String curso, String disciplina, String codigoPlano) {
        return universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getMapPlanosDeEnsino().get(codigoPlano).getAtividadesDiscente();
    }
    // Retorna sistema de avaliação
    public String getDisciplinaPlanoSistemaAv(String curso, String disciplina, String codigoPlano) {
        return universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getMapPlanosDeEnsino().get(codigoPlano).getSistemaAvalicao();
    }
    // Retorna METODOLOGIA DE ENSINO
    public String getDisciplinaPlanoMetodologiaDeEnsino(String curso, String disciplina, String codigoPlano) {
        return universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getMapPlanosDeEnsino().get(codigoPlano).getMetodologiaDeEnsino();
    }
    // Retorna calendário de atividades
    public LinkedHashMap<String, String> getDisciplinaPlanoCalendarioAtv(String curso, String disciplina, String codigoPlano) {
        return universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getMapPlanosDeEnsino().get(codigoPlano).getCalendarioDeAtividades();
    }
    // Retorna professor do plano
    public String getDisciplinaPlanoProfessor(String curso, String disciplina, String codigoPlano) {
        return universidade.getCursos().get(curso).getDisciplinas().get(disciplina).getMapPlanosDeEnsino().get(codigoPlano).getProfessor();
    }


    /*
     *  LOGA USUÁRIO
     */
    public void logarUsuario(String login) {
        if (login != null) {
           usuarioAutenticado = usuarios.get(login);
        }
    }


    /*
     *  AUTENTICA USUÁRIO NO SISTEMA
     */
    public boolean autenticarUsuario(String login, String senha) throws LoginInvalidoException {
        if (login == null || senha == null || login.isEmpty() || senha.isEmpty()) {
            throw new LoginInvalidoException();
        }

        Usuario usuario = usuarios.get(login);
        if (usuario == null) {
            throw new LoginInvalidoException();
        }

        if (!senha.equals(usuario.getSenha())) {
            throw new LoginInvalidoException();
        }

        // tudo ok, notifica observadores e retorna true
        notifica();
        return true;
    }


    /*
     *  DESLOGA O USUÁRIO
     */
    public void deslogarUsuario() {
        usuarioAutenticado = null;
    }


    /*
     *   REGISTRA UM OBSERVADOR
     */
    public void attachObserver(Observer observer) {
        if(observer != null) {
            observers.add(observer);
        }
    }


    /*
     *   REMOVE UM OBSERVADOR
     */
    public void detachObserver(Observer observer) {
        if(observer != null) {
            observers.remove(observer);
        }
    }
}
