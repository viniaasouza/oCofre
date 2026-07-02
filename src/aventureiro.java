public class aventureiro {
    private String nome;
    private int nivel;

    public aventureiro(String nome) {
        this.nome = nome;
        this.nivel = 0;
    }

    //GETTERS
    public String getNome() {
        return nome;
    }

    public int getNivel() {
        return nivel;
    }

    //SETTERS
    public void setNivel(int novoNivel) {
        this.nivel = novoNivel;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
