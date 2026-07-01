package receita;

public class Receita {
    private int idTabela;
    private String nome;
    private int tempoPreparo;
    private String dificuldade;
    private String categoria;

    public Receita() {
    }

    public Receita(int idTabela, String nome, int tempoPreparo, String dificuldade, String categoria) {
        this.idTabela = idTabela;
        this.nome = nome;
        this.tempoPreparo = tempoPreparo;
        this.dificuldade = dificuldade;
        this.categoria = categoria;
    }

    public int getIdTabela() {
        return idTabela;
    }

    public void setIdTabela(int idTabela) {
        this.idTabela = idTabela;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getTempoPreparo() {
        return tempoPreparo;
    }

    public void setTempoPreparo(int tempoPreparo) {
        this.tempoPreparo = tempoPreparo;
    }

    public String getDificuldade() {
        return dificuldade;
    }

    public void setDificuldade(String dificuldade) {
        this.dificuldade = dificuldade;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    @Override
    public String toString() {
        return "ID: " + idTabela +
                " | Nome: " + nome +
                " | Tempo de preparo: " + tempoPreparo + " min" +
                " | Dificuldade: " + dificuldade +
                " | Categoria: " + categoria;
    }
}
