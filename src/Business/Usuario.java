package Business;


/*
 *  Classe conceitual dos Usuários
 */
public class Usuario {
    private String nome;
    private String matricula;
    private String login;
    private String senha;
    private boolean isProfessor;



    /*
     *  Construtores
     */
    public Usuario() {

    }

    public Usuario(String nome, String matricula, String login, String senha, boolean isProfessor) {
        setNome(nome);
        setMatricula(matricula);
        setLogin(login);
        setSenha(senha);
        setIsProfessor(isProfessor);
    }




    /*
     *  Getters e Setters
     */
    public void setNome(String nome) {
        if(nome != null) {
            this.nome = nome;
        }
    }

    public void setMatricula(String matricula) {
        if (matricula != null) {
           this.matricula = matricula;
        }
    }

    public void setLogin(String login) {
        if(login != null) {
            this.login = login;
        }
    }

    public void setSenha(String senha) {
        if(senha != null) {
            this.senha = senha;
        }
    }

    public void setIsProfessor(boolean isProfessor) {
        this.isProfessor = isProfessor;
    }

    public String getNome() {
        return nome;
    }

    public String getMatricula() {
        return matricula;
    }

    public String getLogin() {
        return login;
    }

    public String getSenha() {
        return senha;
    }

    public boolean isProfessor() { return isProfessor; }



    /*
     *  Métodos RETURN
     */
    public String toString() {
        return String.format("Nome: %s\nLogin: %s\nSenha: %s\nProfessor: %b\n", nome, login, senha, isProfessor);
    }
}
